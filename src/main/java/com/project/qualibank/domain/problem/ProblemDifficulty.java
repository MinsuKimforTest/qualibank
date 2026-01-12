package com.project.qualibank.domain.problem;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ProblemDifficulty {
	EASY("쉬움", 1),
	NORMAL("보통", 2),
	HARD("어려움", 3),
	VERY_HARD("매우 어려움", 4);

	private final String name;
	private final int level;
}


