package com.adhc.calendario;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AdminAuthService {

  private final String adminUser;
  private final String adminPass;

  public AdminAuthService(
      @Value("${adhc.admin.username:admin}") String adminUser,
      @Value("${adhc.admin.password:adhc2026}") String adminPass) {
    this.adminUser = adminUser;
    this.adminPass = adminPass;
  }

  public boolean validar(String username, String password) {
    if (username == null || password == null) return false;
    return adminUser.equals(username.trim()) && normalizarSenha(adminPass).equals(normalizarSenha(password));
  }

  private String normalizarSenha(String senha) {
    return senha == null ? "" : senha.replaceAll("\\s+", "");
  }

  public void exigirAcesso(String username, String password) {
    if (!validar(username, password)) {
      throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciais de administrador inválidas.");
    }
  }
}