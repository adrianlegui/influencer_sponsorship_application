package com.adrianlegui.influencer_sponsorship_application.application.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
public class BrandDTO {

    private Long id;

    private String name;

    private String industry;

    private BigDecimal budget;

    private List<OfferDTO> offers;
}
