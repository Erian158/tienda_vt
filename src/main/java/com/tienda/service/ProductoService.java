package com.tienda.service;
import com.tienda.domain.Producto;
import com.tienda.repository.ProductoRepository;
import java.io.IOException;
import java.util.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
@Service public class ProductoService{
 private final ProductoRepository repository;private final FirebaseStorageService storage;
 public ProductoService(ProductoRepository r,FirebaseStorageService s){repository=r;storage=s;}
 @Transactional(readOnly=true) public List<Producto> getProductos(boolean activo){return activo?repository.findByActivoTrue():repository.findAll();}
 @Transactional(readOnly=true) public Optional<Producto> getProducto(Integer id){return repository.findById(id);}
 @Transactional(readOnly=true) public List<Producto> getProductosPorCategoria(Integer id){return repository.findByCategoriaIdCategoriaAndActivoTrue(id);}
 @Transactional public void save(Producto p,MultipartFile f){p=repository.save(p);if(f!=null&&!f.isEmpty())try{p.setRutaImagen(storage.uploadImage(f,"producto",p.getIdProducto()));repository.save(p);}catch(IOException e){throw new IllegalStateException(e);}}
 @Transactional public void delete(Integer id){repository.deleteById(id);}
}