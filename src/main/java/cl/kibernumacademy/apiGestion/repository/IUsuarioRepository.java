package cl.kibernumacademy.apiGestion.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import cl.kibernumacademy.apiGestion.model.Usuario;

import java.util.List;

public interface IUsuarioRepository extends JpaRepository<Usuario, Long> {

	List<Usuario> findByCorreoAndActiveTrue(String correo);
}
