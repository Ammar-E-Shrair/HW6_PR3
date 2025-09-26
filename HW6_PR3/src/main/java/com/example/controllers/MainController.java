package com.example.controllers;

import com.example.models.Student;
import com.example.models.StudentRepo;
import java.util.Iterator;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MainController {
   @Autowired
   StudentRepo studentRepo;

   @RequestMapping({"/"})
   public String index() {
      return String.format("%s", "Im Spring Programmer");
   }

   @RequestMapping({"/showAll"})
   public String showAll() {
      List<Student> students = this.studentRepo.findAll();
      String s = "";

      Student student;
      for(Iterator var3 = students.iterator(); var3.hasNext(); s = s + student + "<br>") {
         student = (Student)var3.next();
      }

      return String.format("%s", s);
   }
}
