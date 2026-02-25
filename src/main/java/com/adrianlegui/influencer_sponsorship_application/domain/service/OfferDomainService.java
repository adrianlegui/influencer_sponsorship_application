package com.adrianlegui.influencer_sponsorship_application.domain.service;

import com.adrianlegui.influencer_sponsorship_application.domain.entity.Offer;
import java.util.List;

public interface OfferDomainService {

    Offer createOffer(Offer offer);

    Offer findOfferById(Long id);

    Offer updateOffer(Offer offer);

    void deleteOffer(Long id);

    List<Offer> findOffersByBrandId(Long brandId);

    List<Offer> findOffersByInfluencerId(Long influencerId);

    List<Offer> findOffersByStatus(String status);

    org.springframework.data.domain.Page<Offer> findOffersByBrandId(Long brandId,
            org.springframework.data.domain.Pageable pageable);

    org.springframework.data.domain.Page<Offer> findOffersByInfluencerId(Long influencerId,
            org.springframework.data.domain.Pageable pageable);

    org.springframework.data.domain.Page<Offer> findOffersByStatus(String status,
            org.springframework.data.domain.Pageable pageable);
}
