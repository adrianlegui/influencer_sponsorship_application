package com.adrianlegui.influencer_sponsorship_application.application.service.impl;

import com.adrianlegui.influencer_sponsorship_application.domain.entity.Offer;
import com.adrianlegui.influencer_sponsorship_application.domain.repository.OfferRepository;
import com.adrianlegui.influencer_sponsorship_application.domain.service.OfferDomainService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OfferDomainServiceImpl implements OfferDomainService {

    private final OfferRepository offerRepository;

    @Override
    public Offer createOffer(Offer offer) {
        return offerRepository.save(offer);
    }

    @Override
    public Offer findOfferById(Long id) {
        return offerRepository.findById(id).orElse(null);
    }

    @Override
    public Offer updateOffer(Offer offer) {
        return offerRepository.save(offer);
    }

    @Override
    public void deleteOffer(Long id) {
        offerRepository.deleteById(id);
    }

    @Override
    public List<Offer> findOffersByBrandId(Long brandId) {
        return offerRepository.findByBrandId(brandId);
    }

    @Override
    public List<Offer> findOffersByInfluencerId(Long influencerId) {
        return offerRepository.findByInfluencerId(influencerId);
    }

    @Override
    public org.springframework.data.domain.Page<Offer> findOffersByBrandId(Long brandId,
            org.springframework.data.domain.Pageable pageable) {
        return offerRepository.findByBrandId(brandId, pageable);
    }

    @Override
    public List<Offer> findOffersByStatus(String status) {
        return offerRepository.findByStatus(status);
    }

    @Override
    public org.springframework.data.domain.Page<Offer> findOffersByInfluencerId(Long influencerId,
            org.springframework.data.domain.Pageable pageable) {
        return offerRepository.findByInfluencerId(influencerId, pageable);
    }

    @Override
    public org.springframework.data.domain.Page<Offer> findOffersByStatus(String status,
            org.springframework.data.domain.Pageable pageable) {
        return offerRepository.findByStatus(status, pageable);
    }
}
