package com.adrianlegui.influencer_sponsorship_application.adapter.rest.controller;

import com.adrianlegui.influencer_sponsorship_application.adapter.rest.request.CreateInfluencerRequest;
import com.adrianlegui.influencer_sponsorship_application.adapter.rest.request.UpdateInfluencerRequest;
import com.adrianlegui.influencer_sponsorship_application.adapter.rest.response.InfluencerResponse;
import com.adrianlegui.influencer_sponsorship_application.application.dto.InfluencerDTO;
import com.adrianlegui.influencer_sponsorship_application.application.usecase.InfluencerApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/influencers")
@RequiredArgsConstructor
public class InfluencerController {

    private final InfluencerApplicationService influencerApplicationService;

    @PostMapping
    public ResponseEntity<InfluencerResponse> createInfluencer(
            @RequestBody CreateInfluencerRequest request) {
        InfluencerDTO influencerDTO = new InfluencerDTO();
        influencerDTO.setName(request.getName());
        influencerDTO.setFollowerCount(request.getFollowerCount());
        influencerDTO.setEngagementRate(request.getEngagementRate());

        InfluencerDTO createdInfluencer =
                influencerApplicationService.createInfluencer(influencerDTO);
        InfluencerResponse response = mapToResponse(createdInfluencer);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<InfluencerResponse> findInfluencerById(@PathVariable("id") Long id) {
        InfluencerDTO influencerDTO = influencerApplicationService.findInfluencerById(id);
        if (influencerDTO == null) {
            return ResponseEntity.notFound().build();
        }
        InfluencerResponse response = mapToResponse(influencerDTO);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<InfluencerResponse> updateInfluencer(@PathVariable("id") Long id,
            @RequestBody UpdateInfluencerRequest request) {
        InfluencerDTO influencerDTO = new InfluencerDTO();
        influencerDTO.setId(id);
        influencerDTO.setName(request.getName());
        influencerDTO.setFollowerCount(request.getFollowerCount());
        influencerDTO.setEngagementRate(request.getEngagementRate());

        InfluencerDTO updatedInfluencer =
                influencerApplicationService.updateInfluencer(influencerDTO);
        InfluencerResponse response = mapToResponse(updatedInfluencer);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInfluencer(@PathVariable("id") Long id) {
        influencerApplicationService.deleteInfluencer(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/filter/followers")
    public ResponseEntity<List<InfluencerResponse>> findInfluencersByFollowerCount(
            @RequestParam("minimumFollowers") Long minimumFollowers) {
        List<InfluencerDTO> influencers =
                influencerApplicationService.findInfluencersByFollowerCount(minimumFollowers);
        List<InfluencerResponse> responses =
                influencers.stream().map(this::mapToResponse).collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @GetMapping
    public ResponseEntity<com.adrianlegui.influencer_sponsorship_application.adapter.rest.response.PaginationResponse<InfluencerResponse>> listInfluencers(
            @RequestParam(defaultValue = "0", name = "page") int page,
            @RequestParam(defaultValue = "10", name = "size") int size,
            @RequestParam(defaultValue = "id,asc", name = "sort") String sort) {
        org.springframework.data.domain.Sort sortSpec;
        String[] parts = sort.split(",");
        String field = parts[0];
        String dir = parts.length > 1 ? parts[1] : "asc";
        sortSpec = "desc".equalsIgnoreCase(dir)
                ? org.springframework.data.domain.Sort.by(field).descending()
                : org.springframework.data.domain.Sort.by(field).ascending();

        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(page, size, sortSpec);
        org.springframework.data.domain.Page<com.adrianlegui.influencer_sponsorship_application.application.dto.InfluencerDTO> dtoPage =
                influencerApplicationService.findAllInfluencers(pageable);

        java.util.List<InfluencerResponse> responses =
                dtoPage.getContent().stream().map(this::mapToResponse).collect(Collectors.toList());
        com.adrianlegui.influencer_sponsorship_application.adapter.rest.response.PaginationResponse<InfluencerResponse> result =
                new com.adrianlegui.influencer_sponsorship_application.adapter.rest.response.PaginationResponse<>(
                        responses, dtoPage.getTotalElements(), dtoPage.getTotalPages(),
                        dtoPage.getNumber(), dtoPage.getSize());
        return ResponseEntity.ok(result);
    }

    private InfluencerResponse mapToResponse(InfluencerDTO dto) {
        InfluencerResponse response = new InfluencerResponse();
        response.setId(dto.getId());
        response.setName(dto.getName());
        response.setFollowerCount(dto.getFollowerCount());
        response.setEngagementRate(dto.getEngagementRate());
        return response;
    }
}
