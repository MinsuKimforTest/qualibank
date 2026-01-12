package com.project.qualibank.domain.problem;

import com.project.qualibank.domain.common.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "problems")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Problem extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, length = 500)
	private String title;

	@Column(columnDefinition = "TEXT", nullable = false)
	private String content;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private ProblemCategory category;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private ProblemSource source;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private ProblemDifficulty difficulty;

	@Column(name = "correct_answer", nullable = false, length = 10)
	private String correctAnswer;

	@Column(columnDefinition = "TEXT")
	private String explanation;

	@Column(name = "source_url", length = 1000)
	private String sourceUrl;

	@Column(name = "year")
	private Integer year;

	@Column(name = "exam_type", length = 100)
	private String examType;

	@Builder
	public Problem(String title, String content, ProblemCategory category, ProblemSource source,
	               ProblemDifficulty difficulty, String correctAnswer, String explanation,
	               String sourceUrl, Integer year, String examType) {
		this.title = title;
		this.content = content;
		this.category = category;
		this.source = source;
		this.difficulty = difficulty;
		this.correctAnswer = correctAnswer;
		this.explanation = explanation;
		this.sourceUrl = sourceUrl;
		this.year = year;
		this.examType = examType;
	}

	public void updateContent(String title, String content, String explanation) {
		this.title = title;
		this.content = content;
		this.explanation = explanation;
	}
}


