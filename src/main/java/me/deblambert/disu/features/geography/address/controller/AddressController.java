package me.deblambert.disu.features.geography.address.controller;

import lombok.RequiredArgsConstructor;
import me.deblambert.disu.features.geography.address.domain.dto.request.UpdateAddressRequest;
import me.deblambert.disu.features.geography.address.domain.dto.response.AddressResponse;
import me.deblambert.disu.features.geography.address.service.AddressService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.Arguments;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class AddressController {

    private final AddressService addressService;

    @QueryMapping
    public AddressResponse getAddressById(@Argument Long id) {
        return this.addressService.findById(id);
    }

//    @MutationMapping
//    public AddressResponse updateAddress(@Argument Long countryId, @Argument Long cityId, @Argument String street, @Arguments UpdateAddressRequest request) {
//        return this.addressService.update(countryId, cityId, request);
//    }

}
