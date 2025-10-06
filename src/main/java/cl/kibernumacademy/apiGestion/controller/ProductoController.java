package cl.kibernumacademy.apiGestion.controller;

import cl.kibernumacademy.apiGestion.dto.ProductoDTO;
import cl.kibernumacademy.apiGestion.model.Producto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

import cl.kibernumacademy.apiGestion.service.IProductoService;
import org.springframework.web.server.ResponseStatusException;


@RestController
@RequestMapping("/api/v1/productos")
public class ProductoController {

  private final IProductoService productoService;

  public ProductoController(IProductoService productoService) {
    this.productoService = productoService;
  }
  // Jackson -> JSON
  @PostMapping
  public ResponseEntity<Producto> createProducto(@RequestBody ProductoDTO productoDTO) {
    Producto createdProducto = this.productoService.create(productoDTO);
    return new ResponseEntity<>(createdProducto, HttpStatus.CREATED);
  }

  @GetMapping
  public ResponseEntity<List<Producto>> getAllProductos() {
    return ResponseEntity.ok(this.productoService.findAll());
  }

  @GetMapping("/{id}")
  public ResponseEntity<Producto> getProducto(@PathVariable Long id) {
    return this.productoService.findById(id)
            .map(ResponseEntity::ok)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado"));
  }

  @PutMapping("/{id}")
  public ResponseEntity<Producto> updateProducto(@PathVariable Long id, @Valid @RequestBody ProductoDTO productoDTO) {
    return ResponseEntity.ok(this.productoService.update(id, productoDTO));
  }


  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteProducto(@PathVariable Long id) {
    boolean eliminado = productoService.delete(id);
    if (eliminado) {
      return ResponseEntity.noContent().build();
    } else {
      return ResponseEntity.notFound().build();
    }
  }


}

