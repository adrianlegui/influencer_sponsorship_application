package com.adrianlegui.influencer_sponsorship_application.application.mapper;

import com.adrianlegui.influencer_sponsorship_application.application.dto.OfferDTO;
import com.adrianlegui.influencer_sponsorship_application.domain.entity.Brand;
import com.adrianlegui.influencer_sponsorship_application.domain.entity.Influencer;
import com.adrianlegui.influencer_sponsorship_application.domain.entity.Offer;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class OfferMapperTest {

    private final OfferMapper mapper = new OfferMapper();

    @Test
    void toDTOMapsFields() {
        Brand b = new Brand();
        b.setId(11L);
        Influencer inf = new Influencer();
        inf.setId(22L);

        Offer o = new Offer();
        o.setId(99L);
        o.setBrand(b);
        o.setInfluencer(inf);
        o.setAmount(BigDecimal.valueOf(250));
        o.setDescription("Sponsorship");
        o.setStatus("PENDING");

        OfferDTO dto = mapper.toDTO(o);

        assertNotNull(dto);
        assertEquals(99L, dto.getId());
        assertEquals(11L, dto.getBrandId());
        assertEquals(22L, dto.getInfluencerId());
        assertEquals(BigDecimal.valueOf(250), dto.getAmount());
        assertEquals("Sponsorship", dto.getDescription());
        assertEquals("PENDING", dto.getStatus());
    }

    @Test
    void toEntityUpdatesOffer() {
        OfferDTO dto = new OfferDTO();
        dto.setAmount(BigDecimal.valueOf(400));
        dto.setDescription("Campaign");
        dto.setStatus("ACCEPTED");

        Offer existing = new Offer();
        existing.setAmount(BigDecimal.valueOf(100));
        existing.setDescription("Old");
        existing.setStatus("PENDING");

        Offer updated = mapper.toEntity(dto, existing);

        assertNotNull(updated);
        assertEquals(BigDecimal.valueOf(400), updated.getAmount());
        assertEquals("Campaign", updated.getDescription());
        assertEquals("ACCEPTED", updated.getStatus());
    }

    @Test
    void nullHandling() {
        assertNull(mapper.toDTO(null));
        assertNull(mapper.toEntity(null, new Offer()));
    }
}
