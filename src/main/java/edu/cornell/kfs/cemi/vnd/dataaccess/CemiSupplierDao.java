package edu.cornell.kfs.cemi.vnd.dataaccess;
    
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import edu.cornell.kfs.cemi.vnd.batch.businessobject.CemiSupplierClassificationMappingBo;

public interface CemiSupplierDao {

    void clearExistingListOfBaseVendorData();
    
    void clearExistingListOfExtractableVendorIds();
    
    void updateSupplierExtractQuerySettings(final LocalDate fromDate, final LocalDate toDate);
    
    void prepareBaseVendorDataNeededForMainVendorIdQuery();
    
    void queryAndStoreVendorIdsForSupplierExtract();

    Map<String, String> getPaymentTermsMappings();

    Map<String, String> getUnitOfMeasureMappings();

    List<CemiSupplierClassificationMappingBo> getSupplierClassificationMappings();

    boolean isB2BVendor(final Integer vendorHeaderGeneratedIdentifier, final Integer vendorDetailAssignedIdentifier);

}
