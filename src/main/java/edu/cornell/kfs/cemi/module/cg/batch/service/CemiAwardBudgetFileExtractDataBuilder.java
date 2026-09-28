package edu.cornell.kfs.cemi.module.cg.batch.service;

import java.util.Iterator;

import edu.cornell.kfs.cemi.module.cg.batch.businessobject.CemiAwardBudgetExtractAwardDataBo;

public interface CemiAwardBudgetFileExtractDataBuilder {

    void writeAwardBudgetFileBudgetTemplateTabExtractDataToIntermediateStorage(
            final Iterator<CemiAwardBudgetExtractAwardDataBo> awardExtractDataRows);

}
