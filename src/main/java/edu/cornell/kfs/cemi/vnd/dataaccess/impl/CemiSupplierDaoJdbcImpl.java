package edu.cornell.kfs.cemi.vnd.dataaccess.impl;

import java.sql.Types;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.tuple.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.kuali.kfs.core.api.datetime.DateTimeService;

import edu.cornell.kfs.cemi.vnd.CemiSupplierConstants.CemiQuerySettingsIds;
import edu.cornell.kfs.cemi.vnd.batch.businessobject.CemiSupplierClassificationMappingBo;
import edu.cornell.kfs.cemi.module.purap.batch.translatetable.KfsToWorkdayUnitOfMeasureCsvTableColumns;
import edu.cornell.kfs.cemi.vnd.batch.translatetable.KfsToWorkdayPaymentTermsCsvTableColumns;
import edu.cornell.kfs.cemi.vnd.batch.translatetable.KfsToWorkdaySupplierClassificationsCsvTableColumns;
import edu.cornell.kfs.cemi.vnd.dataaccess.CemiSupplierDao;
import edu.cornell.kfs.sys.CUKFSConstants;
import edu.cornell.kfs.sys.util.CuSqlChunk;
import edu.cornell.kfs.sys.util.CuSqlQuery;
import edu.cornell.kfs.sys.util.CuSqlQueryPlatformAwareDaoBaseJdbc;

public class CemiSupplierDaoJdbcImpl extends CuSqlQueryPlatformAwareDaoBaseJdbc implements CemiSupplierDao {

    private static final Logger LOG = LogManager.getLogger();

    private DateTimeService dateTimeService;

    @Override
    public void clearExistingListOfBaseVendorData() {
        LOG.info("clearExistingListOfBaseVendorData was called.");
        final CuSqlQuery query = CuSqlQuery.of("TRUNCATE TABLE CEMI.CU_CEMI_VNDR_BASE_DATA_T");
        executeUpdate(query);
        LOG.info("clearExistingListOfBaseVendorData finished truncating table.");
    }

    @Override
    public void clearExistingListOfExtractableVendorIds() {
        LOG.info("clearExistingListOfExtractableVendorIds was called.");
        final CuSqlQuery query = CuSqlQuery.of("TRUNCATE TABLE CEMI.CU_CEMI_SPLR_EXTR_VNDR_T");
        executeUpdate(query);
        LOG.info("clearExistingListOfExtractableVendorIds finished truncating table.");
    }

    @Override
    public void updateSupplierExtractQuerySettings(final LocalDate fromDate, final LocalDate toDate) {
        final ZoneId easternTimeZone = ZoneId.of(CUKFSConstants.TIME_ZONE_US_EASTERN);
        final LocalDate currentDate = dateTimeService.getLocalDateNow();

        final ZonedDateTime fromDateTime = ZonedDateTime.of(
                fromDate, LocalTime.of(0, 0, 0, 0), easternTimeZone);
        final ZonedDateTime toDateTime = ZonedDateTime.of(
                toDate, LocalTime.of(23, 59, 59, 0), easternTimeZone);
        final ZonedDateTime startOfYear = ZonedDateTime.of(
                LocalDate.of(currentDate.getYear(), 1, 1), LocalTime.of(0, 0, 0, 0), easternTimeZone);
        final ZonedDateTime september1stOfPriorYear = ZonedDateTime.of(
                LocalDate.of(currentDate.getYear() - 1, 9, 1), LocalTime.of(0, 0, 0, 0), easternTimeZone);

        final CuSqlQuery query = new CuSqlChunk()
                .append("UPDATE CEMI.CU_CEMI_SUPPLIER_QUERY_SETTINGS_T ")
                .append("SET DATETIME_RANGE_FROM = ").appendAsParameter(Types.TIMESTAMP, fromDateTime)
                .append(", DATETIME_RANGE_TO = ").appendAsParameter(Types.TIMESTAMP, toDateTime)
                .append(", START_OF_YEAR = ").appendAsParameter(Types.TIMESTAMP, startOfYear)
                .append(", SEPT_1_OF_PRIOR_YEAR = ").appendAsParameter(Types.TIMESTAMP, september1stOfPriorYear)
                .append(" WHERE SETTINGS_ID = ").appendAsParameter(CemiQuerySettingsIds.SUPPLIERS)
                .toQuery();

        final int numRowsUpdated = executeUpdate(query);
        if (numRowsUpdated != 1) {
            LOG.error("updateSupplierExtractQuerySettings, Query should have updated 1 row, but it updated {} instead",
                    numRowsUpdated);
            throw new RuntimeException("Failed to update settings for ID: " + CemiQuerySettingsIds.SUPPLIERS);
        }
    }

