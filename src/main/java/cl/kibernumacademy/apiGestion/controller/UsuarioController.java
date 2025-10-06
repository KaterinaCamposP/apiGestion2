package cl.kibernumacademy.apiGestion.controller;

import cl.kibernumacademy.apiGestion.dto.UsuarioDTO;
import cl.kibernumacademy.apiGestion.model.Usuario;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

import cl.kibernumacademy.apiGestion.service.IUsuarioService;

@RestController
@RequestMapping("/api/v1/usuarios")
public class UsuarioController {
  
  private final IUsuarioService usuarioService;

  public UsuarioController(IUsuarioService usuarioService) {
    this.usuarioService = usuarioService;
  }
  // Jackson -> JSON
  @PostMapping
  public ResponseEntity<Usuario> createUsuario(@RequestBody UsuarioDTO usuarioDTO) {
    Usuario createdusuario = this.usuarioService.create(usuarioDTO);
    return new ResponseEntity<>(createdusuario, HttpStatus.CREATED);
  }

  @GetMapping
  public ResponseEntity<List<Usuario>> getAllusuarios() {
    return ResponseEntity.ok(this.usuarioService.findAll());
  }

  @PutMapping("/{id}")
  public ResponseEntity<Usuario> updateUsuario(@PathVariable Long id, @Valid @RequestBody UsuarioDTO usuarioDTO) {
    return ResponseEntity.ok(this.usuarioService.update(id, usuarioDTO));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteUsuario(@PathVariable Long id) {
    boolean eliminado = usuarioService.delete(id);
    if (eliminado) {
      return ResponseEntity.noContent().build();
    } else {
      return ResponseEntity.notFound().build();
    }
  }

}