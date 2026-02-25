package com.adrianlegui.influencer_sponsorship_application.application.mapper;

import com.adrianlegui.influencer_sponsorship_application.application.dto.InfluencerDTO;
import com.adrianlegui.influencer_sponsorship_application.domain.entity.Influencer;
import org.springframework.stereotype.Component;

@Component
public class InfluencerMapper {

    public InfluencerDTO toDTO(Influencer influencer) {
        if (influencer == null) {
            return null;
        }

        InfluencerDTO dto = new InfluencerDTO();
        dto.setId(influencer.getId());
        dto.setName(influencer.getName());
        dto.setFollowerCount(influencer.getFollowerCount());
        dto.setEngagementRate(influencer.getEngagementRate());

        return dto;
    }

    public Influencer toEntity(InfluencerDTO dto) {
        if (dto == null) {
            return null;
        }

        Influencer influencer = new Influencer();
        influencer.setId(dto.getId());
        influencer.setName(dto.getName());
        influencer.setFollowerCount(dto.getFollowerCount());
        influencer.setEngagementRate(dto.getEngagementRate());

        return influencer;
    }
}
