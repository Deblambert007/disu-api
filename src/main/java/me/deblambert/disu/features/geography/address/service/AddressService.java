package me.deblambert.disu.features.geography.address.service;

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
    private final CountryRepository countryRepository;
    private final CityRepository cityRepository;

    public AddressResponse findById(Long id) {
        var address = addressRepository.findById(id).orElse(null);
        assert address != null;
        return this.addressMapper.toDto(address);
    }

//    public AddressResponse update(Long countryId, Long cityId, UpdateAddressRequest request) {
//        UserEntity user = authUtils.getCurrentUser();
//        AddressEntity address = user.getProfile().getAddress();
//
//        if (request.street() != null) {
//            address.setStreet(request.street());
//        }
//
//        if (request.postalCode() != null) {
//            address.setPostalCode(request.postalCode());
//        }
//
//        if (countryId != null) {
//            CountryEntity country = countryRepository.findById(countryId)
//                    .orElseThrow(() -> new EntityNotFoundException("Country not found with id: " + countryId));
//            address.setCountry(country);
//        }
//
//        if (cityId != null) {
//            CityEntity city = cityRepository.findById(cityId)
//                    .orElseThrow(() -> new EntityNotFoundException("City not found with id: " + cityId));
//            address.setCity(city);
//        }
//
//        addressRepository.save(address);
//        return addressMapper.toDto(address);
//    }


}
