package com.project.qualibank.repository;

import com.project.qualibank.domain.problem.Problem;
import com.project.qualibank.domain.user.User;
import com.project.qualibank.domain.userproblem.UserProblem;
import com.project.qualibank.domain.userproblem.UserProblemStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserProblemRepository extends JpaRepository<UserProblem, Long> {
	Optional<UserProblem> findByUserAndProblem(User user, Problem problem);
	Page<UserProblem> findByUser(User user, Pageable pageable);
	Page<UserProblem> findByUserAndStatus(User user, UserProblemStatus status, Pageable pageable);
	
	@Query("SELECT COUNT(up) FROM UserProblem up WHERE up.user = :user AND up.status = :status")
	Long countByUserAndStatus(@Param("user") User user, @Param("status") UserProblemStatus status);
	
	@Query("SELECT COUNT(up) FROM UserProblem up WHERE up.user = :user")
	Long countByUser(@Param("user") User user);
	
	List<UserProblem> findByUserOrderByLastAttemptedAtDesc(User user, Pageable pageable);
}


