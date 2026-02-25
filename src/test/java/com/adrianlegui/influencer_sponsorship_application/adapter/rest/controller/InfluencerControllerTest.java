package com.adrianlegui.influencer_sponsorship_application.adapter.rest.controller;

import com.adrianlegui.influencer_sponsorship_application.adapter.rest.request.CreateInfluencerRequest;
import com.adrianlegui.influencer_sponsorship_application.adapter.rest.request.UpdateInfluencerRequest;
import com.adrianlegui.influencer_sponsorship_application.application.dto.InfluencerDTO;
import com.adrianlegui.influencer_sponsorship_application.application.usecase.InfluencerApplicationService;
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

@WebMvcTest(InfluencerController.class)
public class InfluencerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private InfluencerApplicationService influencerApplicationService;

    @Test
    void createInfluencerReturnsCreated() throws Exception {
        CreateInfluencerRequest req = new CreateInfluencerRequest();
        req.setName("Alice");
        req.setFollowerCount(50000L);
        req.setEngagementRate(BigDecimal.valueOf(2.5));

        InfluencerDTO dto = new InfluencerDTO();
        dto.setId(1L);
        dto.setName("Alice");
        dto.setFollowerCount(50000L);
        dto.setEngagementRate(BigDecimal.valueOf(2.5));

        when(influencerApplicationService.createInfluencer(org.mockito.ArgumentMatchers.any()))
                .thenReturn(dto);

        mockMvc.perform(post("/api/v1/influencers").contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req))).andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1)).andExpect(jsonPath("$.name").value("Alice"));
    }

    @Test
    void findInfluencerByIdReturnsOk() throws Exception {
        InfluencerDTO dto = new InfluencerDTO();
        dto.setId(1L);
        dto.setName("Alice");

        when(influencerApplicationService.findInfluencerById(1L)).thenReturn(dto);

        mockMvc.perform(get("/api/v1/influencers/1")).andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1)).andExpect(jsonPath("$.name").value("Alice"));
    }

    @Test
    void findInfluencerByIdNotFoundReturnsNotFound() throws Exception {
        when(influencerApplicationService.findInfluencerById(999L)).thenReturn(null);

        mockMvc.perform(get("/api/v1/influencers/999")).andExpect(status().isNotFound());
    }

    @Test
    void updateInfluencerReturnsOk() throws Exception {
        UpdateInfluencerRequest req = new UpdateInfluencerRequest();
        req.setName("Alice Updated");
        req.setFollowerCount(60000L);
        req.setEngagementRate(BigDecimal.valueOf(3.0));

        InfluencerDTO dto = new InfluencerDTO();
        dto.setId(1L);
        dto.setName("Alice Updated");

        when(influencerApplicationService.updateInfluencer(org.mockito.ArgumentMatchers.any()))
                .thenReturn(dto);

        mockMvc.perform(put("/api/v1/influencers/1").contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req))).andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Alice Updated"));
    }

    @Test
    void deleteInfluencerReturnsNoContent() throws Exception {
        mockMvc.perform(delete("/api/v1/influencers/1")).andExpect(status().isNoContent());
    }

    @Test
    void findInfluencersByFollowerCountReturnsOk() throws Exception {
        InfluencerDTO dto = new InfluencerDTO();
        dto.setId(1L);
        dto.setName("Alice");
        dto.setFollowerCount(50000L);

        when(influencerApplicationService
                .findInfluencersByFollowerCount(org.mockito.ArgumentMatchers.anyLong()))
                        .thenReturn(Collections.singletonList(dto));

        mockMvc.perform(get("/api/v1/influencers/filter/followers?minimumFollowers=40000"))
                .andExpect(status().isOk()).andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].followerCount").value(50000));
    }

    @Test
    void listInfluencersReturnsOk() throws Exception {
        InfluencerDTO dto = new InfluencerDTO();
        dto.setId(1L);
        dto.setName("Alice");

        Page<InfluencerDTO> page =
                new PageImpl<>(Collections.singletonList(dto), PageRequest.of(0, 10), 1);

        when(influencerApplicationService.findAllInfluencers(org.mockito.ArgumentMatchers.any()))
                .thenReturn(page);

        mockMvc.perform(get("/api/v1/influencers?page=0&size=10&sort=id,asc"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.content[0].id").value(1))
                .andExpect(jsonPath("$.totalElements").value(1));
    }
}
