package ms_farmer.msfarmer.mapper;


import ms_farmer.msfarmer.dao.entity.Farmer;
import ms_farmer.msfarmer.dto.request.CreateFarmerRequest;
import ms_farmer.msfarmer.dto.response.FarmerResponse;
import org.springframework.stereotype.Component;

@Component
public class FarmerMapper {

    public Farmer toEntity(CreateFarmerRequest request) {
        if (request == null) return null;
        return Farmer.builder()
                .name(request.getName())
                .region(request.getRegion())
                .build();
    }

    public FarmerResponse toResponse(Farmer farmer) {
        if (farmer == null) return null;
        return FarmerResponse.builder()
                .id(farmer.getId())
                .name(farmer.getName())
                .region(farmer.getRegion())
                .build();
    }
}
