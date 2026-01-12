package com.project.qualibank.domain.user;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum OAuth2Provider {
	GOOGLE("google", "구글"),
	KAKAO("kakao", "카카오"),
	NAVER("naver", "네이버");

	private final String registrationId;
	private final String name;
}


