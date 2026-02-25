package com.adrianlegui.influencer_sponsorship_application.application.usecase;

import com.adrianlegui.influencer_sponsorship_application.application.dto.BrandDTO;
import com.adrianlegui.influencer_sponsorship_application.application.mapper.BrandMapper;
import com.adrianlegui.influencer_sponsorship_application.domain.entity.Brand;
import com.adrianlegui.influencer_sponsorship_application.domain.service.BrandDomainService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
@RequiredArgsConstructor
public class BrandApplicationService {

    private final BrandDomainService brandDomainService;
    private final BrandMapper brandMapper;

    public BrandDTO createBrand(BrandDTO brandDTO) {
        Brand brand = brandMapper.toEntity(brandDTO);
        Brand createdBrand = brandDomainService.createBrand(brand);
        return brandMapper.toDTO(createdBrand);
    }

    public BrandDTO findBrandById(Long id) {
        Brand brand = brandDomainService.findBrandById(id);
        return brandMapper.toDTO(brand);
    }

    public BrandDTO updateBrand(BrandDTO brandDTO) {
        Brand brand = brandMapper.toEntity(brandDTO);
        Brand updatedBrand = brandDomainService.updateBrand(brand);
        return brandMapper.toDTO(updatedBrand);
    }

    public void deleteBrand(Long id) {
        brandDomainService.deleteBrand(id);
    }

    public Page<BrandDTO> findBrands(Pageable pageable) {
        Page<Brand> page = brandDomainService.findAll(pageable);
        return page.map(brandMapper::toDTO);
    }
}
