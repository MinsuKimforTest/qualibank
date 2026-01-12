package com.project.qualibank.security;

import com.project.qualibank.domain.user.OAuth2Provider;
import com.project.qualibank.domain.user.User;
import com.project.qualibank.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class CustomOAuth2UserService extends DefaultOAuth2UserService {

	private final UserRepository userRepository;

	@Override
	@Transactional
	public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
		OAuth2User oAuth2User = super.loadUser(userRequest);
		
		String registrationId = userRequest.getClientRegistration().getRegistrationId();
		OAuth2Provider provider = OAuth2Provider.valueOf(registrationId.toUpperCase());
		
		OAuth2UserInfo oAuth2UserInfo = OAuth2UserInfoFactory.getOAuth2UserInfo(provider, oAuth2User.getAttributes());
		
		User user = saveOrUpdate(oAuth2UserInfo, provider);
		
		return new DefaultOAuth2User(
			Collections.singleton(new SimpleGrantedAuthority(user.getRole().getKey())),
			oAuth2User.getAttributes(),
			oAuth2UserInfo.getNameAttributeKey()
		);
	}

	private User saveOrUpdate(OAuth2UserInfo oAuth2UserInfo, OAuth2Provider provider) {
		return userRepository
			.findByOauth2ProviderAndOauth2ProviderId(provider, oAuth2UserInfo.getProviderId())
			.map(user -> {
				user.updateProfile(oAuth2UserInfo.getName(), oAuth2UserInfo.getProfileImageUrl());
				return userRepository.save(user);
			})
			.orElseGet(() -> {
				User newUser = User.builder()
					.oauth2Provider(provider)
					.oauth2ProviderId(oAuth2UserInfo.getProviderId())
					.email(oAuth2UserInfo.getEmail())
					.name(oAuth2UserInfo.getName())
					.profileImageUrl(oAuth2UserInfo.getProfileImageUrl())
					.build();
				return userRepository.save(newUser);
			});
	}
}


