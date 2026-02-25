package com.adrianlegui.influencer_sponsorship_application.adapter.rest.controller;

import com.adrianlegui.influencer_sponsorship_application.adapter.rest.request.CreateOfferRequest;
import com.adrianlegui.influencer_sponsorship_application.adapter.rest.request.UpdateOfferRequest;
import com.adrianlegui.influencer_sponsorship_application.application.dto.OfferDTO;
import com.adrianlegui.influencer_sponsorship_application.application.usecase.OfferApplicationService;
import tools.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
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

@org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest(OfferController.class)
public class OfferControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private OfferApplicationService offerApplicationService;

    @Test
    void createOfferReturnsCreated() throws Exception {
        CreateOfferRequest req = new CreateOfferRequest();
        req.setBrandId(1L);
        req.setInfluencerId(2L);
        req.setAmount(BigDecimal.valueOf(500));
        req.setDescription("Sponsorship Deal");
        req.setStatus("PENDING");

        OfferDTO dto = new OfferDTO();
        dto.setId(1L);
        dto.setBrandId(1L);
        dto.setInfluencerId(2L);
        dto.setAmount(BigDecimal.valueOf(500));
        dto.setDescription("Sponsorship Deal");
        dto.setStatus("PENDING");

        when(offerApplicationService.createOffer(org.mockito.ArgumentMatchers.any()))
                .thenReturn(dto);

        mockMvc.perform(post("/api/v1/offers").contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req))).andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1)).andExpect(jsonPath("$.amount").value(500));
    }

    @Test
    void findOfferByIdReturnsOk() throws Exception {
        OfferDTO dto = new OfferDTO();
        dto.setId(1L);
        dto.setBrandId(1L);
        dto.setInfluencerId(2L);

        when(offerApplicationService.findOfferById(1L)).thenReturn(dto);

        mockMvc.perform(get("/api/v1/offers/1")).andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1)).andExpect(jsonPath("$.brandId").value(1));
    }

    @Test
    void findOfferByIdNotFoundReturnsNotFound() throws Exception {
        when(offerApplicationService.findOfferById(999L)).thenReturn(null);

        mockMvc.perform(get("/api/v1/offers/999")).andExpect(status().isNotFound());
    }

    @Test
    void updateOfferReturnsOk() throws Exception {
        UpdateOfferRequest req = new UpdateOfferRequest();
        req.setBrandId(1L);
        req.setInfluencerId(2L);
        req.setAmount(BigDecimal.valueOf(600));
        req.setDescription("Updated Deal");
        req.setStatus("ACCEPTED");

        OfferDTO dto = new OfferDTO();
        dto.setId(1L);
        dto.setAmount(BigDecimal.valueOf(600));
        dto.setStatus("ACCEPTED");

        when(offerApplicationService.updateOffer(org.mockito.ArgumentMatchers.any()))
                .thenReturn(dto);

        mockMvc.perform(put("/api/v1/offers/1").contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req))).andExpect(status().isOk())
                .andExpect(jsonPath("$.amount").value(600));
    }

    @Test
    void deleteOfferReturnsNoContent() throws Exception {
        mockMvc.perform(delete("/api/v1/offers/1")).andExpect(status().isNoContent());
    }

    @Test
    void findOffersByBrandIdReturnsOk() throws Exception {
        OfferDTO dto = new OfferDTO();
        dto.setId(1L);
        dto.setBrandId(1L);

        when(offerApplicationService.findOffersByBrandId(1L))
                .thenReturn(Collections.singletonList(dto));

        mockMvc.perform(get("/api/v1/offers/filter/brand/1")).andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1));
    }

    @Test
    void listOffersByBrandIdReturnsOk() throws Exception {
        OfferDTO dto = new OfferDTO();
        dto.setId(1L);
        dto.setBrandId(1L);

        Page<OfferDTO> page =
                new PageImpl<>(Collections.singletonList(dto), PageRequest.of(0, 10), 1);

        when(offerApplicationService.findOffersByBrandId(org.mockito.ArgumentMatchers.anyLong(),
                org.mockito.ArgumentMatchers.any())).thenReturn(page);

        mockMvc.perform(get("/api/v1/offers?brandId=1&page=0&size=10&sort=id,asc"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.content[0].id").value(1))
                .andExpect(jsonPath("$.totalElements").value(1));
    }
}
