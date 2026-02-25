package com.adrianlegui.influencer_sponsorship_application.domain.service;

import com.adrianlegui.influencer_sponsorship_application.domain.entity.Brand;

public interface BrandDomainService {

    Brand createBrand(Brand brand);

    Brand findBrandById(Long id);

    Brand updateBrand(Brand brand);

    void deleteBrand(Long id);

    org.springframework.data.domain.Page<Brand> findAll(
            org.springframework.data.domain.Pageable pageable);
}
