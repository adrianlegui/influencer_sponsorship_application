package com.adrianlegui.influencer_sponsorship_application.domain.repository;

import com.adrianlegui.influencer_sponsorship_application.domain.entity.Brand;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface BrandRepository {

    Brand save(Brand brand);

    Optional<Brand> findById(Long id);

    void deleteById(Long id);

    Brand findByName(String name);

    Page<Brand> findAll(Pageable pageable);
}
