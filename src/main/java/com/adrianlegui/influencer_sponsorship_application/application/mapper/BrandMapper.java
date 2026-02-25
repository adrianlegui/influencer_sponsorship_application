package com.adrianlegui.influencer_sponsorship_application.application.mapper;

import com.adrianlegui.influencer_sponsorship_application.application.dto.BrandDTO;
import com.adrianlegui.influencer_sponsorship_application.domain.entity.Brand;
import org.springframework.stereotype.Component;

@Component
public class BrandMapper {

    public BrandDTO toDTO(Brand brand) {
        if (brand == null) {
            return null;
        }

        BrandDTO dto = new BrandDTO();
        dto.setId(brand.getId());
        dto.setName(brand.getName());
        dto.setIndustry(brand.getIndustry());
        dto.setBudget(brand.getBudget());

        return dto;
    }

    public Brand toEntity(BrandDTO dto) {
        if (dto == null) {
            return null;
        }

        Brand brand = new Brand();
        brand.setId(dto.getId());
        brand.setName(dto.getName());
        brand.setIndustry(dto.getIndustry());
        brand.setBudget(dto.getBudget());

        return brand;
    }
}
