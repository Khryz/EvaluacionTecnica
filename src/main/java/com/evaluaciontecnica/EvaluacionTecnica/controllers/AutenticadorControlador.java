package com.evaluaciontecnica.EvaluacionTecnica.controllers;

import com.evaluaciontecnica.EvaluacionTecnica.beans.RespuestaGeneralDTO;
import com.evaluaciontecnica.EvaluacionTecnica.beans.login.LoginRequestDTO;
import com.evaluaciontecnica.EvaluacionTecnica.utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AutenticadorControlador {

  @Autowired
  private JwtUtil jwtUtil;
  @Autowired
  private AuthenticationManager authManager;

  @PostMapping("/login")
  public ResponseEntity<?> login(@RequestBody LoginRequestDTO request) {

    Authentication auth = new UsernamePasswordAuthenticationToken(
      request.getUsuario(),
      request.getContrasenia()
    );

    authManager.authenticate(auth);

    return ResponseEntity.ok(RespuestaGeneralDTO.builder()
      .setResultado(jwtUtil.generateToken(request.getUsuario()))
      .build());
  }
}

