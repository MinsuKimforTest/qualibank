package com.project.qualibank.domain.problem;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ProblemSource {
	KICE("한국교육과정평가원", "KICE"),
	KICE_PAST("한국교육과정평가원 기출", "KICE_PAST"),
	PRIVATE_INSTITUTE("사설기관", "PRIVATE"),
	ETC("기타", "ETC");

	private final String name;
	private final String code;
}


