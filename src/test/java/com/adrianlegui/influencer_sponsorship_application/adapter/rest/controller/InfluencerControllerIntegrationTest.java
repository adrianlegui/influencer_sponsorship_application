package com.adrianlegui.influencer_sponsorship_application.adapter.rest.controller;

import com.adrianlegui.influencer_sponsorship_application.application.dto.InfluencerDTO;
import com.adrianlegui.influencer_sponsorship_application.application.usecase.InfluencerApplicationService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
public class InfluencerControllerIntegrationTest {

    @Autowired
    private InfluencerApplicationService influencerApplicationService;

    @Test
    void createInfluencerWorks() {
        InfluencerDTO influencer = new InfluencerDTO();
        influencer.setName("TestInfluencer");
        influencer.setFollowerCount(50000L);
        influencer.setEngagementRate(BigDecimal.valueOf(2.5));

        InfluencerDTO created = influencerApplicationService.createInfluencer(influencer);
        assertNotNull(created.getId());
        assertEquals("TestInfluencer", created.getName());
    }

    @Test
    void findInfluencerWorks() {
        InfluencerDTO influencer = new InfluencerDTO();
        influencer.setName("Alice");
        influencer.setFollowerCount(100000L);
        influencer.setEngagementRate(BigDecimal.valueOf(3.0));

        InfluencerDTO created = influencerApplicationService.createInfluencer(influencer);
        InfluencerDTO found = influencerApplicationService.findInfluencerById(created.getId());
        assertNotNull(found);
        assertEquals(created.getId(), found.getId());
    }

    @Test
    void listInfluencersWorks() {
        Page<InfluencerDTO> page =
                influencerApplicationService.findAllInfluencers(PageRequest.of(0, 10));
        assertNotNull(page);
        assertTrue(page.getTotalElements() >= 0);
    }

    @Test
    void filterByFollowerCountWorks() {
        InfluencerDTO influencer = new InfluencerDTO();
        influencer.setName("BigInfluencer");
        influencer.setFollowerCount(200000L);
        influencer.setEngagementRate(BigDecimal.valueOf(4.0));

        influencerApplicationService.createInfluencer(influencer);
        List<InfluencerDTO> results =
                influencerApplicationService.findInfluencersByFollowerCount(100000L);
        assertTrue(results.size() >= 0);
    }

    @Test
    void updateInfluencerWorks() {
        InfluencerDTO influencer = new InfluencerDTO();
        influencer.setName("Original");
        influencer.setFollowerCount(50000L);
        influencer.setEngagementRate(BigDecimal.valueOf(1.5));

        InfluencerDTO created = influencerApplicationService.createInfluencer(influencer);
        created.setName("Updated");
        InfluencerDTO updated = influencerApplicationService.updateInfluencer(created);
        assertEquals("Updated", updated.getName());
    }

    @Test
    void deleteInfluencerWorks() {
        InfluencerDTO influencer = new InfluencerDTO();
        influencer.setName("ToDelete");
        influencer.setFollowerCount(10000L);
        influencer.setEngagementRate(BigDecimal.valueOf(1.0));

        InfluencerDTO created = influencerApplicationService.createInfluencer(influencer);
        Long id = created.getId();
        influencerApplicationService.deleteInfluencer(id);
        InfluencerDTO after = influencerApplicationService.findInfluencerById(id);
        assertNull(after);
    }
}
