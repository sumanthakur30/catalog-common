package com.shopmanagement.catalog.common;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProductCatalogFilterSupportTest {

    @Test
    void pharmacyCannotSeeLabTestsOrConsultations() {
        assertFalse(ProductCatalogFilterSupport.matchesContext(
                product("CBC", "Complete Blood Count", "LAB", "Blood Test", null),
                ProductCatalogContext.PHARMACY));
        assertFalse(ProductCatalogFilterSupport.matchesContext(
                product("OPD-1", "General OPD Consultation", "SERVICE", "Consultation", null),
                ProductCatalogContext.PHARMACY));
        assertTrue(ProductCatalogFilterSupport.matchesContext(
                product("PCM", "Paracetamol", "MEDICINE", "Analgesic", "H"),
                ProductCatalogContext.PHARMACY));
    }

    @Test
    void pathologyCannotSeeMedicines() {
        assertFalse(ProductCatalogFilterSupport.matchesContext(
                product("PCM", "Paracetamol", "MEDICINE", "Analgesic", "H"),
                ProductCatalogContext.PATHOLOGY));
        assertTrue(ProductCatalogFilterSupport.matchesContext(
                product("CBC", "Complete Blood Count", "LAB", "Blood Test", null),
                ProductCatalogContext.PATHOLOGY));
    }

    @Test
    void pharmacyIncludesMedicineWithPackagingProfileOnly() {
        assertTrue(ProductCatalogFilterSupport.matchesContext(
                product("PANTOP-D", "Pantop D", null, "Gastro", null, null, null, "STRIP"),
                ProductCatalogContext.PHARMACY));
    }

    @Test
    void pharmacyIncludesMedicalDeviceAsConsumable() {
        assertTrue(ProductCatalogFilterSupport.matchesContext(
                product("THERM-01", "Digital Thermometer", "MEDICAL_DEVICE", "Device", null, null, null, null),
                ProductCatalogContext.PHARMACY));
    }

    @Test
    void pharmacyIncludesMedicineLikeNameWithoutExplicitType() {
        assertTrue(ProductCatalogFilterSupport.matchesContext(
                product("PANTOP-D", "Pantoprazole 40 mg Tablet 10s", null, "Gastro", null),
                ProductCatalogContext.PHARMACY));
    }

    private static CatalogProductView product(
            String code, String name, String type, String category, String schedule) {
        return product(code, name, type, category, schedule, null, null, null);
    }

    private static CatalogProductView product(
            String code,
            String name,
            String type,
            String category,
            String schedule,
            String genericName,
            String dosageForm,
            String packagingType) {
        return new CatalogProductView() {
            @Override
            public String getProductType() {
                return type;
            }

            @Override
            public String getCategory() {
                return category;
            }

            @Override
            public String getName() {
                return name;
            }

            @Override
            public String getCode() {
                return code;
            }

            @Override
            public String getMedicineScheduleType() {
                return schedule;
            }

            @Override
            public String getMedicineGenericName() {
                return genericName;
            }

            @Override
            public String getMedicineDosageForm() {
                return dosageForm;
            }

            @Override
            public String getMedicinePackagingType() {
                return packagingType;
            }

            @Override
            public Long getGlobalMedicineId() {
                return null;
            }
        };
    }
}
