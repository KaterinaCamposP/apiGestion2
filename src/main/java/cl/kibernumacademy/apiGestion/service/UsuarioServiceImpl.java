package cl.kibernumacademy.apiGestion.service;

import java.util.List;
import java.util.Optional;

import cl.kibernumacademy.apiGestion.dto.UsuarioDTO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import cl.kibernumacademy.apiGestion.exception.ResourceNotFoundException;
import cl.kibernumacademy.apiGestion.model.Usuario;
import cl.kibernumacademy.apiGestion.repository.IUsuarioRepository;

@Service
public class UsuarioServiceImpl implements IUsuarioService {

  private final IUsuarioRepository usuarioRepository;

  public UsuarioServiceImpl(IUsuarioRepository usuarioRepository) {
    this.usuarioRepository = usuarioRepository;
  }

  @Override
  public List<Usuario> findAll() {
    return usuarioRepository.findAll(); // Solo usuarios activos
  }

  public List<Usuario> findByCorreoAndActiveTrue(String correo) {
    return usuarioRepository.findByCorreoAndActiveTrue(correo);
  }

  @Override
  public Optional<Usuario> findById(Long id) {
    return this.usuarioRepository.findById(id); // * Select * from usuarios where id = ?;
  }

  @Override
  @Transactional
  public Usuario create(UsuarioDTO usuarioDTO) {
    Usuario usuario = new Usuario();
    usuario.setNombre(usuarioDTO.getNombre());
    usuario.setApellido(usuarioDTO.getApellido());
    usuario.setRut(usuarioDTO.getRut());
    usuario.setCorreo(usuarioDTO.getCorreo());
    usuario.setPassword(usuarioDTO.getPassword());
    usuario.setActive(usuarioDTO.isActive());
    return this.usuarioRepository.save(usuario);
  }

  @Override
  @Transactional
  public Usuario update(Long id, UsuarioDTO usuario) {
    Usuario existing = this.usuarioRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Usuario not found: " + id));

    existing.setNombre(usuario.getNombre());
    existing.setApellido(usuario.getApellido());
    existing.setRut(usuario.getRut());
    existing.setCorreo(usuario.getCorreo());
    existing.setPassword(usuario.getPassword());
    existing.setActive(usuario.isActive());
    return this.usuarioRepository.save(existing); // * Update usuarios set title = ?, author = ?,
  }

    @Override
  public boolean delete(Long id) {
    Optional<Usuario> usuarioOpt = usuarioRepository.findById(id);
    if (usuarioOpt.isPresent()) {
      Usuario usuario = usuarioOpt.get();
      usuario.setActive(false); // Soft delete
      usuarioRepository.save(usuario);
      return true;
    }
    return false;
  }

}
