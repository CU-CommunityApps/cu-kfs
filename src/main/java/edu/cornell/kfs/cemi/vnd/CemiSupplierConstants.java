package edu.cornell.kfs.cemi.vnd;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.kuali.kfs.sys.KFSConstants;
import org.kuali.kfs.vnd.VendorConstants;
import org.kuali.kfs.vnd.VendorConstants.AddressTypes;

import edu.cornell.kfs.coa.businessobject.options.CuCheckingSavingsValuesFinder.BankAccountTypes;
import edu.cornell.kfs.vnd.CUVendorConstants;
import edu.cornell.kfs.vnd.CUVendorConstants.CUAddressTypes;

public final class CemiSupplierConstants {

    public static final String EMPTY_STRING = KFSConstants.EMPTY_STRING;
    
    public static final String SUPPLIER_ID_FORMAT = "'SUP'000000";
    public static final String SUPPLIER_REFERENCE_ID_FORMAT = "SUP_{0}-{1}";
    public static final String ADDRESS_ID_FORMAT = "{0}_{1}_{2}";
    public static final String EMAIL_ID_FORMAT = "{0}_{1}_{2}";
    public static final String PHONE_ID_FORMAT = "{0}_{1}_{2}";
    public static final String BANK_ACCOUNT_ID_FORMAT = "{0}_{1}_{2}";
    public static final int SUPPLIER_HEADER_ROWS_PER_SHEET = 6;
    public static final int MAX_SUPPLIER_BANK_ACCOUNT_ENTRIES = 3;
    public static final int MAX_SUPPLIER_EMAIL_ENTRIES = 7;
    public static final int MAX_ADDRESS_USES = 4;
    public static final int MAX_ADDRESS_TENANTED_USES = 4;
    public static final int MAX_PHONE_USES = 4;
    public static final int MAX_PHONE_TENANTED_USES = 4;
    public static final int MAX_EMAIL_USES = 4;
    public static final int MAX_EMAIL_TENANTED_USES = 4;
    public static final int MAX_ACCOUNT_ACCEPTED_PAYMENT_TYPES = 3;
    public static final int MAX_ACCOUNT_PAYMENT_TYPES = 3;
    public static final int MAX_SUPPLIER_ACCEPTED_PAYMENT_TYPES = 3;
    public static final int MAX_SUPPLIER_ALIASES = 2;
    public static final int MAX_SUPPLIER_CLASSIFICATIONS = 2;
    public static final int MIN_DIGIT_COUNT_FOR_ASSUMED_FOREIGN_PHONE = 11;

    public static final String SUPPLIER_OUTPUT_DEFINITION_FILE_PATH_SUFFIX = "vnd/batch/CemiSupplierExtractFileOutputDefinition.xml";
    public static final String SUPPLIER_TEMPLATE_WORKBOOK_FILE_PATH_SUFFIX = "vnd/batch/Supplier.xlsx";
    public static final String SUPPLIER_EXTRACT_FILENAME_PREFIX = "Supplier_ITH_";
    public static final String SUPPLIER_EXTRACT_PLAIN_FILENAME = "Supplier.xlsx";

    public static final String DEFAULT_SUPPLIER_CATEGORY = "Foundation_Default";
    public static final String PAYMENT_TYPE_ACH_MANUAL = "ACH_Manual";
    public static final String PAYMENT_TYPE_OUTSOURCED_CHECK = "Outsourced_Check";
    public static final String PAYMENT_TYPE_CHECK = "Check";
    public static final String PAYMENT_TYPE_FX_PAYMENTS = "FX_Payments";
    public static final String PAYMENT_TYPE_WIRE_MANUAL = "Wire_Manual";
    public static final String PAYMENT_TERMS_UNKNOWN = "Unknown";
    public static final String DEFAULT_CURRENCY = "USD";
    public static final String DEFAULT_NAME_USAGE = "Reference";
    public static final String DEFAULT_ADDRESS_TYPE = "BUSINESS";
    public static final String DEFAULT_INTERNATIONAL_PHONE_TYPE = "1";
    public static final String DEFAULT_PHONE_DEVICE_TYPE = "Telephone";

    public static final String USA_EIN_TAX_TYPE = "USA-EIN";
    public static final String USA_SSN_TAX_TYPE = "USA-SSN";

    public static final String CHECKING_ACCOUNT_TYPE = "DDA";
    public static final String SAVINGS_ACCOUNT_TYPE = "SA";

    public static final String DUMMY_TAX_ID = "XXXXXXXXX";
    public static final String DUMMY_ACCOUNT_NUMBER = "XXXXXXXXX";
    public static final String ALTERNATE_NAME_USAGE_DEFAULT_VALUE = "Reference";
    public static final String COUNTRY_CODE_UNITED_STATES = KFSConstants.COUNTRY_CODE_UNITED_STATES;

