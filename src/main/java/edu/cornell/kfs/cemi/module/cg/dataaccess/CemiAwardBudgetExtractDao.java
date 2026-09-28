package edu.cornell.kfs.cemi.module.cg.dataaccess;

public interface CemiAwardBudgetExtractDao {

    void clearExistingListOfExtractableAwardExtractData();

    void queryAndStoreAwardExtractDataForAwardBudgetExtract(String awardExtractFileRunDate);

}
