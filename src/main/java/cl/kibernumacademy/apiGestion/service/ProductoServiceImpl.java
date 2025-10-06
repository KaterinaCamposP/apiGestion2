package cl.kibernumacademy.apiGestion.service;

import java.util.List;
import java.util.Optional;

import cl.kibernumacademy.apiGestion.dto.ProductoDTO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import cl.kibernumacademy.apiGestion.exception.ResourceNotFoundException;
import cl.kibernumacademy.apiGestion.model.Producto;
import cl.kibernumacademy.apiGestion.repository.IProductoRepository;

@Service
public class ProductoServiceImpl implements IProductoService {

  private final IProductoRepository productoRepository;

  public ProductoServiceImpl(IProductoRepository productoRepository) {
    this.productoRepository = productoRepository;
  }

  @Override
  public List<Producto> findAll() {
    return productoRepository.findAllByActiveTrue(); // Solo productos activos
  }
  

  @Override
  public Optional<Producto> findById(Long id) {
    return this.productoRepository.findById(id); // * Select * from products where id = ?;
  }


  @Override
  @Transactional
  public Producto create(ProductoDTO productoDTO) {
    Producto producto = new Producto();
    producto.setNombre(productoDTO.getNombre());
    producto.setDescripcion(productoDTO.getDescripcion());
    producto.setStock(productoDTO.getStock());
    producto.setPrecio(productoDTO.getPrecio());
    producto.setActive(productoDTO.isActive());
    return this.productoRepository.save(producto);
  }

  @Override
  @Transactional
  public Producto update(Long id, ProductoDTO producto) {
    Producto existing = this.productoRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Producto not found: " + id));

    existing.setNombre(producto.getNombre());
    existing.setDescripcion(producto.getDescripcion());
    existing.setStock(producto.getStock());
    existing.setPrecio(producto.getPrecio());
    existing.setActive(producto.isActive());
    return this.productoRepository.save(existing); // * Update products set title = ?, author = ?,
  }

  @Override
  public boolean delete(Long id) {
    Optional<Producto> productoOpt = productoRepository.findById(id);
    if (productoOpt.isPresent()) {
      Producto producto = productoOpt.get();
      producto.setActive(false); // Soft delete
      productoRepository.save(producto);
      return true;
    }
    return false;
  }


}