    public static final class UsageIds {
        public static final String BILLING = "BILLING";
        public static final String PROCUREMENT = "PROCUREMENT";
        public static final String REMIT = "REMIT";
        public static final String SHIPPING = "SHIPPING";
        public static final String TAX_REPORTING = "TAX_REPORTING";
    }

    public static final class TenantedUsageIds {
        public static final String BILLING = "Billing";
        public static final String PROCUREMENT = "Procurement";
        public static final String REMIT_TO = "Remit_To";
        public static final String SHIPPING = "Shipping";
        public static final String TAX_REPORTING = "Tax_Reporting";
    }

    public static final Map<String, List<String>> ADDRESS_USES = Map.ofEntries(
            Map.entry(AddressTypes.PURCHASE_ORDER, List.of(UsageIds.PROCUREMENT, UsageIds.SHIPPING)),
            Map.entry(AddressTypes.REMIT, List.of(UsageIds.REMIT)),
            Map.entry(CUAddressTypes.TAX, List.of(UsageIds.TAX_REPORTING))
    );

    public static final Map<String, List<String>> ADDRESS_TENANTED_USES = Map.ofEntries(
            Map.entry(AddressTypes.PURCHASE_ORDER, List.of(TenantedUsageIds.PROCUREMENT, TenantedUsageIds.SHIPPING)),
            Map.entry(AddressTypes.REMIT, List.of(TenantedUsageIds.REMIT_TO)),
            Map.entry(CUAddressTypes.TAX, List.of(TenantedUsageIds.TAX_REPORTING))
    );

    public static final Set<String> EMAIL_EXCLUDED_ADDRESS_TYPES = Set.of(
            AddressTypes.QUOTE, CUAddressTypes.TAX);

    public static final Map<String, String> TAX_ID_TYPES = Map.ofEntries(
            Map.entry(VendorConstants.TAX_TYPE_FEIN, USA_EIN_TAX_TYPE),
            Map.entry(VendorConstants.TAX_TYPE_SSN, USA_SSN_TAX_TYPE)
    );

    public static final Map<String, String> BANK_ACCOUNT_TYPES = Map.ofEntries(
            Map.entry(BankAccountTypes.PERSONAL_CHECKING, CHECKING_ACCOUNT_TYPE),
            Map.entry(BankAccountTypes.PERSONAL_SAVINGS, SAVINGS_ACCOUNT_TYPE),
            Map.entry(BankAccountTypes.CORPORATE_CHECKING, CHECKING_ACCOUNT_TYPE),
            Map.entry(BankAccountTypes.CORPORATE_SAVINGS, SAVINGS_ACCOUNT_TYPE)
    );

    public static final class AllDefinedAddressTypes {
        public static final String PURCHASE_ORDER = VendorConstants.AddressTypes.PURCHASE_ORDER;
        public static final String REMIT = VendorConstants.AddressTypes.REMIT;
        public static final String QUOTE = VendorConstants.AddressTypes.QUOTE;
        public static final String TAX = CUVendorConstants.CUAddressTypes.TAX;
    }

    public static final class CemiQuerySettingsIds {
        public static final String SUPPLIERS = "SUPPLIERS";
    }

    public static final class SupplierExtractSheets {
        public static final String SUPPLIER = "Supplier";
        public static final String ADDRESSES = "Addresses";
        public static final String EMAILS = "Emails";
        public static final String PHONES = "Phones";
        public static final String BANK_ACCOUNTS = "Bank_Accounts";
        public static final String CHILDREN = "Children";
    }

    public static final class TaxAuthorityFormTypes {
        public static final String FORM_1099_MISC = "1099_MISC";
        public static final String FORM_1042S = "1042-S";
    }

    public static final class PurchaseOrderIssueOptions {
        public static final String XML_AUTO = "XML Auto";
        public static final String EMAIL = "Email";
        public static final String PRINT = "Print";
    }
    
    // Phone Types can be created by the functional users in the transactional system.
    // There are no constants class in base code nor Cornell's overlay that lists all phone types.
    // Defining all the values available here for the data conversion efforts (both active and inactive).
    public static final class AllDefinedPhoneTypes {
        public static final String ACCOUNTS_RECEIVABLE_PHONE = "AR";
        public static final String CONTRACT_DEVELOPMENT = "CD";
        public static final String CUSTOMER_SERVICE = "CS";
        public static final String E_INVOICING = "EI";
        public static final String FAX = "FX";
        public static final String INSURANCE = "IN";
        public static final String MOBILE = "MB";
        public static final String PAGER = "PG";
        public static final String MAIN_PHONE_NUMBER = "PH";
        public static final String PURCHASE_ORDER = "PO";
        public static final String PARTS = "PT";
        public static final String SALES = "SA";
        public static final String SERVICE_MAINTENANCE = "SM";
        public static final String TOLL_FREE = "TF";
        public static final String TECHNICAL_SUPPORT = "TS";
        public static final String VENDOR_INFORMATION = "VI";
    }
    
