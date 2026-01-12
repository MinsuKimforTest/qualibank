package com.project.qualibank.domain.userproblem;

import com.project.qualibank.domain.common.BaseEntity;
import com.project.qualibank.domain.problem.Problem;
import com.project.qualibank.domain.user.User;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "user_problems", uniqueConstraints = {
	@UniqueConstraint(name = "uk_user_problem", columnNames = {"user_id", "problem_id"})
})
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class UserProblem extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id", nullable = false)
	private User user;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "problem_id", nullable = false)
	private Problem problem;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private UserProblemStatus status = UserProblemStatus.NOT_ATTEMPTED;

	@Column(name = "attempt_count", nullable = false)
	private Integer attemptCount = 0;

	@Column(name = "last_attempted_at")
	private java.time.LocalDateTime lastAttemptedAt;

	@Column(name = "user_answer", length = 10)
	private String userAnswer;

	@Builder
	public UserProblem(User user, Problem problem) {
		this.user = user;
		this.problem = problem;
		this.status = UserProblemStatus.NOT_ATTEMPTED;
		this.attemptCount = 0;
	}

	public void submitAnswer(String userAnswer, boolean isCorrect) {
		this.userAnswer = userAnswer;
		this.attemptCount++;
		this.lastAttemptedAt = java.time.LocalDateTime.now();
		this.status = isCorrect ? UserProblemStatus.CORRECT : UserProblemStatus.INCORRECT;
	}

	public void reset() {
		this.status = UserProblemStatus.NOT_ATTEMPTED;
		this.userAnswer = null;
		this.attemptCount = 0;
		this.lastAttemptedAt = null;
	}
}


