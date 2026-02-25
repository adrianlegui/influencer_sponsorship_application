package com.adrianlegui.influencer_sponsorship_application.application.mapper;

import com.adrianlegui.influencer_sponsorship_application.application.dto.OfferDTO;
import com.adrianlegui.influencer_sponsorship_application.domain.entity.Offer;
import org.springframework.stereotype.Component;

@Component
public class OfferMapper {

    public OfferDTO toDTO(Offer offer) {
        if (offer == null) {
            return null;
        }

        OfferDTO dto = new OfferDTO();
        dto.setId(offer.getId());
        dto.setBrandId(offer.getBrand().getId());
        dto.setInfluencerId(offer.getInfluencer().getId());
        dto.setAmount(offer.getAmount());
        dto.setDescription(offer.getDescription());
        dto.setStatus(offer.getStatus());

        return dto;
    }

    public Offer toEntity(OfferDTO dto, Offer offer) {
        if (dto == null) {
            return null;
        }

        offer.setAmount(dto.getAmount());
        offer.setDescription(dto.getDescription());
        offer.setStatus(dto.getStatus());

        return offer;
    }
}
