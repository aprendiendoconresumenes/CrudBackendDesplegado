package Crud.Ejemplar.Services;

import Crud.Ejemplar.Dto.ProductoDto;
import Crud.Ejemplar.Entity.Producto;
import Crud.Ejemplar.Repository.ProductoRepository;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductoServices {
    
    @Autowired
    ProductoRepository productRepository;

    public boolean crearProducto(ProductoDto productDto) throws IOException {
        Producto product = new Producto();
        product.setNombre(productDto.getNombre());
        product.setPrecio(productDto.getPrecio());
        product.setDescripcion(productDto.getDescripcion());
        product.setImg(productDto.getImg().getBytes());

        product.setFecha(LocalDate.now());

        System.out.println("PRODUCTO ANTES DE GUARDAR");
        product.toString();
        productRepository.save(product);
        return true;
    }

    public boolean actualizarProducto(ProductoDto dto) throws IOException {

        Optional<Producto> optional = productRepository.findById(dto.getId());

        Producto producto = optional.get();

        producto.setNombre(dto.getNombre());
        producto.setPrecio(dto.getPrecio());
        producto.setDescripcion(dto.getDescripcion());
        producto.setImg(dto.getImg().getBytes());
        productRepository.save(producto);
        return true;
    }

    public List<ProductoDto> recuperarTodosLosProductos() {
        List<Producto> productos = productRepository.findAll();

        List<ProductoDto> productosDto = new ArrayList<>();;

        for (int i = 0; i < productos.size(); i++) {
            ProductoDto dto = new ProductoDto();
            dto.setId(productos.get(i).getId());
            dto.setPrecio(productos.get(i).getPrecio());
            dto.setNombre(productos.get(i).getNombre());
            dto.setDescripcion(productos.get(i).getDescripcion());
            dto.setFecha(productos.get(i).getFecha());

            dto.setByteImg(productos.get(i).getImg());

            productosDto.add(dto);
        }

        return productosDto;
    }

    public ProductoDto recuperarProductoPorId(Long id) {
        Optional<Producto> optional = productRepository.findById(id);
        Producto producto = optional.get();

        ProductoDto dto = new ProductoDto();
        dto.setId(producto.getId());
        dto.setPrecio(producto.getPrecio());
        dto.setNombre(producto.getNombre());
        dto.setDescripcion(producto.getDescripcion());
        dto.setFecha(producto.getFecha());


        dto.setByteImg(producto.getImg());

        return dto;
    }

    public void borrarProducto(Long idProducto) {

        productRepository.deleteById(idProducto);
    }
    
}
