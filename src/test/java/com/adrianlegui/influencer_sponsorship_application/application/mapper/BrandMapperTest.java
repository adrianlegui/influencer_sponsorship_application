package com.adrianlegui.influencer_sponsorship_application.application.mapper;

import com.adrianlegui.influencer_sponsorship_application.application.dto.BrandDTO;
import com.adrianlegui.influencer_sponsorship_application.domain.entity.Brand;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class BrandMapperTest {

    private final BrandMapper mapper = new BrandMapper();

    @Test
    void toDTOMapsFields() {
        Brand b = new Brand();
        b.setId(10L);
        b.setName("Acme");
        b.setIndustry("Retail");
        b.setBudget(BigDecimal.valueOf(1000));

        BrandDTO dto = mapper.toDTO(b);

        assertNotNull(dto);
        assertEquals(10L, dto.getId());
        assertEquals("Acme", dto.getName());
        assertEquals("Retail", dto.getIndustry());
        assertEquals(BigDecimal.valueOf(1000), dto.getBudget());
    }

    @Test
    void toEntityMapsFields() {
        BrandDTO dto = new BrandDTO();
        dto.setId(5L);
        dto.setName("Beta");
        dto.setIndustry("Tech");
        dto.setBudget(BigDecimal.valueOf(5000));

        Brand b = mapper.toEntity(dto);

        assertNotNull(b);
        assertEquals(5L, b.getId());
        assertEquals("Beta", b.getName());
        assertEquals("Tech", b.getIndustry());
        assertEquals(BigDecimal.valueOf(5000), b.getBudget());
    }

    @Test
    void nullHandling() {
        assertNull(mapper.toDTO(null));
        assertNull(mapper.toEntity(null));
    }
}
