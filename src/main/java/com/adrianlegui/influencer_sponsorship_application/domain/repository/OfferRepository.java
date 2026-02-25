package com.adrianlegui.influencer_sponsorship_application.domain.repository;

import com.adrianlegui.influencer_sponsorship_application.domain.entity.Offer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface OfferRepository {

    Offer save(Offer offer);

    Optional<Offer> findById(Long id);

    void deleteById(Long id);

    List<Offer> findByBrandId(Long brandId);

    List<Offer> findByInfluencerId(Long influencerId);

    List<Offer> findByStatus(String status);

    Page<Offer> findByBrandId(Long brandId, Pageable pageable);

    Page<Offer> findByInfluencerId(Long influencerId, Pageable pageable);

    Page<Offer> findByStatus(String status, Pageable pageable);
}
