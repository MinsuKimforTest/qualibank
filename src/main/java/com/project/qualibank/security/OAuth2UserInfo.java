package com.project.qualibank.security;

public interface OAuth2UserInfo {
	String getProviderId();
	String getEmail();
	String getName();
	String getProfileImageUrl();
	String getNameAttributeKey();
}


