package com.adrianlegui.influencer_sponsorship_application.infrastructure.database.persistence;

import com.adrianlegui.influencer_sponsorship_application.domain.entity.Influencer;
import com.adrianlegui.influencer_sponsorship_application.domain.repository.InfluencerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class InfluencerRepositoryAdapter implements InfluencerRepository {

    private final InfluencerJpaRepository delegate;

    @Override
    public Influencer save(Influencer influencer) {
        return delegate.save(influencer);
    }

    @Override
    public Optional<Influencer> findById(Long id) {
        return delegate.findById(id);
    }

    @Override
    public void deleteById(Long id) {
        delegate.deleteById(id);
    }

    @Override
    public Influencer findByName(String name) {
        return delegate.findByName(name);
    }

    @Override
    public List<Influencer> findByFollowerCountGreaterThan(Long followerCount) {
        return delegate.findByFollowerCountGreaterThan(followerCount);
    }

    @Override
    public Page<Influencer> findAll(Pageable pageable) {
        return delegate.findAll(pageable);
    }
}