    public static final Map<String, List<String>> PHONE_USES = Map.ofEntries(
            Map.entry(AllDefinedPhoneTypes.ACCOUNTS_RECEIVABLE_PHONE, List.of(UsageIds.REMIT)),
            Map.entry(AllDefinedPhoneTypes.CUSTOMER_SERVICE, List.of(UsageIds.REMIT)),
            Map.entry(AllDefinedPhoneTypes.E_INVOICING, List.of(UsageIds.REMIT)),
            Map.entry(AllDefinedPhoneTypes.FAX, List.of(UsageIds.REMIT)),
            Map.entry(AllDefinedPhoneTypes.INSURANCE, List.of(UsageIds.BILLING, UsageIds.SHIPPING)),
            Map.entry(AllDefinedPhoneTypes.MOBILE, List.of(UsageIds.BILLING, UsageIds.SHIPPING)),
            Map.entry(AllDefinedPhoneTypes.MAIN_PHONE_NUMBER, List.of(UsageIds.PROCUREMENT, UsageIds.REMIT)),
            Map.entry(AllDefinedPhoneTypes.PURCHASE_ORDER, List.of(UsageIds.PROCUREMENT)),
            Map.entry(AllDefinedPhoneTypes.PARTS, List.of(UsageIds.SHIPPING)),
            Map.entry(AllDefinedPhoneTypes.SALES, List.of(UsageIds.BILLING)),
            Map.entry(AllDefinedPhoneTypes.SERVICE_MAINTENANCE, List.of(UsageIds.PROCUREMENT, UsageIds.REMIT)),
            Map.entry(AllDefinedPhoneTypes.TOLL_FREE, List.of(UsageIds.PROCUREMENT, UsageIds.REMIT)),
            Map.entry(AllDefinedPhoneTypes.TECHNICAL_SUPPORT, List.of(UsageIds.PROCUREMENT, UsageIds.REMIT)),
            Map.entry(AllDefinedPhoneTypes.VENDOR_INFORMATION, List.of(
                    UsageIds.PROCUREMENT, UsageIds.REMIT, UsageIds.SHIPPING, UsageIds.BILLING))
    );
    
    public static final Map<String, List<String>> PHONE_TENANTED_USES = Map.ofEntries(
            Map.entry(AllDefinedPhoneTypes.ACCOUNTS_RECEIVABLE_PHONE, List.of(TenantedUsageIds.REMIT_TO)),
            Map.entry(AllDefinedPhoneTypes.CUSTOMER_SERVICE, List.of(TenantedUsageIds.REMIT_TO)),
            Map.entry(AllDefinedPhoneTypes.E_INVOICING, List.of(TenantedUsageIds.REMIT_TO)),
            Map.entry(AllDefinedPhoneTypes.FAX, List.of(TenantedUsageIds.REMIT_TO)),
            Map.entry(AllDefinedPhoneTypes.INSURANCE, List.of(TenantedUsageIds.BILLING, TenantedUsageIds.SHIPPING)),
            Map.entry(AllDefinedPhoneTypes.MOBILE, List.of(TenantedUsageIds.BILLING, TenantedUsageIds.SHIPPING)),
            Map.entry(AllDefinedPhoneTypes.MAIN_PHONE_NUMBER, List.of(TenantedUsageIds.PROCUREMENT, TenantedUsageIds.REMIT_TO)),
            Map.entry(AllDefinedPhoneTypes.PURCHASE_ORDER, List.of(TenantedUsageIds.PROCUREMENT)),
            Map.entry(AllDefinedPhoneTypes.PARTS, List.of(TenantedUsageIds.SHIPPING)),
            Map.entry(AllDefinedPhoneTypes.SALES, List.of(TenantedUsageIds.BILLING)),
            Map.entry(AllDefinedPhoneTypes.SERVICE_MAINTENANCE, List.of(TenantedUsageIds.PROCUREMENT, TenantedUsageIds.REMIT_TO)),
            Map.entry(AllDefinedPhoneTypes.TOLL_FREE, List.of(TenantedUsageIds.PROCUREMENT, TenantedUsageIds.REMIT_TO)),
            Map.entry(AllDefinedPhoneTypes.TECHNICAL_SUPPORT, List.of(TenantedUsageIds.PROCUREMENT, TenantedUsageIds.REMIT_TO)),
            Map.entry(AllDefinedPhoneTypes.VENDOR_INFORMATION, List.of(
                    TenantedUsageIds.PROCUREMENT, TenantedUsageIds.REMIT_TO, TenantedUsageIds.SHIPPING, TenantedUsageIds.BILLING))
    );

}
