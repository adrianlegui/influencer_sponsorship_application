package com.adrianlegui.influencer_sponsorship_application.adapter.rest.controller;

import com.adrianlegui.influencer_sponsorship_application.adapter.rest.request.CreateOfferRequest;
import com.adrianlegui.influencer_sponsorship_application.adapter.rest.request.UpdateOfferRequest;
import com.adrianlegui.influencer_sponsorship_application.adapter.rest.response.OfferResponse;
import com.adrianlegui.influencer_sponsorship_application.application.dto.OfferDTO;
import com.adrianlegui.influencer_sponsorship_application.application.usecase.OfferApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/offers")
@RequiredArgsConstructor
public class OfferController {

    private final OfferApplicationService offerApplicationService;

    @PostMapping
    public ResponseEntity<OfferResponse> createOffer(@RequestBody CreateOfferRequest request) {
        OfferDTO offerDTO = new OfferDTO();
        offerDTO.setBrandId(request.getBrandId());
        offerDTO.setInfluencerId(request.getInfluencerId());
        offerDTO.setAmount(request.getAmount());
        offerDTO.setDescription(request.getDescription());
        offerDTO.setStatus(request.getStatus());

        OfferDTO createdOffer = offerApplicationService.createOffer(offerDTO);
        OfferResponse response = mapToResponse(createdOffer);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OfferResponse> findOfferById(@PathVariable("id") Long id) {
        OfferDTO offerDTO = offerApplicationService.findOfferById(id);
        if (offerDTO == null) {
            return ResponseEntity.notFound().build();
        }
        OfferResponse response = mapToResponse(offerDTO);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<OfferResponse> updateOffer(@PathVariable("id") Long id,
            @RequestBody UpdateOfferRequest request) {
        OfferDTO offerDTO = new OfferDTO();
        offerDTO.setId(id);
        offerDTO.setBrandId(request.getBrandId());
        offerDTO.setInfluencerId(request.getInfluencerId());
        offerDTO.setAmount(request.getAmount());
        offerDTO.setDescription(request.getDescription());
        offerDTO.setStatus(request.getStatus());

        OfferDTO updatedOffer = offerApplicationService.updateOffer(offerDTO);
        OfferResponse response = mapToResponse(updatedOffer);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOffer(@PathVariable("id") Long id) {
        offerApplicationService.deleteOffer(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/filter/brand/{brandId}")
    public ResponseEntity<List<OfferResponse>> findOffersByBrandId(
            @PathVariable("brandId") Long brandId) {
        List<OfferDTO> offers = offerApplicationService.findOffersByBrandId(brandId);
        List<OfferResponse> responses =
                offers.stream().map(this::mapToResponse).collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/filter/influencer/{influencerId}")
    public ResponseEntity<List<OfferResponse>> findOffersByInfluencerId(
            @PathVariable("influencerId") Long influencerId) {
        List<OfferDTO> offers = offerApplicationService.findOffersByInfluencerId(influencerId);
        List<OfferResponse> responses =
                offers.stream().map(this::mapToResponse).collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/filter/status/{status}")
    public ResponseEntity<List<OfferResponse>> findOffersByStatus(
            @PathVariable("status") String status) {
        List<OfferDTO> offers = offerApplicationService.findOffersByStatus(status);
        List<OfferResponse> responses =
                offers.stream().map(this::mapToResponse).collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @GetMapping
    public ResponseEntity<com.adrianlegui.influencer_sponsorship_application.adapter.rest.response.PaginationResponse<OfferResponse>> findOffers(
            @RequestParam(required = false, name = "influencerId") Long influencerId,
            @RequestParam(required = false, name = "brandId") Long brandId,
            @RequestParam(defaultValue = "0", name = "page") int page,
            @RequestParam(defaultValue = "10", name = "size") int size,
            @RequestParam(defaultValue = "id,asc", name = "sort") String sort) {
        String[] parts = sort.split(",");
        String field = parts[0];
        String dir = parts.length > 1 ? parts[1] : "asc";
        org.springframework.data.domain.Sort sortSpec = "desc".equalsIgnoreCase(dir)
                ? org.springframework.data.domain.Sort.by(field).descending()
                : org.springframework.data.domain.Sort.by(field).ascending();
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(page, size, sortSpec);

        if (influencerId != null) {
            org.springframework.data.domain.Page<OfferDTO> dtoPage =
                    offerApplicationService.findOffersByInfluencerId(influencerId, pageable);
            java.util.List<OfferResponse> responses = dtoPage.getContent().stream()
                    .map(this::mapToResponse).collect(Collectors.toList());
            com.adrianlegui.influencer_sponsorship_application.adapter.rest.response.PaginationResponse<OfferResponse> result =
                    new com.adrianlegui.influencer_sponsorship_application.adapter.rest.response.PaginationResponse<>(
                            responses, dtoPage.getTotalElements(), dtoPage.getTotalPages(),
                            dtoPage.getNumber(), dtoPage.getSize());
            return ResponseEntity.ok(result);
        }
        if (brandId != null) {
            org.springframework.data.domain.Page<OfferDTO> dtoPage =
                    offerApplicationService.findOffersByBrandId(brandId, pageable);
            java.util.List<OfferResponse> responses = dtoPage.getContent().stream()
                    .map(this::mapToResponse).collect(Collectors.toList());
            com.adrianlegui.influencer_sponsorship_application.adapter.rest.response.PaginationResponse<OfferResponse> result =
                    new com.adrianlegui.influencer_sponsorship_application.adapter.rest.response.PaginationResponse<>(
                            responses, dtoPage.getTotalElements(), dtoPage.getTotalPages(),
                            dtoPage.getNumber(), dtoPage.getSize());
            return ResponseEntity.ok(result);
        }
        return ResponseEntity.badRequest().build();
    }

    private OfferResponse mapToResponse(OfferDTO dto) {
        OfferResponse response = new OfferResponse();
        response.setId(dto.getId());
        response.setBrandId(dto.getBrandId());
        response.setInfluencerId(dto.getInfluencerId());
        response.setAmount(dto.getAmount());
        response.setDescription(dto.getDescription());
        response.setStatus(dto.getStatus());
        return response;
    }
}
