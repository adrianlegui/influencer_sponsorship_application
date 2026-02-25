package com.adrianlegui.influencer_sponsorship_application.application.service.impl;

import com.adrianlegui.influencer_sponsorship_application.domain.entity.Brand;
import com.adrianlegui.influencer_sponsorship_application.domain.repository.BrandRepository;
import com.adrianlegui.influencer_sponsorship_application.domain.service.BrandDomainService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BrandDomainServiceImpl implements BrandDomainService {

    private final BrandRepository brandRepository;

    @Override
    public Brand createBrand(Brand brand) {
        return brandRepository.save(brand);
    }

    @Override
    public Brand findBrandById(Long id) {
        return brandRepository.findById(id).orElse(null);
    }

    @Override
    public Brand updateBrand(Brand brand) {
        return brandRepository.save(brand);
    }

    @Override
    public void deleteBrand(Long id) {
        brandRepository.deleteById(id);
    }

    @Override
    public org.springframework.data.domain.Page<Brand> findAll(
            org.springframework.data.domain.Pageable pageable) {
        return brandRepository.findAll(pageable);
    }
}
