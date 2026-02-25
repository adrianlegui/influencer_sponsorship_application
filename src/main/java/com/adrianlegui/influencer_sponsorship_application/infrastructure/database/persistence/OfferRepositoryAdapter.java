package com.adrianlegui.influencer_sponsorship_application.infrastructure.database.persistence;

import com.adrianlegui.influencer_sponsorship_application.domain.entity.Offer;
import com.adrianlegui.influencer_sponsorship_application.domain.repository.OfferRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class OfferRepositoryAdapter implements OfferRepository {

    private final OfferJpaRepository delegate;

    @Override
    public Offer save(Offer offer) {
        return delegate.save(offer);
    }

    @Override
    public Optional<Offer> findById(Long id) {
        return delegate.findById(id);
    }

    @Override
    public void deleteById(Long id) {
        delegate.deleteById(id);
    }

    @Override
    public List<Offer> findByBrandId(Long brandId) {
        return delegate.findByBrandId(brandId);
    }

    @Override
    public List<Offer> findByInfluencerId(Long influencerId) {
        return delegate.findByInfluencerId(influencerId);
    }

    @Override
    public List<Offer> findByStatus(String status) {
        return delegate.findByStatus(status);
    }

    @Override
    public Page<Offer> findByBrandId(Long brandId, Pageable pageable) {
        return delegate.findByBrandId(brandId, pageable);
    }

    @Override
    public Page<Offer> findByInfluencerId(Long influencerId, Pageable pageable) {
        return delegate.findByInfluencerId(influencerId, pageable);
    }

    @Override
    public Page<Offer> findByStatus(String status, Pageable pageable) {
        return delegate.findByStatus(status, pageable);
    }
}
