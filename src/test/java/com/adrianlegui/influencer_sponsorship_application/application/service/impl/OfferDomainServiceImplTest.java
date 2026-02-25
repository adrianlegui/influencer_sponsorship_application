package com.adrianlegui.influencer_sponsorship_application.application.service.impl;

import com.adrianlegui.influencer_sponsorship_application.domain.entity.Offer;
import com.adrianlegui.influencer_sponsorship_application.domain.repository.OfferRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

public class OfferDomainServiceImplTest {

    @Mock
    private OfferRepository offerRepository;

    private OfferDomainServiceImpl service;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        service = new OfferDomainServiceImpl(offerRepository);
    }

    @Test
    void saveDelegatesToRepository() {
        Offer o = new Offer();
        o.setAmount(BigDecimal.valueOf(123));
        when(offerRepository.save(o)).thenReturn(o);
        Offer res = service.createOffer(o);
        assertEquals(o, res);
    }

    @Test
    void findByBrandIdPageDelegates() {
        Offer o = new Offer();
        Page<Offer> page = new PageImpl<>(Collections.singletonList(o));
        when(offerRepository.findByBrandId(1L, PageRequest.of(0, 10))).thenReturn(page);
        Page<Offer> res = service.findOffersByBrandId(1L, PageRequest.of(0, 10));
        assertEquals(1, res.getTotalElements());
    }

    @Test
    void findByIdDelegates() {
        Offer o = new Offer();
        when(offerRepository.findById(3L)).thenReturn(Optional.of(o));
        Offer res = service.findOfferById(3L);
        assertEquals(o, res);
    }
}