    @Override
    public void prepareBaseVendorDataNeededForMainVendorIdQuery() {
        final CuSqlQuery query = new CuSqlChunk()
                .append("INSERT INTO CEMI.CU_CEMI_VNDR_BASE_DATA_T ")
                .append("(VNDR_HDR_GNRTD_ID, VNDR_DTL_ASND_ID, PAYEE_ID, VNDR_PARENT_IND, LAST_UPDT_TS) ")
                .append("SELECT ")
                .append("VNDR_HDR_GNRTD_ID, VNDR_DTL_ASND_ID, PAYEE_ID, VNDR_PARENT_IND, LAST_UPDT_TS ")
                .append("FROM CEMI.CU_CEMI_VNDR_BASE_DATA_SRC_V")
                .toQuery();

        final int numRowsInserted = executeUpdate(query);
        LOG.info("prepareBaseVendorDataNeededForMainVendorIdQuery, Found {} vendors for main query", numRowsInserted);
    }

    @Override
    public void queryAndStoreVendorIdsForSupplierExtract() {
        final CuSqlQuery query = new CuSqlChunk()
                .append("INSERT INTO CEMI.CU_CEMI_SPLR_EXTR_VNDR_T (VNDR_HDR_GNRTD_ID, VNDR_DTL_ASND_ID) ")
                .append("SELECT VNDR_HDR_GNRTD_ID, VNDR_DTL_ASND_ID ")
                .append("FROM CEMI.PUR_CEMI_VNDR_EXTRACT_V")
                .toQuery();

        final int numRowsInserted = executeUpdate(query);
        LOG.info("queryAndStoreVendorIdsForSupplierExtract, Found {} vendors to extract", numRowsInserted);
    }

    public void setDateTimeService(final DateTimeService dateTimeService) {
        this.dateTimeService = dateTimeService;
    }

    @Override
    public Map<String, String> getPaymentTermsMappings() {
        final CuSqlQuery query = new CuSqlChunk()
                .append("SELECT VNDR_PMT_TERM_CD, WRKDY_PMT_TERM_REF_ID ")
                .append("FROM CEMI.CU_CEMI_TRANS_KFS_WRKDY_PMT_TERM_T")
                .toQuery();

        return queryForResults(query, resultSet -> {
            final Stream.Builder<Pair<String, String>> mappingEntries = Stream.builder();
            while (resultSet.next()) {
                final String paymentTermsCode = resultSet.getString(
                        KfsToWorkdayPaymentTermsCsvTableColumns.VNDR_PMT_TERM_CD.name());
                final String workdayPaymentTerms = resultSet.getString(
                        KfsToWorkdayPaymentTermsCsvTableColumns.WRKDY_PMT_TERM_REF_ID.name());
                mappingEntries.add(Pair.of(paymentTermsCode, workdayPaymentTerms));
            }
            return mappingEntries.build().collect(Collectors.toUnmodifiableMap(Pair::getLeft, Pair::getRight));
        });
    }

