package edu.cornell.kfs.cemi.module.cg.batch.factory;

import java.text.MessageFormat;

import org.apache.commons.lang3.Validate;

import edu.cornell.kfs.cemi.module.cg.CemiAwardBudgetConstants;
import edu.cornell.kfs.cemi.module.cg.CemiAwardConstants;
import edu.cornell.kfs.cemi.module.cg.batch.businessobject.CemiAwardBudgetExtractAwardDataBo;
import edu.cornell.kfs.cemi.module.cg.batch.businessobject.CemiAwardBudgetFileBudgetTemplateTabRowBo;
import edu.cornell.kfs.cemi.sys.CemiBaseConstants;

public class CemiAwardBudgetFileBudgetTemplateTabRowBoFactory {

    private CemiAwardBudgetExtractAwardDataBo awardExtractData;
    private String jobRunDateString;
    private boolean maskSensitiveData = true;

    public CemiAwardBudgetFileBudgetTemplateTabRowBoFactory(final CemiAwardBudgetExtractAwardDataBo awardExtractData,
            final String jobRunDateString, final boolean maskSensitiveData) {
        Validate.validState(awardExtractData != null,
                "awardExtractData cannot be null for CemiAwardBudgetFileBudgetTemplateTabRowBoFactory.");
        Validate.validState(jobRunDateString != null,
                "jobRunDateString cannot be null for CemiAwardBudgetFileBudgetTemplateTabRowBoFactory.");
        this.awardExtractData = awardExtractData;
        this.jobRunDateString = jobRunDateString;
        this.maskSensitiveData = maskSensitiveData;
    }

