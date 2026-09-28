package edu.cornell.kfs.cemi.module.cg.dataaccess.impl;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import edu.cornell.kfs.cemi.module.cg.dataaccess.CemiAwardBudgetExtractDao;
import edu.cornell.kfs.sys.util.CuSqlChunk;
import edu.cornell.kfs.sys.util.CuSqlQuery;
import edu.cornell.kfs.sys.util.CuSqlQueryPlatformAwareDaoBaseJdbc;

public class CemiAwardBudgetExtractDaoJdbcImpl extends CuSqlQueryPlatformAwareDaoBaseJdbc implements CemiAwardBudgetExtractDao {

    private static final Logger LOG = LogManager.getLogger();

    @Override
    public void clearExistingListOfExtractableAwardExtractData() {
        LOG.info("clearExistingListOfExtractableAwardExtractData was called.");
        final CuSqlQuery query = CuSqlQuery.of("TRUNCATE TABLE CEMI.CU_CEMI_AWD_BUDG_EXTR_AWD_T");
        executeUpdate(query);
        LOG.info("clearExistingListOfExtractableAwardExtractData finished truncating table.");
    }

    @Override
    public void queryAndStoreAwardExtractDataForAwardBudgetExtract(final String awardExtractFileRunDate) {
        final CuSqlQuery query = new CuSqlChunk()
                .append("INSERT INTO CEMI.CU_CEMI_AWD_BUDG_EXTR_AWD_T ")
                .append("(AWD_EXTR_FILE_RUN_DATE, AWD_ID, AWD_REF_ID, COMPANY) ")
                .append("SELECT DISTINCT EXTR_FILE_RUNDATE, CGPRPSL_NBR, AWD_REF_ID, COMPANY ")
                .append("FROM CEMI.CU_CEMI_EXTR_AWD_TAB_SUBMIT_AWD_T ")
                .append("WHERE EXTR_FILE_RUNDATE = ").appendAsParameter(awardExtractFileRunDate)
                .toQuery();

        final int numRowsInserted = executeUpdate(query);
        LOG.info("queryAndStoreAwardExtractDataForAwardBudgetExtract, Found {} awards to extract", numRowsInserted);
    }

}
