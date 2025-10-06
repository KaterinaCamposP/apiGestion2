package cl.kibernumacademy.apiGestion.model;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.persistence.*;

@Entity
public class Usuario {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @NotBlank(message = "Nombre is mandatory")
  @Size(max = 100)
  private String nombre;

  @NotBlank(message = "Apellido is mandatory")
  @Size(max = 100)
  private String apellido;

  @NotBlank(message = "Rut is mandatory")
  @Size(max = 100)
  private String rut;

 @Column(nullable = false, unique = true, length = 255)
  private String correo;

  @NotBlank(message = "Password is mandatory")
  @Size(max = 100)
  private String password;

  private boolean active;

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getNombre() {
    return nombre;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  public String getApellido() {
    return apellido;
  }

  public void setApellido(String apellido) {
    this.apellido = apellido;
  }

  public String getRut() {
    return rut;
  }

  public void setRut(String rut) {
    this.rut = rut;
  }

  public String getCorreo() {
    return correo;
  }

  public void setCorreo(String correo) {
    this.correo = correo;
  }

  public String getPassword() {
    return password;
  }
  public void setPassword(String password) {
    this.password = password;
  }

    public boolean isActive(){ return active; }
    public void setActive(boolean active) {this.active = active; }

}
