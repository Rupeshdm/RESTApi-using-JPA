package com.levi.spring_demo_project.controller;

import com.levi.spring_demo_project.model.Student;
import com.levi.spring_demo_project.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {
    @Autowired
    private StudentService studentService;

    @GetMapping("/details") //Get
    public ResponseEntity<List<Student>> getStudentDetails()
    {
        try{
            List<Student> student = studentService.getStudentDetails();
            return new ResponseEntity<>(student,HttpStatus.OK);
        }
        catch(Exception e)
        {
            return new ResponseEntity<>(null,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/details/{id}") //Get using Id
    public ResponseEntity<Student> getStudentById(@PathVariable int id)
    {
        try{
            Student student = studentService.getStudentById(id);
            return new ResponseEntity<>(student,HttpStatus.OK);
        }
        catch(Exception e)
        {
            return new ResponseEntity<>(null,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/details") //Post
    public ResponseEntity<Student> addStudent(@RequestBody Student student)
    {
        try{
            Student std = studentService.addStudent(student);
            return new ResponseEntity<>(std,HttpStatus.CREATED);
        }
        catch(Exception e)
        {
            return new ResponseEntity<>(null,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/details/{id}") //Put
    public ResponseEntity<Student> addStudentById(@PathVariable int id, @RequestBody Student student)
    {
        try{
            Student std = studentService.addStudentById(id, student);
            return new ResponseEntity<>(std,HttpStatus.CREATED);
        }
        catch(Exception e){
            return new ResponseEntity<>(null,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/details/{id}") //Delete
    public ResponseEntity<Void> removeStudentById(@PathVariable int id)
    {
        try{
            boolean std = studentService.removeStudentById(id);
            return std? new ResponseEntity<>(HttpStatus.NO_CONTENT): new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
        catch(Exception e)
        {
            return new ResponseEntity<>(null,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/students/{offset}/{pagesize}") //Pagination alone
    public ResponseEntity<List<Student>> getByPagination(@PathVariable int offset,@PathVariable int pagesize)
    {
        return new ResponseEntity<>(studentService.getByPagination(offset,pagesize),HttpStatus.OK);
    }

    @GetMapping("/students/{offset}/{pagesize}/{field}") //Pagination and Sorting
    public ResponseEntity<List<Student>> getByPaginationandSort(@PathVariable int offset,@PathVariable int pagesize,@PathVariable String field)
    {
    return new ResponseEntity<>(studentService.getByPaginationAndSort(offset,pagesize,field),HttpStatus.OK);
    }

    @GetMapping("/students/sortBy/{field}") //Sorting alone
    public ResponseEntity<List<Student>> sortByField(@PathVariable String field)

    {
        return new ResponseEntity<>(studentService.sortByField(field),HttpStatus.OK);
    }


}
