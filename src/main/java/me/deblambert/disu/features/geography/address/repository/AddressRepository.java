package me.deblambert.disu.features.geography.address.repository;

import me.deblambert.disu.features.geography.address.domain.entities.AddressEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<AddressEntity, Long> {
}
