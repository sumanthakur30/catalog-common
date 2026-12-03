package com.shopmanagement.catalog.common;

/**
 * Minimal product shape for catalog category resolution across services.
 */
public interface CatalogProductView {

    String getProductType();

    String getCategory();

    String getName();

    String getCode();

    /** Medicine schedule type (H, H1, X, OTC, etc.) when available. */
    String getMedicineScheduleType();

    /** Linked platform master row — always billable as medicine in pharmacy context. */
    default Long getGlobalMedicineId() {
        return null;
    }

    default String getMedicineGenericName() {
        return null;
    }

    default String getMedicineDosageForm() {
        return null;
    }

    default String getMedicinePackagingType() {
        return null;
    }
}
