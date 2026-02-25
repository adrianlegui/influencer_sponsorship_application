package com.adrianlegui.influencer_sponsorship_application.infrastructure.database.persistence;

import com.adrianlegui.influencer_sponsorship_application.domain.entity.Brand;
import com.adrianlegui.influencer_sponsorship_application.domain.repository.BrandRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class BrandRepositoryAdapter implements BrandRepository {

    private final BrandJpaRepository delegate;

    @Override
    public Brand save(Brand brand) {
        return delegate.save(brand);
    }

    @Override
    public Optional<Brand> findById(Long id) {
        return delegate.findById(id);
    }

    @Override
    public void deleteById(Long id) {
        delegate.deleteById(id);
    }

    @Override
    public Brand findByName(String name) {
        return delegate.findByName(name);
    }

    @Override
    public Page<Brand> findAll(Pageable pageable) {
        return delegate.findAll(pageable);
    }
}
