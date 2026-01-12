package com.project.qualibank.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.project.qualibank.domain.user.User;
import com.project.qualibank.repository.UserRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;
import org.springframework.web.util.UriComponentsBuilder;

import java.io.IOException;
import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class OAuth2SuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

	private final UserRepository userRepository;
	private final ObjectMapper objectMapper;

	@Override
	public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
	                                    Authentication authentication) throws IOException {
		
		OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();
		Map<String, Object> attributes = oAuth2User.getAttributes();
		
		// registrationId 추출
		String registrationId = extractRegistrationId(request);
		com.project.qualibank.domain.user.OAuth2Provider provider = 
			com.project.qualibank.domain.user.OAuth2Provider.valueOf(registrationId.toUpperCase());
		
		OAuth2UserInfo oAuth2UserInfo = OAuth2UserInfoFactory.getOAuth2UserInfo(provider, attributes);
		User user = userRepository.findByOauth2ProviderAndOauth2ProviderId(provider, oAuth2UserInfo.getProviderId())
			.orElseThrow(() -> new RuntimeException("사용자를 찾을 수 없습니다."));
		
		// 세션에 provider 정보 저장 (나중에 /api/auth/me에서 사용)
		request.getSession().setAttribute("oauth2_provider", registrationId);
		request.getSession().setAttribute("user_id", user.getId());
		
		// React 앱으로 리다이렉트 (프론트엔드 URL)
		String targetUrl = UriComponentsBuilder.fromUriString("http://localhost:3000/auth/callback")
			.queryParam("success", true)
			.queryParam("userId", user.getId())
			.build().toUriString();
		
		getRedirectStrategy().sendRedirect(request, response, targetUrl);
	}

	private String extractRegistrationId(HttpServletRequest request) {
		String requestURI = request.getRequestURI();
		// /login/oauth2/code/{registrationId} 형식에서 추출
		String[] parts = requestURI.split("/");
		if (parts.length > 0) {
			return parts[parts.length - 1];
		}
		return "google"; // 기본값
	}
}

