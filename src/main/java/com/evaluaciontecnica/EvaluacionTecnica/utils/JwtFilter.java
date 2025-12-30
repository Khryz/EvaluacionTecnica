package com.evaluaciontecnica.EvaluacionTecnica.utils;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class JwtFilter extends GenericFilter {

  private final JwtUtil jwtUtil;
  private final UserDetailsService userDetailsService;

  public JwtFilter(JwtUtil jwtUtil, UserDetailsService uds) {
    this.jwtUtil = jwtUtil;
    this.userDetailsService = uds;
  }

  @Override
  public void doFilter(
    ServletRequest request,
    ServletResponse response,
    FilterChain chain
  ) throws IOException, ServletException {

    HttpServletRequest req = (HttpServletRequest) request;

    String uri = req.getRequestURI();

    if (uri.startsWith("/swagger-ui")
      || uri.startsWith("/v3/api-docs")
      || uri.startsWith("/h2-console")
      || uri.startsWith("/auth")) {

      chain.doFilter(request, response);
      return;
    }

    String header = req.getHeader("Authorization");

    if (header != null && header.startsWith("Bearer ")) {
      String token = header.substring(7);

      if (jwtUtil.validate(token)) {
        String username = jwtUtil.getUsername(token);

        var userDetails = userDetailsService.loadUserByUsername(username);

        var auth = new UsernamePasswordAuthenticationToken(
          userDetails,
          null,
          userDetails.getAuthorities()
        );

        SecurityContextHolder.getContext().setAuthentication(auth);
      }
    }


    chain.doFilter(request, response);
  }

}
