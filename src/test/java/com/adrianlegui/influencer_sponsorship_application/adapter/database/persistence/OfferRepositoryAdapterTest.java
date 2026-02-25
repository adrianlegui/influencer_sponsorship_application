package com.adrianlegui.influencer_sponsorship_application.adapter.database.persistence;

import com.adrianlegui.influencer_sponsorship_application.domain.entity.Offer;
import com.adrianlegui.influencer_sponsorship_application.infrastructure.database.persistence.OfferJpaRepository;
import com.adrianlegui.influencer_sponsorship_application.infrastructure.database.persistence.OfferRepositoryAdapter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.math.BigDecimal;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

public class OfferRepositoryAdapterTest {

    @Mock
    private OfferJpaRepository delegate;

    private OfferRepositoryAdapter adapter;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        adapter = new OfferRepositoryAdapter(delegate);
    }

    @Test
    void saveDelegates() {
        Offer o = new Offer();
        o.setAmount(BigDecimal.valueOf(100));
        when(delegate.save(o)).thenReturn(o);
        Offer res = adapter.save(o);
        assertEquals(o, res);
    }

    @Test
    void findByBrandIdPageDelegates() {
        Offer o = new Offer();
        Page<Offer> page = new PageImpl<>(Collections.singletonList(o));
        when(delegate.findByBrandId(1L, PageRequest.of(0, 10))).thenReturn(page);
        Page<Offer> res = adapter.findByBrandId(1L, PageRequest.of(0, 10));
        assertEquals(1, res.getTotalElements());
    }

    @Test
    void findByInfluencerDelegates() {
        when(delegate.findByInfluencerId(2L)).thenReturn(Collections.emptyList());
        assertEquals(0, adapter.findByInfluencerId(2L).size());
    }
}
