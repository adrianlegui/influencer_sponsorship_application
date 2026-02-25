package com.adrianlegui.influencer_sponsorship_application.application.mapper;

import com.adrianlegui.influencer_sponsorship_application.application.dto.InfluencerDTO;
import com.adrianlegui.influencer_sponsorship_application.domain.entity.Influencer;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class InfluencerMapperTest {

    private final InfluencerMapper mapper = new InfluencerMapper();

    @Test
    void toDTOMapsFields() {
        Influencer i = new Influencer();
        i.setId(2L);
        i.setName("Alice");
        i.setFollowerCount(12345L);
        i.setEngagementRate(BigDecimal.valueOf(1.23));

        InfluencerDTO dto = mapper.toDTO(i);

        assertNotNull(dto);
        assertEquals(2L, dto.getId());
        assertEquals("Alice", dto.getName());
        assertEquals(12345L, dto.getFollowerCount());
        assertEquals(BigDecimal.valueOf(1.23), dto.getEngagementRate());
    }

    @Test
    void toEntityMapsFields() {
        InfluencerDTO dto = new InfluencerDTO();
        dto.setId(3L);
        dto.setName("Bob");
        dto.setFollowerCount(999L);
        dto.setEngagementRate(BigDecimal.valueOf(0.75));

        Influencer i = mapper.toEntity(dto);

        assertNotNull(i);
        assertEquals(3L, i.getId());
        assertEquals("Bob", i.getName());
        assertEquals(999L, i.getFollowerCount());
        assertEquals(BigDecimal.valueOf(0.75), i.getEngagementRate());
    }

    @Test
    void nullHandling() {
        assertNull(mapper.toDTO(null));
        assertNull(mapper.toEntity(null));
    }
}
