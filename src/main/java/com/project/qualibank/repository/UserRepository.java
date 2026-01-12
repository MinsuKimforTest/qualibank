package com.project.qualibank.repository;

import com.project.qualibank.domain.user.OAuth2Provider;
import com.project.qualibank.domain.user.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
	Optional<User> findByOauth2ProviderAndOauth2ProviderId(OAuth2Provider provider, String providerId);
	Optional<User> findByEmail(String email);
	boolean existsByEmail(String email);
}


