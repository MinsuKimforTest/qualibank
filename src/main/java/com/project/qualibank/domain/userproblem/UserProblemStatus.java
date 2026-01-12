package com.project.qualibank.domain.userproblem;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum UserProblemStatus {
	NOT_ATTEMPTED("미시도"),
	CORRECT("정답"),
	INCORRECT("오답");

	private final String name;
}


