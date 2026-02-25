package com.adrianlegui.influencer_sponsorship_application.application.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
public class InfluencerDTO {

    private Long id;

    private String name;

    private Long followerCount;

    private BigDecimal engagementRate;

    private List<OfferDTO> offers;
}
