package com.adrianlegui.influencer_sponsorship_application.adapter.rest.controller;

import com.adrianlegui.influencer_sponsorship_application.adapter.rest.request.CreateBrandRequest;
import com.adrianlegui.influencer_sponsorship_application.adapter.rest.request.UpdateBrandRequest;
import com.adrianlegui.influencer_sponsorship_application.adapter.rest.response.BrandResponse;
import com.adrianlegui.influencer_sponsorship_application.application.dto.BrandDTO;
import com.adrianlegui.influencer_sponsorship_application.application.usecase.BrandApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/brands")
@RequiredArgsConstructor
public class BrandController {

    private final BrandApplicationService brandApplicationService;

    @PostMapping
    public ResponseEntity<BrandResponse> createBrand(@RequestBody CreateBrandRequest request) {
        BrandDTO brandDTO = new BrandDTO();
        brandDTO.setName(request.getName());
        brandDTO.setIndustry(request.getIndustry());
        brandDTO.setBudget(request.getBudget());

        BrandDTO createdBrand = brandApplicationService.createBrand(brandDTO);
        BrandResponse response = mapToResponse(createdBrand);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BrandResponse> findBrandById(@PathVariable("id") Long id) {
        BrandDTO brandDTO = brandApplicationService.findBrandById(id);
        if (brandDTO == null) {
            return ResponseEntity.notFound().build();
        }
        BrandResponse response = mapToResponse(brandDTO);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BrandResponse> updateBrand(@PathVariable("id") Long id,
            @RequestBody UpdateBrandRequest request) {
        BrandDTO brandDTO = new BrandDTO();
        brandDTO.setId(id);
        brandDTO.setName(request.getName());
        brandDTO.setIndustry(request.getIndustry());
        brandDTO.setBudget(request.getBudget());

        BrandDTO updatedBrand = brandApplicationService.updateBrand(brandDTO);
        BrandResponse response = mapToResponse(updatedBrand);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBrand(@PathVariable("id") Long id) {
        brandApplicationService.deleteBrand(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<com.adrianlegui.influencer_sponsorship_application.adapter.rest.response.PaginationResponse<BrandResponse>> listBrands(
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

        org.springframework.data.domain.Page<com.adrianlegui.influencer_sponsorship_application.application.dto.BrandDTO> dtoPage =
                brandApplicationService.findBrands(pageable);
        java.util.List<BrandResponse> responses =
                dtoPage.getContent().stream().map(this::mapToResponse).collect(Collectors.toList());
        com.adrianlegui.influencer_sponsorship_application.adapter.rest.response.PaginationResponse<BrandResponse> result =
                new com.adrianlegui.influencer_sponsorship_application.adapter.rest.response.PaginationResponse<>(
                        responses, dtoPage.getTotalElements(), dtoPage.getTotalPages(),
                        dtoPage.getNumber(), dtoPage.getSize());
        return ResponseEntity.ok(result);
    }

    private BrandResponse mapToResponse(BrandDTO dto) {
        BrandResponse response = new BrandResponse();
        response.setId(dto.getId());
        response.setName(dto.getName());
        response.setIndustry(dto.getIndustry());
        response.setBudget(dto.getBudget());
        return response;
    }
}
