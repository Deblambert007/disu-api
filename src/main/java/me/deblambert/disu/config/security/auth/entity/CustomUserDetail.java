package me.deblambert.disu.config.security.auth.entity;

import me.deblambert.disu.features.user.domain.entities.UserEntity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.stream.Collectors;

public record CustomUserDetail(UserEntity user) implements UserDetails {

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return this.user().getRoles()
                .stream()
                .map(role -> new SimpleGrantedAuthority(role.getName()))
                .collect(Collectors.toSet());
    }

    @Override
    public String getPassword() {
        return user().getPassword();
    }

    @Override
    public String getUsername() {
        return user().getEmail();
    }

    @Override
    public boolean isEnabled() {
        return user().getIsVerified();
    }

}
