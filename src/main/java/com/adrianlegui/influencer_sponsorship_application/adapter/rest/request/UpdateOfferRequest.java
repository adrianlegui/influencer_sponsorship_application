package com.adrianlegui.influencer_sponsorship_application.adapter.rest.request;

import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class UpdateOfferRequest {

    private Long id;

    private Long brandId;

    private Long influencerId;

    private BigDecimal amount;

    private String description;

    private String status;
}
