package com.tienda.controller;
import com.tienda.service.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller
public class IndexController {
 private final ProductoService productos; private final CategoriaService categorias;
 public IndexController(ProductoService p,CategoriaService c){productos=p;categorias=c;}
 @GetMapping("/") public String inicio(Model m){m.addAttribute("productos",productos.getProductos(true));m.addAttribute("categorias",categorias.getCategorias(true));return "/index";}
 @GetMapping("/consultas/{idCategoria}") public String filtrar(@PathVariable Integer idCategoria,Model m){m.addAttribute("productos",productos.getProductosPorCategoria(idCategoria));m.addAttribute("categorias",categorias.getCategorias(true));return "/index";}
}