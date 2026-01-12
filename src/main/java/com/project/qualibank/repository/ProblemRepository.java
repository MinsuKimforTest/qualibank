package com.project.qualibank.repository;

import com.project.qualibank.domain.problem.Problem;
import com.project.qualibank.domain.problem.ProblemCategory;
import com.project.qualibank.domain.problem.ProblemDifficulty;
import com.project.qualibank.domain.problem.ProblemSource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProblemRepository extends JpaRepository<Problem, Long> {
	Page<Problem> findByCategory(ProblemCategory category, Pageable pageable);
	Page<Problem> findBySource(ProblemSource source, Pageable pageable);
	Page<Problem> findByDifficulty(ProblemDifficulty difficulty, Pageable pageable);
	
	@Query("SELECT p FROM Problem p WHERE " +
	       "(:category IS NULL OR p.category = :category) AND " +
	       "(:source IS NULL OR p.source = :source) AND " +
	       "(:difficulty IS NULL OR p.difficulty = :difficulty) AND " +
	       "(:keyword IS NULL OR p.title LIKE %:keyword% OR p.content LIKE %:keyword%)")
	Page<Problem> searchProblems(
		@Param("category") ProblemCategory category,
		@Param("source") ProblemSource source,
		@Param("difficulty") ProblemDifficulty difficulty,
		@Param("keyword") String keyword,
		Pageable pageable
	);
	
	List<Problem> findBySourceUrl(String sourceUrl);
}


