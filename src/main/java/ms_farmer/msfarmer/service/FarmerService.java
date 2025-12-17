package ms_farmer.msfarmer.service;

import ms_farmer.msfarmer.dto.request.CreateFarmerRequest;
import ms_farmer.msfarmer.dto.response.FarmerResponse;

import java.util.List;

public interface FarmerService {
    FarmerResponse create(CreateFarmerRequest request);
    FarmerResponse getById(Long id);
    List<FarmerResponse> getAll();
}
