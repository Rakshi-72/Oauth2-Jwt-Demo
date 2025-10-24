package com.rakshi.outh2.security.config;

import com.rakshi.outh2.security.service.JwtService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class OAuth2LoginSuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

    private final JwtService jwtService;
    private final String cookieName;
    private final long expirationMs;

    public OAuth2LoginSuccessHandler(JwtService jwtService,
                                     @Value("${app.jwt.cookie-name}") String cookieName,
                                     @Value("${app.jwt.expiration-ms}") long expirationMs) {
        this.jwtService = jwtService;
        this.cookieName = cookieName;
        this.expirationMs = expirationMs;
        // Redirect to this URL after a successful login
        this.setDefaultTargetUrl("/dashboard");
    }

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException {
        OidcUser oidcUser = (OidcUser) authentication.getPrincipal();
        String jwt = jwtService.generateToken(oidcUser);

        Cookie cookie = new Cookie(cookieName, jwt);
        cookie.setHttpOnly(true); // Protects against XSS attacks
        cookie.setSecure(request.isSecure()); // Set to true in production (HTTPS)
        cookie.setPath("/");
        cookie.setMaxAge((int) (expirationMs / 1000));

        response.addCookie(cookie);

        clearAuthenticationAttributes(request);
        getRedirectStrategy().sendRedirect(request, response, getDefaultTargetUrl());
    }
}