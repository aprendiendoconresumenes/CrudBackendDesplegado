package Crud.Ejemplar.Gestores;

import Crud.Ejemplar.Dto.ProductoDto;
import Crud.Ejemplar.Services.ProductoServices;
import java.io.IOException;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping()
@RequiredArgsConstructor
@CrossOrigin
public class GestorProductos {
    
    @Autowired
    ProductoServices adminProductService;

    @PostMapping("/crearProducto")
    public ResponseEntity<Boolean> crearProducto(@ModelAttribute ProductoDto productDto) throws IOException {
        boolean creado = adminProductService.crearProducto(productDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @GetMapping("/recuperarProductos")
    public ResponseEntity<List<ProductoDto>> recuperarProductos() {
        List<ProductoDto> products = adminProductService.recuperarTodosLosProductos();
        return ResponseEntity.ok(products);
    }
    
    @GetMapping("/recuperarProductoPorId/{idProducto}")
    public ResponseEntity<List<ProductoDto>> recuperarProductos(@PathVariable Long idProducto) {
        System.out.println("inicio");
        List<ProductoDto> products = adminProductService.recuperarTodosLosProductos();
        return ResponseEntity.ok(products);
    }
    
    @PutMapping("/actualizarProducto")
    public ResponseEntity<Boolean> actualizarProducto(@ModelAttribute ProductoDto dto)throws IOException  {
        boolean actualizado = adminProductService.actualizarProducto(dto);
        return ResponseEntity.ok(actualizado);
    }
    
    @DeleteMapping("borrarProducto/{idProducto}")
    public ResponseEntity<String> borrarProducto (@PathVariable Long idProducto){
        System.out.println("BORRAR PRODUCTO EN PROCCESO");
         adminProductService.borrarProducto(idProducto);
       
        return ResponseEntity.ok("PRODUCTO BORRADO");
    }
    
}
