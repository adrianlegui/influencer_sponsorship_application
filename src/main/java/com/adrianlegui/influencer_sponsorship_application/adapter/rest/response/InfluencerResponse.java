package com.adrianlegui.influencer_sponsorship_application.adapter.rest.response;

import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class InfluencerResponse {

    private Long id;

    private String name;

    private Long followerCount;

    private BigDecimal engagementRate;
}
