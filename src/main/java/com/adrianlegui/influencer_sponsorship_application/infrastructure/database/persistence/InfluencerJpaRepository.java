package com.adrianlegui.influencer_sponsorship_application.infrastructure.database.persistence;

import com.adrianlegui.influencer_sponsorship_application.domain.entity.Influencer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InfluencerJpaRepository extends JpaRepository<Influencer, Long> {

    Influencer findByName(String name);

    java.util.List<Influencer> findByFollowerCountGreaterThan(Long followerCount);

    @Override
    Page<Influencer> findAll(Pageable pageable);
}
