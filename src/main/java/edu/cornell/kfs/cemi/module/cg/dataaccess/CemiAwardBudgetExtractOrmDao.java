package edu.cornell.kfs.cemi.module.cg.dataaccess;

import java.util.stream.Stream;

import edu.cornell.kfs.cemi.module.cg.batch.businessobject.CemiAwardBudgetExtractAwardDataBo;

public interface CemiAwardBudgetExtractOrmDao {

    Stream<CemiAwardBudgetExtractAwardDataBo> getAwardExtractDataForCemiAwardBudgetExtractAsCloseableStream();

}
