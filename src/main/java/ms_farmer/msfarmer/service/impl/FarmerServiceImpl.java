package ms_farmer.msfarmer.service.impl;

import lombok.RequiredArgsConstructor;
import ms_farmer.msfarmer.dao.entity.Farmer;
import ms_farmer.msfarmer.dao.repository.FarmerRepository;
import ms_farmer.msfarmer.dto.request.CreateFarmerRequest;
import ms_farmer.msfarmer.dto.response.FarmerResponse;
import ms_farmer.msfarmer.exception.NotFoundException;
import ms_farmer.msfarmer.mapper.FarmerMapper;
import ms_farmer.msfarmer.service.FarmerService;
import org.springframework.stereotype.Service;


import java.util.List;


@Service
@RequiredArgsConstructor
public class FarmerServiceImpl implements FarmerService {
    private final FarmerRepository farmerRepository;
    private final FarmerMapper farmerMapper;

    @Override
    public FarmerResponse create(CreateFarmerRequest request) {
        Farmer farmer = farmerMapper.toEntity(request);
        farmerRepository.save(farmer);
        return farmerMapper.toResponse(farmer);
    }
    @Override
    public FarmerResponse getById(Long id) {
        return farmerRepository.findById(id)
                .map(farmerMapper::toResponse)
                .orElseThrow(() -> new NotFoundException("Farmer not found"));
    }

    @Override
    public List<FarmerResponse> getAll() {
        return farmerRepository.findAll().stream()
                .map(farmerMapper::toResponse)
                .toList();
    }

}
