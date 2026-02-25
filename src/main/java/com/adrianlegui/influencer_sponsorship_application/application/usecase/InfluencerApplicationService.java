package com.adrianlegui.influencer_sponsorship_application.application.usecase;

import com.adrianlegui.influencer_sponsorship_application.application.dto.InfluencerDTO;
import com.adrianlegui.influencer_sponsorship_application.application.mapper.InfluencerMapper;
import com.adrianlegui.influencer_sponsorship_application.domain.entity.Influencer;
import com.adrianlegui.influencer_sponsorship_application.domain.service.InfluencerDomainService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
@RequiredArgsConstructor
public class InfluencerApplicationService {

    private final InfluencerDomainService influencerDomainService;
    private final InfluencerMapper influencerMapper;

    public InfluencerDTO createInfluencer(InfluencerDTO influencerDTO) {
        Influencer influencer = influencerMapper.toEntity(influencerDTO);
        Influencer createdInfluencer = influencerDomainService.createInfluencer(influencer);
        return influencerMapper.toDTO(createdInfluencer);
    }

    public InfluencerDTO findInfluencerById(Long id) {
        Influencer influencer = influencerDomainService.findInfluencerById(id);
        return influencerMapper.toDTO(influencer);
    }

    public InfluencerDTO updateInfluencer(InfluencerDTO influencerDTO) {
        Influencer influencer = influencerMapper.toEntity(influencerDTO);
        Influencer updatedInfluencer = influencerDomainService.updateInfluencer(influencer);
        return influencerMapper.toDTO(updatedInfluencer);
    }

    public void deleteInfluencer(Long id) {
        influencerDomainService.deleteInfluencer(id);
    }

    public List<InfluencerDTO> findInfluencersByFollowerCount(Long minimumFollowers) {
        List<Influencer> influencers =
                influencerDomainService.findInfluencersByFollowerCount(minimumFollowers);
        return influencers.stream().map(influencerMapper::toDTO).collect(Collectors.toList());
    }

    public Page<InfluencerDTO> findAllInfluencers(Pageable pageable) {
        Page<Influencer> page = influencerDomainService.findAll(pageable);
        return page.map(influencerMapper::toDTO);
    }
}
