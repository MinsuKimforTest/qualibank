package com.project.qualibank.security;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationFailureHandler;
import org.springframework.stereotype.Component;
import org.springframework.web.util.UriComponentsBuilder;

import java.io.IOException;

@Slf4j
@Component
public class OAuth2FailureHandler extends SimpleUrlAuthenticationFailureHandler {

	@Override
	public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response,
	                                    AuthenticationException exception) throws IOException {
		
		log.error("OAuth2 인증 실패: {}", exception.getMessage());
		
		// React 앱으로 리다이렉트
		String targetUrl = UriComponentsBuilder.fromUriString("http://localhost:3000/auth/callback")
			.queryParam("success", false)
			.queryParam("error", exception.getMessage())
			.build().toUriString();
		
		getRedirectStrategy().sendRedirect(request, response, targetUrl);
	}
}


