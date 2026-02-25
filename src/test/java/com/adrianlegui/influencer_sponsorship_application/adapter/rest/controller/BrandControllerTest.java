package com.adrianlegui.influencer_sponsorship_application.adapter.rest.controller;

import com.adrianlegui.influencer_sponsorship_application.adapter.rest.request.CreateBrandRequest;
import com.adrianlegui.influencer_sponsorship_application.adapter.rest.request.UpdateBrandRequest;
import com.adrianlegui.influencer_sponsorship_application.application.dto.BrandDTO;
import com.adrianlegui.influencer_sponsorship_application.application.usecase.BrandApplicationService;
import tools.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.Collections;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BrandController.class)
public class BrandControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private BrandApplicationService brandApplicationService;

    @Test
    void createBrandReturnsCreated() throws Exception {
        CreateBrandRequest req = new CreateBrandRequest();
        req.setName("Acme Corp");
        req.setIndustry("Retail");
        req.setBudget(BigDecimal.valueOf(10000));

        BrandDTO dto = new BrandDTO();
        dto.setId(1L);
        dto.setName("Acme Corp");
        dto.setIndustry("Retail");
        dto.setBudget(BigDecimal.valueOf(10000));

        when(brandApplicationService.createBrand(org.mockito.ArgumentMatchers.any()))
                .thenReturn(dto);

        mockMvc.perform(post("/api/v1/brands").contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req))).andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Acme Corp"));
    }

    @Test
    void findBrandByIdReturnsOk() throws Exception {
        BrandDTO dto = new BrandDTO();
        dto.setId(1L);
        dto.setName("Acme");

        when(brandApplicationService.findBrandById(1L)).thenReturn(dto);

        mockMvc.perform(get("/api/v1/brands/1")).andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1)).andExpect(jsonPath("$.name").value("Acme"));
    }

    @Test
    void findBrandByIdNotFoundReturnsNotFound() throws Exception {
        when(brandApplicationService.findBrandById(999L)).thenReturn(null);

        mockMvc.perform(get("/api/v1/brands/999")).andExpect(status().isNotFound());
    }

    @Test
    void updateBrandReturnsOk() throws Exception {
        UpdateBrandRequest req = new UpdateBrandRequest();
        req.setName("Updated");
        req.setIndustry("Tech");
        req.setBudget(BigDecimal.valueOf(5000));

        BrandDTO dto = new BrandDTO();
        dto.setId(1L);
        dto.setName("Updated");
        dto.setIndustry("Tech");

        when(brandApplicationService.updateBrand(org.mockito.ArgumentMatchers.any()))
                .thenReturn(dto);

        mockMvc.perform(put("/api/v1/brands/1").contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req))).andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated"));
    }

    @Test
    void deleteBrandReturnsNoContent() throws Exception {
        mockMvc.perform(delete("/api/v1/brands/1")).andExpect(status().isNoContent());
    }

    @Test
    void listBrandsReturnsOk() throws Exception {
        BrandDTO dto = new BrandDTO();
        dto.setId(1L);
        dto.setName("Acme");

        Page<BrandDTO> page =
                new PageImpl<>(Collections.singletonList(dto), PageRequest.of(0, 10), 1);

        when(brandApplicationService.findBrands(org.mockito.ArgumentMatchers.any()))
                .thenReturn(page);

        mockMvc.perform(get("/api/v1/brands?page=0&size=10&sort=id,asc")).andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].id").value(1))
                .andExpect(jsonPath("$.totalElements").value(1));
    }
}