    @Override
    public Map<String, String> getUnitOfMeasureMappings() {
        final CuSqlQuery query = new CuSqlChunk()
                .append("SELECT KFS_UOM_CD, WRKDY_UOM_REF_ID ")
                .append("FROM CEMI.CU_CEMI_TRANS_KFS_WRKDY_UOM_T")
                .toQuery();

        return queryForResults(query, resultSet -> {
            final Stream.Builder<Pair<String, String>> mappingEntries = Stream.builder();
            while (resultSet.next()) {
                final String uomCode = resultSet.getString(
                        KfsToWorkdayUnitOfMeasureCsvTableColumns.KFS_UOM_CD.name());
                final String workdayUomRefId = resultSet.getString(
                        KfsToWorkdayUnitOfMeasureCsvTableColumns.WRKDY_UOM_REF_ID.name());
                mappingEntries.add(Pair.of(uomCode, workdayUomRefId));
            }
            return mappingEntries.build().collect(Collectors.toUnmodifiableMap(Pair::getLeft, Pair::getRight));
        });
    }

    /*
     * The downstream logic expects multi-diversity-code classifications to be listed first,
     * so this method sorts the mappings by descending diversity code count.
     */
    @Override
    public List<CemiSupplierClassificationMappingBo> getSupplierClassificationMappings() {
        final CuSqlQuery query = new CuSqlChunk()
                .append("SELECT VNDR_SUPP_DVRST_CD, WRKDY_SUPP_CLASS_REF_ID ")
                .append("FROM CEMI.CU_CEMI_TRANS_KFS_WRKDY_SUPP_CLASS_T")
                .toQuery();

        final Map<String, Set<String>> diversityCodesByClassification = queryForResults(query, resultSet -> {
            final Map<String, Set<String>> mappings = new HashMap<>();
            while (resultSet.next()) {
                final String diversityCode = resultSet.getString(
                        KfsToWorkdaySupplierClassificationsCsvTableColumns.VNDR_SUPP_DVRST_CD.name());
                final String workdayClassification = resultSet.getString(
                        KfsToWorkdaySupplierClassificationsCsvTableColumns.WRKDY_SUPP_CLASS_REF_ID.name());
                mappings.computeIfAbsent(workdayClassification, key -> new HashSet<>()).add(diversityCode);
            }
            return mappings;
        });

        final Comparator<CemiSupplierClassificationMappingBo> ascendingDiversityCountComparator =
                Comparator.comparing(mapping -> mapping.getKfsSupplierDiversityCodes().size());
        final Comparator<CemiSupplierClassificationMappingBo> descendingDiversityCountComparator =
                ascendingDiversityCountComparator.reversed()
                        .thenComparing(CemiSupplierClassificationMappingBo::getWorkdayRefId);

        return diversityCodesByClassification.entrySet().stream()
                .map(entry -> createClassificationMappingBo(entry.getKey(), entry.getValue()))
                .sorted(descendingDiversityCountComparator)
                .collect(Collectors.toUnmodifiableList());
    }

    private CemiSupplierClassificationMappingBo createClassificationMappingBo(final String workdayRefId,
            final Set<String> kfsSupplierDiversityCodes) {
        final CemiSupplierClassificationMappingBo mappingBo = new CemiSupplierClassificationMappingBo();
        mappingBo.setWorkdayRefId(workdayRefId);
        mappingBo.setKfsSupplierDiversityCodes(kfsSupplierDiversityCodes);
        return mappingBo;
    }

    // TODO: Potentially look into renaming the source table, now that the Supplier extract is using it.
    @Override
    public boolean isB2BVendor(final Integer vendorHeaderGeneratedIdentifier,
            final Integer vendorDetailAssignedIdentifier) {
        final CuSqlQuery query = new CuSqlChunk()
                .append("SELECT COUNT(1) FROM CEMI.CU_CEMI_EXTR_ORD_FRM_SUPP_B2B_VNDR_T ")
                .append("WHERE VNDR_HDR_GNRTD_ID = ").appendAsParameter(Types.INTEGER, vendorHeaderGeneratedIdentifier)
                .append(" AND VNDR_DTL_ASND_ID = ").appendAsParameter(Types.INTEGER, vendorDetailAssignedIdentifier)
                .toQuery();

        final int count = queryForResults(query, resultSet -> resultSet.next() ? resultSet.getInt(1) : 0);
        return count == 1;
    }

}
