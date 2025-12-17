package ms_farmer.msfarmer.dao.repository;

import ms_farmer.msfarmer.dao.entity.Farmer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FarmerRepository extends JpaRepository<Farmer, Long> {
    boolean existsById(Long id);
}
