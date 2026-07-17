package com.tienda.service;
import com.tienda.domain.Categoria;
import com.tienda.repository.CategoriaRepository;
import java.io.IOException;
import java.util.*;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
@Service
public class CategoriaService {
 private final CategoriaRepository repository; private final FirebaseStorageService storage;
 public CategoriaService(CategoriaRepository r,FirebaseStorageService s){repository=r;storage=s;}
 @Transactional(readOnly=true) public List<Categoria> getCategorias(boolean activo){return activo?repository.findByActivoTrue():repository.findAll();}
 @Transactional(readOnly=true) public Optional<Categoria> getCategoria(Integer id){return repository.findById(id);}
 @Transactional public void save(Categoria c,MultipartFile f){c=repository.save(c);if(f!=null&&!f.isEmpty())try{c.setRutaImagen(storage.uploadImage(f,"categoria",c.getIdCategoria()));repository.save(c);}catch(IOException e){throw new IllegalStateException("No se pudo guardar la imagen",e);}}
 @Transactional public void delete(Integer id){if(!repository.existsById(id))throw new IllegalArgumentException("Categoría inexistente");try{repository.deleteById(id);repository.flush();}catch(DataIntegrityViolationException e){throw new IllegalStateException("Categoría con datos asociados",e);}}
}