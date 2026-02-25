package com.adrianlegui.influencer_sponsorship_application.domain.repository;

import com.adrianlegui.influencer_sponsorship_application.domain.entity.Influencer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface InfluencerRepository {

    Influencer save(Influencer influencer);

    Optional<Influencer> findById(Long id);

    void deleteById(Long id);

    Influencer findByName(String name);

    List<Influencer> findByFollowerCountGreaterThan(Long followerCount);

    Page<Influencer> findAll(Pageable pageable);
}
