package com.tienda.domain;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import lombok.Data;
@Data @Entity @Table(name="categoria")
public class Categoria implements Serializable{
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="id_categoria") private Integer idCategoria;
 @NotBlank @Size(max=30) private String descripcion;
 @Column(name="ruta_imagen",length=1024) private String rutaImagen;
 private boolean activo;
}