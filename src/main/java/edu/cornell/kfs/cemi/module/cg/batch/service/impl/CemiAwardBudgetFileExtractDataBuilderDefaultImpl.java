package edu.cornell.kfs.cemi.module.cg.batch.service.impl;

import java.util.Iterator;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.kuali.kfs.krad.service.BusinessObjectService;

import edu.cornell.kfs.cemi.module.cg.batch.businessobject.CemiAwardBudgetExtractAwardDataBo;
import edu.cornell.kfs.cemi.module.cg.batch.businessobject.CemiAwardBudgetFileBudgetTemplateTabRowBo;
import edu.cornell.kfs.cemi.module.cg.batch.factory.CemiAwardBudgetFileBudgetTemplateTabRowBoFactory;
import edu.cornell.kfs.cemi.module.cg.batch.service.CemiAwardBudgetFileExtractDataBuilder;
import edu.cornell.kfs.cemi.sys.batch.service.impl.CemiOrmDataBuilderBase;

public class CemiAwardBudgetFileExtractDataBuilderDefaultImpl extends CemiOrmDataBuilderBase
        implements CemiAwardBudgetFileExtractDataBuilder {

    private static final Logger LOG = LogManager.getLogger();

    protected final boolean maskSensitiveData;

    public CemiAwardBudgetFileExtractDataBuilderDefaultImpl(
            final BusinessObjectService businessObjectService, final String jobRunDateString,
            final boolean maskSensitiveData) {
        super(businessObjectService, jobRunDateString, CemiAwardBudgetFileBudgetTemplateTabRowBo.class);
        this.maskSensitiveData = maskSensitiveData;
    }

    @Override
    public void writeAwardBudgetFileBudgetTemplateTabExtractDataToIntermediateStorage(
            final Iterator<CemiAwardBudgetExtractAwardDataBo> awardExtractDataRows) {
        int numberOfRowsWritten = 0;
        while (awardExtractDataRows.hasNext()) {
            final CemiAwardBudgetExtractAwardDataBo awardExtractData = awardExtractDataRows.next();
            createAndStoreBudgetTemplateTabRow(awardExtractData);
            numberOfRowsWritten++;
        }
        LOG.info("writeAwardBudgetFileBudgetTemplateTabExtractDataToIntermediateStorage, Finished writing {} "
                + "Budget Template tab data rows.", numberOfRowsWritten);
    }

    private void createAndStoreBudgetTemplateTabRow(final CemiAwardBudgetExtractAwardDataBo awardExtractData) {
        final CemiAwardBudgetFileBudgetTemplateTabRowBoFactory budgetTemplateTabRowBoFactory =
                new CemiAwardBudgetFileBudgetTemplateTabRowBoFactory(awardExtractData, jobRunDateString,
                        maskSensitiveData);
        storeSheetRow(budgetTemplateTabRowBoFactory.createCemiAwardBudgetFileBudgetTemplateTabRowBo());
    }

}
