package me.deblambert.disu.features.geography.address.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import me.deblambert.disu.features.geography.address.domain.dto.request.UpdateAddressRequest;
import me.deblambert.disu.features.geography.address.domain.dto.response.AddressResponse;
import me.deblambert.disu.features.geography.address.domain.mapper.AddressMapper;
import me.deblambert.disu.features.geography.address.repository.AddressRepository;
import me.deblambert.disu.features.geography.city.repository.CityRepository;
import me.deblambert.disu.features.geography.country.repository.CountryRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AddressService {

    private final AddressRepository addressRepository;
    private  final AddressMapper addressMapper;

    public AddressResponse findById(Long id) {
        var address = addressRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Address not found"));

        return this.addressMapper.toDto(address);
    }

}
