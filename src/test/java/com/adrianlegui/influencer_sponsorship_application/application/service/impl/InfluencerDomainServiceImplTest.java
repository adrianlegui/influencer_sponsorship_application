package com.adrianlegui.influencer_sponsorship_application.application.service.impl;

import com.adrianlegui.influencer_sponsorship_application.domain.entity.Influencer;
import com.adrianlegui.influencer_sponsorship_application.domain.repository.InfluencerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

public class InfluencerDomainServiceImplTest {

    @Mock
    private InfluencerRepository influencerRepository;

    private InfluencerDomainServiceImpl service;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        service = new InfluencerDomainServiceImpl(influencerRepository);
    }

    @Test
    void saveDelegatesToRepository() {
        Influencer i = new Influencer();
        i.setName("Alice");
        when(influencerRepository.save(i)).thenReturn(i);
        Influencer res = service.createInfluencer(i);
        assertEquals(i, res);
    }

    @Test
    void findAllByFollowerCountDelegates() {
        Influencer i = new Influencer();
        when(influencerRepository.findByFollowerCountGreaterThan(1000L))
                .thenReturn(Collections.singletonList(i));
        java.util.List<Influencer> res = service.findInfluencersByFollowerCount(1000L);
        assertEquals(1, res.size());
    }

    @Test
    void findByIdDelegates() {
        Influencer i = new Influencer();
        when(influencerRepository.findById(2L)).thenReturn(Optional.of(i));
        Influencer res = service.findInfluencerById(2L);
        assertEquals(i, res);
    }
}