    public CemiAwardBudgetFileBudgetTemplateTabRowBo createCemiAwardBudgetFileBudgetTemplateTabRowBo() {
        final CemiAwardBudgetFileBudgetTemplateTabRowBo budgetTemplateTabDataRow = new CemiAwardBudgetFileBudgetTemplateTabRowBo();

        // Reference information related to business object being created that must be specified.
        // Both of these attributes are being set by abstract class CemiOrmDataBuilderBase when storeSheetRow is invoked.
        //      attribute jobRunRowIndex
        //      attribute jobRunDateString

        //Format and assign data values for these attributes as defined by the Huron mapping template specification.
        budgetTemplateTabDataRow.setProposalNumberUsedForDataRow(awardExtractData.getAwardId());
        budgetTemplateTabDataRow.setSpreadsheetKey(awardExtractData.getAwardReferenceId());
        budgetTemplateTabDataRow.setPlanTemplateId(buildPlanTemplateIdForAward(awardExtractData.getAwardReferenceId()));
        budgetTemplateTabDataRow.setCompany(awardExtractData.getCompany());
        budgetTemplateTabDataRow.setPlanStructure(CemiAwardConstants.AWARD);
        budgetTemplateTabDataRow.setEntryType(CemiAwardConstants.AWARD);
        budgetTemplateTabDataRow.setBudgetSource(awardExtractData.getAwardReferenceId());
        budgetTemplateTabDataRow.setDefaultReportingCurrency(CemiAwardConstants.CURRENCY_USD);
        budgetTemplateTabDataRow.setDefaultBalancedAmendmentReference(CemiAwardConstants.NO);

        //Attributes specified as blank in the Huron mapping template specification.
        budgetTemplateTabDataRow.setAddOnly(CemiBaseConstants.EMPTY_STRING);
        budgetTemplateTabDataRow.setPlanTemplate(CemiBaseConstants.EMPTY_STRING);
        budgetTemplateTabDataRow.setIsInactive(CemiBaseConstants.EMPTY_STRING);
        budgetTemplateTabDataRow.setOrganizationAsOfDateReference(CemiBaseConstants.EMPTY_STRING);
        budgetTemplateTabDataRow.setTopPlanHierarchy(CemiBaseConstants.EMPTY_STRING);
        budgetTemplateTabDataRow.setIncludeAllOrganizationsUnderTopPlanHierarchyReference(CemiBaseConstants.EMPTY_STRING);
        budgetTemplateTabDataRow.setOrganizations(CemiBaseConstants.EMPTY_STRING);
        budgetTemplateTabDataRow.setRollUpSubordinateReference(CemiBaseConstants.EMPTY_STRING);
        budgetTemplateTabDataRow.setStatisticType(CemiBaseConstants.EMPTY_STRING);
        budgetTemplateTabDataRow.setBudgetSourceId(CemiBaseConstants.EMPTY_STRING);
        budgetTemplateTabDataRow.setPlanName(CemiBaseConstants.EMPTY_STRING);
        budgetTemplateTabDataRow.setEnableMulticurrencyReference(CemiBaseConstants.EMPTY_STRING);
        budgetTemplateTabDataRow.setCurrencyRateType(CemiBaseConstants.EMPTY_STRING);
        budgetTemplateTabDataRow.setCurrencyRateTypeForBudgetSpend(CemiBaseConstants.EMPTY_STRING);
        budgetTemplateTabDataRow.setAmendmentIncreaseParentDisabled(CemiBaseConstants.EMPTY_STRING);
        budgetTemplateTabDataRow.setEnableForAllocationsReference(CemiBaseConstants.EMPTY_STRING);
        budgetTemplateTabDataRow.setValidateExpenseAccountAmendmentsReference(CemiBaseConstants.EMPTY_STRING);
        budgetTemplateTabDataRow.setRowId(CemiBaseConstants.EMPTY_STRING);
        budgetTemplateTabDataRow.setFiscalYear(CemiBaseConstants.EMPTY_STRING);
        budgetTemplateTabDataRow.setFiscalSchedule(CemiBaseConstants.EMPTY_STRING);
        budgetTemplateTabDataRow.setFromYear(CemiBaseConstants.EMPTY_STRING);
        budgetTemplateTabDataRow.setFromFiscalSchedule(CemiBaseConstants.EMPTY_STRING);
        budgetTemplateTabDataRow.setFromSummaryPeriod(CemiBaseConstants.EMPTY_STRING);
        budgetTemplateTabDataRow.setFromFiscalPostingInterval(CemiBaseConstants.EMPTY_STRING);
        budgetTemplateTabDataRow.setVirtualParentProjectBudgetStartDateReference(CemiBaseConstants.EMPTY_STRING);
        budgetTemplateTabDataRow.setToYear(CemiBaseConstants.EMPTY_STRING);
        budgetTemplateTabDataRow.setToFiscalSchedule(CemiBaseConstants.EMPTY_STRING);
        budgetTemplateTabDataRow.setToSummaryPeriod(CemiBaseConstants.EMPTY_STRING);
        budgetTemplateTabDataRow.setToFiscalPostingInterval(CemiBaseConstants.EMPTY_STRING);
        budgetTemplateTabDataRow.setVirtualParentProjectBudgetEndDateReference(CemiBaseConstants.EMPTY_STRING);
        budgetTemplateTabDataRow.setLinkedVirtualChildrenBudgets(CemiBaseConstants.EMPTY_STRING);
        budgetTemplateTabDataRow.setCurrencyRateTypeForBudget(CemiBaseConstants.EMPTY_STRING);
        budgetTemplateTabDataRow.setProject(CemiBaseConstants.EMPTY_STRING);
        budgetTemplateTabDataRow.setPlanCalculationType(CemiBaseConstants.EMPTY_STRING);
        budgetTemplateTabDataRow.setAssignPlanAs(CemiBaseConstants.EMPTY_STRING);

        return budgetTemplateTabDataRow;
    }

    private String buildPlanTemplateIdForAward(final String awardReferenceId) {
        return MessageFormat.format(CemiAwardBudgetConstants.PLAN_TEMPLATE_ID_FORMAT, awardReferenceId);
    }

}
