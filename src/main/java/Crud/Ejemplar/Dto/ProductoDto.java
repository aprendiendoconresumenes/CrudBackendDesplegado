package Crud.Ejemplar.Dto;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import java.time.LocalDate;
import org.springframework.web.multipart.MultipartFile;


public class ProductoDto {

    Long id;

    String descripcion, nombre;

    double precio;

    LocalDate fecha;

    @Lob
    @Column(columnDefinition = "longblob")
    byte[] byteImg;

    MultipartFile img; 

    public ProductoDto() {
    }

    public ProductoDto(Long id, String descripcion, String nombre, double precio, LocalDate fecha, byte[] byteImg, MultipartFile img) {
        this.id = id;
        this.descripcion = descripcion;
        this.nombre = nombre;
        this.precio = precio;
        this.fecha = fecha;
        this.byteImg = byteImg;
        this.img = img;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public byte[] getByteImg() {
        return byteImg;
    }

    public void setByteImg(byte[] byteImg) {
        this.byteImg = byteImg;
    }

    public MultipartFile getImg() {
        return img;
    }

    public void setImg(MultipartFile img) {
        this.img = img;
    }

    @Override
    public String toString() {
        return "ProductoDto{" + "id=" + id + ", descripcion=" + descripcion + ", nombre=" + nombre + ", precio=" + precio + ", fecha=" + fecha + ", byteImg=" + byteImg + ", img=" + img + '}';
    }
    
}
