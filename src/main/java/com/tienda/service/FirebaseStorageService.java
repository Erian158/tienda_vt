package com.tienda.service;
import java.io.IOException;
import java.nio.file.*;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
@Service
public class FirebaseStorageService {
 @Value("${app.upload.dir:uploads}") private String uploadDir;
 public String uploadImage(MultipartFile file,String folder,Integer id) throws IOException{
  if(file==null||file.isEmpty())return null;
  String original=file.getOriginalFilename()==null?"imagen":file.getOriginalFilename();
  String ext=original.contains(".")?original.substring(original.lastIndexOf('.')):"";
  String name=folder+"-"+id+"-"+UUID.randomUUID()+ext;
  Path dir=Paths.get(uploadDir).toAbsolutePath().normalize();Files.createDirectories(dir);
  Files.copy(file.getInputStream(),dir.resolve(name),StandardCopyOption.REPLACE_EXISTING);
  return "/uploads/"+name;
 }
}