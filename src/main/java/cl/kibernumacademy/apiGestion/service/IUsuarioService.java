package cl.kibernumacademy.apiGestion.service;

import java.util.List;
import java.util.Optional;

import cl.kibernumacademy.apiGestion.dto.UsuarioDTO;
import cl.kibernumacademy.apiGestion.model.Usuario;
import cl.kibernumacademy.apiGestion.repository.IUsuarioRepository;

public interface IUsuarioService {
  List<Usuario> findAll();
  List<Usuario> findByCorreoAndActiveTrue(String correo);
  Optional<Usuario> findById(Long id);
  Usuario create(UsuarioDTO usuarioDTO);
  Usuario update(Long id, UsuarioDTO usuario);
  boolean delete(Long id);
}
