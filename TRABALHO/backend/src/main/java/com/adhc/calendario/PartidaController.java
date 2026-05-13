package com.adhc.calendario;

import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/partidas")
@CrossOrigin(origins = "*")
public class PartidaController {

  private final PartidaService partidaService;
  private final AdminAuthService adminAuthService;

   public PartidaController(PartidaService partidaService, AdminAuthService adminAuthService) {
    this.partidaService = partidaService;
    this.adminAuthService = adminAuthService;
  }

  @GetMapping
  public List<Partida> listar() {
    return partidaService.listar();
  }

@PostMapping("/login")
  public Map<String, String> login(
      @RequestHeader("X-Admin-User") String username,
      @RequestHeader("X-Admin-Pass") String password) {
    adminAuthService.exigirAcesso(username, password);
    return Map.of("status", "ok");
  }

  @PutMapping
  public List<Partida> salvar(
      @RequestHeader("X-Admin-User") String username,
      @RequestHeader("X-Admin-Pass") String password,
      @RequestBody List<Partida> partidas) {
    adminAuthService.exigirAcesso(username, password);
    return partidaService.salvar(partidas);
  }

  @PostMapping("/reset")
  public List<Partida> resetar(
      @RequestHeader("X-Admin-User") String username,
      @RequestHeader("X-Admin-Pass") String password) {
    adminAuthService.exigirAcesso(username, password);
    return partidaService.resetar();
  }
}