package me.deblambert.disu.features.role.service;

import lombok.RequiredArgsConstructor;
import me.deblambert.disu.features.role.repository.RoleRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RoleService {

    private final RoleRepository roleRepository;

}
