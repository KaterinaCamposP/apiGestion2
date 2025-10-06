package cl.kibernumacademy.apiGestion.security.domain;

public enum Role {
    ROLE_USER, // get /api/usuarios/** modo lectura // get /api/productos/** modo lectura
    ROLE_ADMIN // post, put, delete /api/usuarios/** modo escritura // post, put, delete /api/productos/** modo escritura
}
