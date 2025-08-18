package me.deblambert.disu.features.permission.service;

import lombok.RequiredArgsConstructor;
import me.deblambert.disu.features.permission.repository.PermissionRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PermissionService {

    private final PermissionRepository permissionRepository;

}
