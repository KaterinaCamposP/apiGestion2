package cl.kibernumacademy.apiGestion.service;

import java.util.List;
import java.util.Optional;

import cl.kibernumacademy.apiGestion.dto.ProductoDTO;
import cl.kibernumacademy.apiGestion.model.Producto;
import cl.kibernumacademy.apiGestion.repository.IProductoRepository;

public interface IProductoService {
  List<Producto> findAll();
  Optional<Producto> findById(Long id);
  Producto create(ProductoDTO productoDTO);
  Producto update(Long id, ProductoDTO producto);
  boolean delete(Long id);


}
