package edu.cornell.kfs.cemi.module.cg.batch.service.impl;

import java.time.LocalDateTime;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Validate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.kuali.kfs.core.api.config.Environment;
import org.kuali.kfs.krad.service.BusinessObjectService;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import edu.cornell.kfs.cemi.module.cg.CemiAwardBudgetConstants;
import edu.cornell.kfs.cemi.module.cg.batch.businessobject.CemiAwardBudgetExtractAwardDataBo;
import edu.cornell.kfs.cemi.module.cg.CemiAwardBudgetParameterConstants;
import edu.cornell.kfs.cemi.module.cg.batch.CreateCemiAwardBudgetExtractStep;
import edu.cornell.kfs.cemi.module.cg.batch.service.CemiAwardBudgetExtractService;
import edu.cornell.kfs.cemi.module.cg.dataaccess.CemiAwardBudgetExtractDao;
import edu.cornell.kfs.cemi.module.cg.dataaccess.CemiAwardBudgetExtractOrmDao;
import edu.cornell.kfs.cemi.sys.batch.service.impl.CemiDataExtractServiceBase;
import edu.cornell.kfs.cemi.sys.util.CemiUtils;

public class CemiAwardBudgetExtractServiceImpl extends CemiDataExtractServiceBase
        implements CemiAwardBudgetExtractService {

    private static final Logger LOG = LogManager.getLogger();

    private CemiAwardBudgetExtractOrmDao cemiAwardBudgetExtractOrmDao;
    private CemiAwardBudgetExtractDao cemiAwardBudgetExtractDao;
    private BusinessObjectService businessObjectService;

    public CemiAwardBudgetExtractServiceImpl(final Environment environment) {
        super(environment);
    }

    @Override
    protected List<String> getExtractSpecificParameterNamesToLog() {
        return List.of(CemiAwardBudgetParameterConstants.CEMI_AWARD_BUDGET_EXTRACT_AWARD_DATETIME);
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @Override
    public void resetState() {
        LOG.info("resetState, Deleting the list of keys representing extractable business objects from"
                + " the previous run (if present)...");
        cemiAwardBudgetExtractDao.clearExistingListOfExtractableAwardExtractData();
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @Override
    public void captureInScopeBusinessObjectKeysToProcessingTable() {
        final String awardExtractFileRunDate = getAwardExtractJobRunDate();
        LOG.info("captureInScopeBusinessObjectKeysToProcessingTable, Querying and storing the Award data "
                + "from the Submit Award extract run dated {}...", awardExtractFileRunDate);
        cemiAwardBudgetExtractDao.queryAndStoreAwardExtractDataForAwardBudgetExtract(awardExtractFileRunDate);
    }

    private String getAwardExtractJobRunDate() {
        final String awardExtractFileRunDate = parameterService.getParameterValueAsString(
                CreateCemiAwardBudgetExtractStep.class,
                CemiAwardBudgetParameterConstants.CEMI_AWARD_BUDGET_EXTRACT_AWARD_DATETIME);
        Validate.validState(StringUtils.isNotBlank(awardExtractFileRunDate), "Parameter %s should not have been blank",
                CemiAwardBudgetParameterConstants.CEMI_AWARD_BUDGET_EXTRACT_AWARD_DATETIME);
        return awardExtractFileRunDate;
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @Override
    public void generateIntermediateExtractData(final LocalDateTime jobRunDate) {
        LOG.info("generateIntermediateExtractData, Generating data rows for {} spreadsheet and placing in "
                + "intermediate storage...", CemiAwardBudgetConstants.AWARD_BUDGET_EXTRACT_PLAIN_FILENAME);

        try (
                final Stream<CemiAwardBudgetExtractAwardDataBo> awardExtractDataRows =
                        cemiAwardBudgetExtractOrmDao.getAwardExtractDataForCemiAwardBudgetExtractAsCloseableStream();
        ) {
            final String jobRunDateString = CemiUtils.generateBatchJobRunDateAsString(jobRunDate);
            final CemiAwardBudgetFileExtractDataBuilderDefaultImpl dataBuilder =
                    new CemiAwardBudgetFileExtractDataBuilderDefaultImpl(businessObjectService, jobRunDateString,
                            shouldMaskCemiSensitiveData());
            final Iterator<CemiAwardBudgetExtractAwardDataBo> awardExtractDataIterator = awardExtractDataRows.iterator();
            dataBuilder.writeAwardBudgetFileBudgetTemplateTabExtractDataToIntermediateStorage(awardExtractDataIterator);
        }
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @Override
    public void generateDataConversionExtractFile(final LocalDateTime jobRunDate) {
        LOG.info("generateDataConversionExtractFile, Starting creation of CEMI Extract file {}",
                CemiAwardBudgetConstants.AWARD_BUDGET_EXTRACT_PLAIN_FILENAME);
        generateFileForDataExtract(jobRunDate, CemiAwardBudgetConstants.AWARD_BUDGET_EXTRACT_PLAIN_FILENAME,
                CemiAwardBudgetConstants.AWARD_BUDGET_EXTRACT_FILENAME_PREFIX);
    }

    @Override
    protected Class<?> getComponentClassForDataExtractParameter() {
        return CreateCemiAwardBudgetExtractStep.class;
    }

    @Override
    protected String getOutputDefinitionFilePathSuffix() {
        return CemiAwardBudgetConstants.AWARD_BUDGET_OUTPUT_DEFINITION_PATH_SUFFIX;
    }

    @Override
    protected String getTemplateWorkbookFilePathSuffix() {
        return CemiAwardBudgetConstants.AWARD_BUDGET_TEMPLATE_WORKBOOK_FILE_PATH_SUFFIX;
    }

    public void setCemiAwardBudgetExtractOrmDao(CemiAwardBudgetExtractOrmDao cemiAwardBudgetExtractOrmDao) {
        this.cemiAwardBudgetExtractOrmDao = cemiAwardBudgetExtractOrmDao;
    }

    public void setCemiAwardBudgetExtractDao(CemiAwardBudgetExtractDao cemiAwardBudgetExtractDao) {
        this.cemiAwardBudgetExtractDao = cemiAwardBudgetExtractDao;
    }

    public void setBusinessObjectService(BusinessObjectService businessObjectService) {
        this.businessObjectService = businessObjectService;
    }

}
