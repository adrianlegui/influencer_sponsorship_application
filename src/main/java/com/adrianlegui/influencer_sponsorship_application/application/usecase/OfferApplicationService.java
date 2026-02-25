package com.adrianlegui.influencer_sponsorship_application.application.usecase;

import com.adrianlegui.influencer_sponsorship_application.application.dto.OfferDTO;
import com.adrianlegui.influencer_sponsorship_application.application.mapper.OfferMapper;
import com.adrianlegui.influencer_sponsorship_application.domain.entity.Brand;
import com.adrianlegui.influencer_sponsorship_application.domain.entity.Influencer;
import com.adrianlegui.influencer_sponsorship_application.domain.entity.Offer;
import com.adrianlegui.influencer_sponsorship_application.domain.service.BrandDomainService;
import com.adrianlegui.influencer_sponsorship_application.domain.service.InfluencerDomainService;
import com.adrianlegui.influencer_sponsorship_application.domain.service.OfferDomainService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
@RequiredArgsConstructor
public class OfferApplicationService {

    private final OfferDomainService offerDomainService;
    private final BrandDomainService brandDomainService;
    private final InfluencerDomainService influencerDomainService;
    private final OfferMapper offerMapper;

    public OfferDTO createOffer(OfferDTO offerDTO) {
        Brand brand = brandDomainService.findBrandById(offerDTO.getBrandId());
        Influencer influencer =
                influencerDomainService.findInfluencerById(offerDTO.getInfluencerId());

        Offer offer = new Offer();
        offer.setBrand(brand);
        offer.setInfluencer(influencer);
        offer.setAmount(offerDTO.getAmount());
        offer.setDescription(offerDTO.getDescription());
        offer.setStatus(offerDTO.getStatus());

        Offer createdOffer = offerDomainService.createOffer(offer);
        return offerMapper.toDTO(createdOffer);
    }

    public OfferDTO findOfferById(Long id) {
        Offer offer = offerDomainService.findOfferById(id);
        return offerMapper.toDTO(offer);
    }

    public OfferDTO updateOffer(OfferDTO offerDTO) {
        Offer existingOffer = offerDomainService.findOfferById(offerDTO.getId());
        Offer updatedOffer = offerMapper.toEntity(offerDTO, existingOffer);
        Offer result = offerDomainService.updateOffer(updatedOffer);
        return offerMapper.toDTO(result);
    }

    public void deleteOffer(Long id) {
        offerDomainService.deleteOffer(id);
    }

    public List<OfferDTO> findOffersByBrandId(Long brandId) {
        List<Offer> offers = offerDomainService.findOffersByBrandId(brandId);
        return offers.stream().map(offerMapper::toDTO).collect(Collectors.toList());
    }

    public Page<OfferDTO> findOffersByBrandId(Long brandId, Pageable pageable) {
        Page<Offer> page = offerDomainService.findOffersByBrandId(brandId, pageable);
        return page.map(offerMapper::toDTO);
    }

    public List<OfferDTO> findOffersByInfluencerId(Long influencerId) {
        List<Offer> offers = offerDomainService.findOffersByInfluencerId(influencerId);
        return offers.stream().map(offerMapper::toDTO).collect(Collectors.toList());
    }

    public Page<OfferDTO> findOffersByInfluencerId(Long influencerId, Pageable pageable) {
        Page<Offer> page = offerDomainService.findOffersByInfluencerId(influencerId, pageable);
        return page.map(offerMapper::toDTO);
    }

    public List<OfferDTO> findOffersByStatus(String status) {
        List<Offer> offers = offerDomainService.findOffersByStatus(status);
        return offers.stream().map(offerMapper::toDTO).collect(Collectors.toList());
    }

    public Page<OfferDTO> findOffersByStatus(String status, Pageable pageable) {
        Page<Offer> page = offerDomainService.findOffersByStatus(status, pageable);
        return page.map(offerMapper::toDTO);
    }
}
