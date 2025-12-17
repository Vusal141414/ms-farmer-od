package ms_farmer.msfarmer.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import ms_farmer.msfarmer.dao.entity.Farmer;
import ms_farmer.msfarmer.dto.request.CreateFarmerRequest;
import ms_farmer.msfarmer.dto.response.FarmerResponse;
import ms_farmer.msfarmer.service.FarmerService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static lombok.AccessLevel.PRIVATE;
import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequestMapping("/farmers")
@RequiredArgsConstructor
@Validated
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class FarmerController {
    FarmerService farmerService;
    @PostMapping("/create")
    @ResponseStatus(CREATED)
    public ResponseEntity<FarmerResponse> create(@Valid @RequestBody CreateFarmerRequest request) {
        return ResponseEntity.ok(farmerService.create(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<FarmerResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(farmerService.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<FarmerResponse>> getAll() {
        return ResponseEntity.ok(farmerService.getAll());
    }
}
