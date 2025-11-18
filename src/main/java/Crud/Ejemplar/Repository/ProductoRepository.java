package Crud.Ejemplar.Repository;

import Crud.Ejemplar.Entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository <Producto,Long>{
    
}
