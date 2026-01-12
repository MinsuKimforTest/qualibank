package com.project.qualibank.controller;

import com.project.qualibank.domain.user.OAuth2Provider;
import com.project.qualibank.domain.user.User;
import com.project.qualibank.dto.response.ApiResponse;
import com.project.qualibank.dto.response.UserResponse;
import com.project.qualibank.repository.UserRepository;
import com.project.qualibank.security.OAuth2UserInfo;
import com.project.qualibank.security.OAuth2UserInfoFactory;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

	private final UserRepository userRepository;

	@GetMapping("/me")
	public ResponseEntity<ApiResponse<UserResponse>> getCurrentUser(
		@AuthenticationPrincipal OAuth2User oAuth2User,
		HttpSession session) {
		
		if (oAuth2User == null) {
			return ResponseEntity.ok(ApiResponse.error("로그인이 필요합니다."));
		}

		// 세션에서 provider 정보 가져오기 (OAuth2SuccessHandler에서 저장)
		String registrationId = (String) session.getAttribute("oauth2_provider");
		if (registrationId == null) {
			// 세션에 없으면 attributes에서 추출 시도
			registrationId = extractRegistrationIdFromAttributes(oAuth2User.getAttributes());
		}

		OAuth2Provider provider = OAuth2Provider.valueOf(registrationId.toUpperCase());
		OAuth2UserInfo userInfo = OAuth2UserInfoFactory.getOAuth2UserInfo(provider, oAuth2User.getAttributes());

		User user = userRepository.findByOauth2ProviderAndOauth2ProviderId(provider, userInfo.getProviderId())
			.orElseThrow(() -> new RuntimeException("사용자를 찾을 수 없습니다."));

		return ResponseEntity.ok(ApiResponse.success(UserResponse.from(user)));
	}

	@GetMapping("/login-urls")
	public ResponseEntity<ApiResponse<Map<String, String>>> getLoginUrls() {
		Map<String, String> loginUrls = Map.of(
			"google", "/oauth2/authorization/google",
			"kakao", "/oauth2/authorization/kakao",
			"naver", "/oauth2/authorization/naver"
		);
		return ResponseEntity.ok(ApiResponse.success(loginUrls));
	}

	@PostMapping("/logout")
	public ResponseEntity<ApiResponse<Void>> logout(HttpSession session) {
		session.invalidate();
		return ResponseEntity.ok(ApiResponse.success("로그아웃되었습니다.", null));
	}

	private String extractRegistrationIdFromAttributes(Map<String, Object> attributes) {
		// Google: sub 속성 존재
		if (attributes.containsKey("sub")) {
			return "GOOGLE";
		}
		// Kakao: id 속성 존재
		if (attributes.containsKey("id")) {
			return "KAKAO";
		}
		// Naver: response 속성 존재
		if (attributes.containsKey("response")) {
			return "NAVER";
		}
		// 기본값
		return "GOOGLE";
	}
}

