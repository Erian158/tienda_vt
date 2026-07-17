package com.tienda.controller;
import com.tienda.domain.Producto;
import com.tienda.service.*;
import jakarta.validation.Valid;
import java.util.*;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Controller @RequestMapping("/producto")
public class ProductoController {
 private final ProductoService productos; private final CategoriaService categorias; private final MessageSource messages;
 public ProductoController(ProductoService p,CategoriaService c,MessageSource m){productos=p;categorias=c;messages=m;}
 @GetMapping("/listado") public String listado(Model m){var lista=productos.getProductos(false);m.addAttribute("productos",lista);m.addAttribute("totalProductos",lista.size());m.addAttribute("categorias",categorias.getCategorias(true));m.addAttribute("producto",new Producto());return "/producto/listado";}
 @PostMapping("/guardar") public String guardar(@Valid Producto producto,@RequestParam(required=false) MultipartFile imagenFile,RedirectAttributes r){productos.save(producto,imagenFile);r.addFlashAttribute("todoOk",messages.getMessage("mensaje.actualizado",null,Locale.getDefault()));return "redirect:/producto/listado";}
 @PostMapping("/eliminar") public String eliminar(@RequestParam Integer idProducto,RedirectAttributes r){try{productos.delete(idProducto);r.addFlashAttribute("todoOk",messages.getMessage("mensaje.eliminado",null,Locale.getDefault()));}catch(Exception e){r.addFlashAttribute("error",e.getMessage());}return "redirect:/producto/listado";}
 @GetMapping("/modificar/{idProducto}") public String modificar(@PathVariable Integer idProducto,Model m,RedirectAttributes r){var opt=productos.getProducto(idProducto);if(opt.isEmpty()){r.addFlashAttribute("error",messages.getMessage("producto.error01",null,Locale.getDefault()));return "redirect:/producto/listado";}m.addAttribute("producto",opt.get());m.addAttribute("categorias",categorias.getCategorias(true));return "/producto/modifica";}
}