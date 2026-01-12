package com.project.qualibank.domain.problem;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ProblemCategory {
	KOREAN("국어"),
	MATH("수학"),
	ENGLISH("영어"),
	KOREAN_HISTORY("한국사"),
	SOCIAL("사회"),
	SCIENCE("과학"),
	ETC("기타");

	private final String name;
}


