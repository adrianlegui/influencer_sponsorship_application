package com.adrianlegui.influencer_sponsorship_application.adapter.rest.controller;

import com.adrianlegui.influencer_sponsorship_application.application.dto.BrandDTO;
import com.adrianlegui.influencer_sponsorship_application.application.usecase.BrandApplicationService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
public class BrandControllerIntegrationTest {

    @Autowired
    private BrandApplicationService brandApplicationService;

    @Test
    void createBrandWorks() {
        BrandDTO brand = new BrandDTO();
        brand.setName("Test Brand");
        brand.setIndustry("Retail");
        brand.setBudget(BigDecimal.valueOf(5000));

        BrandDTO created = brandApplicationService.createBrand(brand);
        assertNotNull(created.getId());
        assertEquals("Test Brand", created.getName());
    }

    @Test
    void findBrandWorks() {
        BrandDTO brand = new BrandDTO();
        brand.setName("Another Brand");
        brand.setIndustry("Tech");
        brand.setBudget(BigDecimal.valueOf(10000));

        BrandDTO created = brandApplicationService.createBrand(brand);
        BrandDTO found = brandApplicationService.findBrandById(created.getId());
        assertNotNull(found);
        assertEquals(created.getId(), found.getId());
    }

    @Test
    void listBrandsWorks() {
        Page<BrandDTO> page = brandApplicationService.findBrands(PageRequest.of(0, 10));
        assertNotNull(page);
        assertTrue(page.getTotalElements() >= 0);
    }

    @Test
    void updateBrandWorks() {
        BrandDTO brand = new BrandDTO();
        brand.setName("Original");
        brand.setIndustry("Retail");
        brand.setBudget(java.math.BigDecimal.valueOf(1000));

        BrandDTO created = brandApplicationService.createBrand(brand);
        created.setName("Updated");
        BrandDTO updated = brandApplicationService.updateBrand(created);
        assertEquals("Updated", updated.getName());
    }

    @Test
    void deleteBrandWorks() {
        BrandDTO brand = new BrandDTO();
        brand.setName("ToDelete");
        brand.setIndustry("Tech");
        brand.setBudget(java.math.BigDecimal.valueOf(1000));

        BrandDTO created = brandApplicationService.createBrand(brand);
        Long id = created.getId();
        brandApplicationService.deleteBrand(id);
        BrandDTO after = brandApplicationService.findBrandById(id);
        assertNull(after);
    }
}
