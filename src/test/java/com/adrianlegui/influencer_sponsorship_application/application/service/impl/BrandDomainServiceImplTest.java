package com.adrianlegui.influencer_sponsorship_application.application.service.impl;

import com.adrianlegui.influencer_sponsorship_application.domain.entity.Brand;
import com.adrianlegui.influencer_sponsorship_application.domain.repository.BrandRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

public class BrandDomainServiceImplTest {

    @Mock
    private BrandRepository brandRepository;

    private BrandDomainServiceImpl service;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        service = new BrandDomainServiceImpl(brandRepository);
    }

    @Test
    void saveDelegatesToRepository() {
        Brand b = new Brand();
        b.setName("TestCo");
        when(brandRepository.save(b)).thenReturn(b);
        Brand res = service.createBrand(b);
        assertEquals(b, res);
    }

    @Test
    void findAllReturnsPage() {
        Brand b = new Brand();
        Page<Brand> page = new PageImpl<>(Collections.singletonList(b));
        when(brandRepository.findAll(PageRequest.of(0, 10))).thenReturn(page);
        Page<Brand> res = service.findAll(PageRequest.of(0, 10));
        assertEquals(1, res.getTotalElements());
    }

    @Test
    void findByIdDelegates() {
        Brand b = new Brand();
        when(brandRepository.findById(1L)).thenReturn(Optional.of(b));
        Brand res = service.findBrandById(1L);
        assertEquals(b, res);
    }
}
