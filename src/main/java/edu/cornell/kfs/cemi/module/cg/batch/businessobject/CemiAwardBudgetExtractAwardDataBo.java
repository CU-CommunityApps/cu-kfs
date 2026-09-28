package edu.cornell.kfs.cemi.module.cg.batch.businessobject;

import org.kuali.kfs.krad.bo.PersistableBusinessObjectBase;

public class CemiAwardBudgetExtractAwardDataBo extends PersistableBusinessObjectBase {

    /* Award data copied from the Submit Award extract table, used as the scope for the Award Budget extract. */

    private String awardExtractFileRunDate;
    private String awardId;
    private String awardReferenceId;
    private String company;

    public CemiAwardBudgetExtractAwardDataBo(String awardExtractFileRunDate, String awardId,
            String awardReferenceId, String company) {
        this.awardExtractFileRunDate = awardExtractFileRunDate;
        this.awardId = awardId;
        this.awardReferenceId = awardReferenceId;
        this.company = company;
    }

    public CemiAwardBudgetExtractAwardDataBo() {
    }

    public String getAwardExtractFileRunDate() {
        return awardExtractFileRunDate;
    }

    public void setAwardExtractFileRunDate(String awardExtractFileRunDate) {
        this.awardExtractFileRunDate = awardExtractFileRunDate;
    }

    public String getAwardId() {
        return awardId;
    }

    public void setAwardId(String awardId) {
        this.awardId = awardId;
    }

    public String getAwardReferenceId() {
        return awardReferenceId;
    }

    public void setAwardReferenceId(String awardReferenceId) {
        this.awardReferenceId = awardReferenceId;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

}
