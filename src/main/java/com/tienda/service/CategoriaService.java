package com.tienda.service;
import com.tienda.domain.Categoria;
import com.tienda.repository.CategoriaRepository;
import java.util.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
@Service public class CategoriaService{
 private final CategoriaRepository repository;
 public CategoriaService(CategoriaRepository r){repository=r;}
 @Transactional(readOnly=true) public List<Categoria> getCategorias(boolean activo){return activo?repository.findByActivoTrue():repository.findAll();}
 @Transactional(readOnly=true) public Optional<Categoria> getCategoria(Integer id){return repository.findById(id);}
 @Transactional public void save(Categoria c,MultipartFile f){repository.save(c);}
 @Transactional public void delete(Integer id){if(!repository.existsById(id))throw new IllegalArgumentException("Categoría inexistente");repository.deleteById(id);}
}