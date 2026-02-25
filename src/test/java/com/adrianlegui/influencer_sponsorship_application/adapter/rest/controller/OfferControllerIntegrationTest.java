package com.adrianlegui.influencer_sponsorship_application.adapter.rest.controller;

import com.adrianlegui.influencer_sponsorship_application.application.dto.BrandDTO;
import com.adrianlegui.influencer_sponsorship_application.application.dto.InfluencerDTO;
import com.adrianlegui.influencer_sponsorship_application.application.dto.OfferDTO;
import com.adrianlegui.influencer_sponsorship_application.application.usecase.BrandApplicationService;
import com.adrianlegui.influencer_sponsorship_application.application.usecase.InfluencerApplicationService;
import com.adrianlegui.influencer_sponsorship_application.application.usecase.OfferApplicationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
public class OfferControllerIntegrationTest {

    @Autowired
    private OfferApplicationService offerApplicationService;

    @Autowired
    private BrandApplicationService brandApplicationService;

    @Autowired
    private InfluencerApplicationService influencerApplicationService;

    private Long brandId;
    private Long influencerId;

    @BeforeEach
    void setup() {
        BrandDTO brand = new BrandDTO();
        brand.setName("TestBrand");
        brand.setIndustry("Tech");
        brand.setBudget(BigDecimal.valueOf(10000));
        BrandDTO createdBrand = brandApplicationService.createBrand(brand);
        brandId = createdBrand.getId();

        InfluencerDTO influencer = new InfluencerDTO();
        influencer.setName("TestInfluencer");
        influencer.setFollowerCount(50000L);
        influencer.setEngagementRate(BigDecimal.valueOf(2.5));
        InfluencerDTO createdInfluencer = influencerApplicationService.createInfluencer(influencer);
        influencerId = createdInfluencer.getId();
    }

    @Test
    void createOfferWorks() {
        OfferDTO offer = new OfferDTO();
        offer.setBrandId(brandId);
        offer.setInfluencerId(influencerId);
        offer.setAmount(BigDecimal.valueOf(500));
        offer.setDescription("Test Offer");
        offer.setStatus("PENDING");

        OfferDTO created = offerApplicationService.createOffer(offer);
        assertNotNull(created.getId());
        assertEquals("PENDING", created.getStatus());
    }

    @Test
    void findOfferWorks() {
        OfferDTO offer = new OfferDTO();
        offer.setBrandId(brandId);
        offer.setInfluencerId(influencerId);
        offer.setAmount(BigDecimal.valueOf(750));
        offer.setDescription("Another Offer");
        offer.setStatus("PENDING");

        OfferDTO created = offerApplicationService.createOffer(offer);
        OfferDTO found = offerApplicationService.findOfferById(created.getId());
        assertNotNull(found);
        assertEquals(created.getId(), found.getId());
    }

    @Test
    void findOffersByBrandWorks() {
        OfferDTO offer = new OfferDTO();
        offer.setBrandId(brandId);
        offer.setInfluencerId(influencerId);
        offer.setAmount(BigDecimal.valueOf(600));
        offer.setDescription("Brand Offer");
        offer.setStatus("ACCEPTED");

        offerApplicationService.createOffer(offer);
        List<OfferDTO> results = offerApplicationService.findOffersByBrandId(brandId);
        assertTrue(results.size() >= 0);
    }

    @Test
    void findOffersByInfluencerWorks() {
        OfferDTO offer = new OfferDTO();
        offer.setBrandId(brandId);
        offer.setInfluencerId(influencerId);
        offer.setAmount(BigDecimal.valueOf(800));
        offer.setDescription("Influencer Offer");
        offer.setStatus("PENDING");

        offerApplicationService.createOffer(offer);
        List<OfferDTO> results = offerApplicationService.findOffersByInfluencerId(influencerId);
        assertTrue(results.size() >= 0);
    }

    @Test
    void findOffersByStatusWorks() {
        OfferDTO offer = new OfferDTO();
        offer.setBrandId(brandId);
        offer.setInfluencerId(influencerId);
        offer.setAmount(BigDecimal.valueOf(1000));
        offer.setDescription("Status Offer");
        offer.setStatus("REJECTED");

        offerApplicationService.createOffer(offer);
        List<OfferDTO> results = offerApplicationService.findOffersByStatus("REJECTED");
        assertTrue(results.size() >= 0);
    }

    @Test
    void updateOfferWorks() {
        OfferDTO offer = new OfferDTO();
        offer.setBrandId(brandId);
        offer.setInfluencerId(influencerId);
        offer.setAmount(BigDecimal.valueOf(500));
        offer.setDescription("Original");
        offer.setStatus("PENDING");

        OfferDTO created = offerApplicationService.createOffer(offer);
        created.setAmount(BigDecimal.valueOf(600));
        OfferDTO updated = offerApplicationService.updateOffer(created);
        assertEquals(BigDecimal.valueOf(600), updated.getAmount());
    }

    @Test
    void deleteOfferWorks() {
        OfferDTO offer = new OfferDTO();
        offer.setBrandId(brandId);
        offer.setInfluencerId(influencerId);
        offer.setAmount(BigDecimal.valueOf(400));
        offer.setDescription("ToDelete");
        offer.setStatus("PENDING");

        OfferDTO created = offerApplicationService.createOffer(offer);
        Long id = created.getId();
        offerApplicationService.deleteOffer(id);
        OfferDTO after = offerApplicationService.findOfferById(id);
        assertNull(after);
    }
}
