package com.adrianlegui.influencer_sponsorship_application.application.service.impl;

import com.adrianlegui.influencer_sponsorship_application.domain.entity.Influencer;
import com.adrianlegui.influencer_sponsorship_application.domain.repository.InfluencerRepository;
import com.adrianlegui.influencer_sponsorship_application.domain.service.InfluencerDomainService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InfluencerDomainServiceImpl implements InfluencerDomainService {

    private final InfluencerRepository influencerRepository;

    @Override
    public Influencer createInfluencer(Influencer influencer) {
        return influencerRepository.save(influencer);
    }

    @Override
    public Influencer findInfluencerById(Long id) {
        return influencerRepository.findById(id).orElse(null);
    }

    @Override
    public Influencer updateInfluencer(Influencer influencer) {
        return influencerRepository.save(influencer);
    }

    @Override
    public void deleteInfluencer(Long id) {
        influencerRepository.deleteById(id);
    }

    @Override
    public List<Influencer> findInfluencersByFollowerCount(Long minimumFollowers) {
        return influencerRepository.findByFollowerCountGreaterThan(minimumFollowers);
    }

    @Override
    public org.springframework.data.domain.Page<Influencer> findAll(
            org.springframework.data.domain.Pageable pageable) {
        return influencerRepository.findAll(pageable);
    }
}
