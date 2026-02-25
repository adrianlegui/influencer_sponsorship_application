package com.adrianlegui.influencer_sponsorship_application.adapter.database.persistence;

import com.adrianlegui.influencer_sponsorship_application.domain.entity.Brand;
import com.adrianlegui.influencer_sponsorship_application.infrastructure.database.persistence.BrandJpaRepository;
import com.adrianlegui.influencer_sponsorship_application.infrastructure.database.persistence.BrandRepositoryAdapter;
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

public class BrandRepositoryAdapterTest {

    @Mock
    private BrandJpaRepository delegate;

    private BrandRepositoryAdapter adapter;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        adapter = new BrandRepositoryAdapter(delegate);
    }

    @Test
    void saveDelegatesToDelegate() {
        Brand brand = new Brand();
        brand.setName("Test");
        brand.setIndustry("Tech");
        brand.setBudget(BigDecimal.TEN);

        when(delegate.save(brand)).thenReturn(brand);

        Brand result = adapter.save(brand);
        assertEquals(brand, result);
    }

    @Test
    void findAllReturnsPageFromDelegate() {
        Brand brand = new Brand();
        Page<Brand> page = new PageImpl<>(Collections.singletonList(brand));
        when(delegate.findAll(PageRequest.of(0, 10))).thenReturn(page);

        Page<Brand> result = adapter.findAll(PageRequest.of(0, 10));
        assertEquals(1, result.getTotalElements());
    }

    @Test
    void findByIdDelegates() {
        Brand brand = new Brand();
        brand.setId(1L);
        when(delegate.findById(1L)).thenReturn(Optional.of(brand));

        Optional<Brand> res = adapter.findById(1L);
        assertEquals(true, res.isPresent());
        assertEquals(1L, res.get().getId());
    }
}
