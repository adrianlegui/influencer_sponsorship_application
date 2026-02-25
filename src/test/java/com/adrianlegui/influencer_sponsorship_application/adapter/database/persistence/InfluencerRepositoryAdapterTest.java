package com.adrianlegui.influencer_sponsorship_application.adapter.database.persistence;

import com.adrianlegui.influencer_sponsorship_application.domain.entity.Influencer;
import com.adrianlegui.influencer_sponsorship_application.infrastructure.database.persistence.InfluencerJpaRepository;
import com.adrianlegui.influencer_sponsorship_application.infrastructure.database.persistence.InfluencerRepositoryAdapter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

public class InfluencerRepositoryAdapterTest {

    @Mock
    private InfluencerJpaRepository delegate;

    private InfluencerRepositoryAdapter adapter;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        adapter = new InfluencerRepositoryAdapter(delegate);
    }

    @Test
    void saveDelegates() {
        Influencer inf = new Influencer();
        inf.setName("Maria");
        when(delegate.save(inf)).thenReturn(inf);
        Influencer res = adapter.save(inf);
        assertEquals(inf, res);
    }

    @Test
    void findAllPageDelegates() {
        Influencer inf = new Influencer();
        Page<Influencer> page = new PageImpl<>(Collections.singletonList(inf));
        when(delegate.findAll(PageRequest.of(0, 5))).thenReturn(page);
        Page<Influencer> res = adapter.findAll(PageRequest.of(0, 5));
        assertEquals(1, res.getTotalElements());
    }

    @Test
    void findByFollowerCountDelegates() {
        when(delegate.findByFollowerCountGreaterThan(100L)).thenReturn(Collections.emptyList());
        assertEquals(0, adapter.findByFollowerCountGreaterThan(100L).size());
    }
}
