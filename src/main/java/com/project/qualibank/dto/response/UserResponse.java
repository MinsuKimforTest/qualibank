package com.project.qualibank.dto.response;

import com.project.qualibank.domain.user.User;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class UserResponse {
	private Long id;
	private String email;
	private String name;
	private String profileImageUrl;
	private String role;

	public static UserResponse from(User user) {
		return UserResponse.builder()
			.id(user.getId())
			.email(user.getEmail())
			.name(user.getName())
			.profileImageUrl(user.getProfileImageUrl())
			.role(user.getRole().name())
			.build();
	}
}


