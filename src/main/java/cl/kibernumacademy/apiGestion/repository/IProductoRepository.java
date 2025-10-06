package cl.kibernumacademy.apiGestion.repository;
import java.util.List;
import cl.kibernumacademy.apiGestion.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IProductoRepository extends JpaRepository<Producto, Long> {

    List<Producto> findAllByActiveTrue();
}
