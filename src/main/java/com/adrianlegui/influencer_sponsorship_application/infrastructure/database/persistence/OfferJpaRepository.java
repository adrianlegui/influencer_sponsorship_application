package com.adrianlegui.influencer_sponsorship_application.infrastructure.database.persistence;

import com.adrianlegui.influencer_sponsorship_application.domain.entity.Offer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OfferJpaRepository extends JpaRepository<Offer, Long> {

    java.util.List<Offer> findByBrandId(Long brandId);

    java.util.List<Offer> findByInfluencerId(Long influencerId);

    java.util.List<Offer> findByStatus(String status);

    Page<Offer> findByBrandId(Long brandId, Pageable pageable);

    Page<Offer> findByInfluencerId(Long influencerId, Pageable pageable);

    Page<Offer> findByStatus(String status, Pageable pageable);
}
