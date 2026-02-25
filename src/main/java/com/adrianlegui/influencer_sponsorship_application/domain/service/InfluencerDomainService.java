package com.adrianlegui.influencer_sponsorship_application.domain.service;

import com.adrianlegui.influencer_sponsorship_application.domain.entity.Influencer;
import java.util.List;

public interface InfluencerDomainService {

    Influencer createInfluencer(Influencer influencer);

    Influencer findInfluencerById(Long id);

    Influencer updateInfluencer(Influencer influencer);

    void deleteInfluencer(Long id);

    List<Influencer> findInfluencersByFollowerCount(Long minimumFollowers);

    org.springframework.data.domain.Page<Influencer> findAll(
            org.springframework.data.domain.Pageable pageable);
}
