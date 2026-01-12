package com.project.qualibank.domain.user;

import com.project.qualibank.domain.common.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users", uniqueConstraints = {
	@UniqueConstraint(name = "uk_oauth2_provider", columnNames = {"oauth2_provider", "oauth2_provider_id"})
})
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class User extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Enumerated(EnumType.STRING)
	@Column(name = "oauth2_provider", nullable = false)
	private OAuth2Provider oauth2Provider;

	@Column(name = "oauth2_provider_id", nullable = false)
	private String oauth2ProviderId;

	@Column(nullable = false)
	private String email;

	@Column(nullable = false)
	private String name;

	@Column(name = "profile_image_url")
	private String profileImageUrl;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private UserRole role = UserRole.USER;

	@Builder
	public User(OAuth2Provider oauth2Provider, String oauth2ProviderId, String email, String name, String profileImageUrl) {
		this.oauth2Provider = oauth2Provider;
		this.oauth2ProviderId = oauth2ProviderId;
		this.email = email;
		this.name = name;
		this.profileImageUrl = profileImageUrl;
		this.role = UserRole.USER;
	}

	public void updateProfile(String name, String profileImageUrl) {
		this.name = name;
		this.profileImageUrl = profileImageUrl;
	}
}


