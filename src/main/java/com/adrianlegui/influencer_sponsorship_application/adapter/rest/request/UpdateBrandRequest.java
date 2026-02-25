package com.adrianlegui.influencer_sponsorship_application.adapter.rest.request;

import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class UpdateBrandRequest {

    private Long id;

    private String name;

    private String industry;

    private BigDecimal budget;
}
