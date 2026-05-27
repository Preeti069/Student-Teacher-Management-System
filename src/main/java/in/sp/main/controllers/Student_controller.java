package in.sp.main.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import in.sp.main.entities.Student2;
import in.sp.main.services.Student_service;

@RestController
@RequestMapping("/student")
public class Student_controller {

	@Autowired
	private Student_service service;
	@PostMapping
	public Student2 addstud(@RequestBody Student2 studnet)
	{
		return service.addstud(studnet);
	}
	@GetMapping
	public List<Student2> getall(){
		return service.getall();
	}
	@GetMapping("/{id}")
	public ResponseEntity<?> getid(@PathVariable int id)
	{
		Student2 get = service.getid(id);
		if(get !=null)
		{
		  return ResponseEntity.ok(get);
			
		}
		else {
			return ResponseEntity.status(404).body("not found id");
		}
	}
	@PutMapping("/{id}")
	public ResponseEntity<?> updateid(@PathVariable int id, @RequestBody Student2 student)
	{
		Student2 update=service.updateid(id, student);
		if(update !=null)
		{
			return ResponseEntity.ok(update); 
		}
		else {
			return ResponseEntity.status(404).body("not found id");
		}
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteid(@PathVariable int id)
	{
		boolean isdeleted = service.deleteid(id);
		if(isdeleted)
		{
			return ResponseEntity.ok("deleted");
		}
		else {
			return ResponseEntity.status(404).body("not found id");
		}
	}
	
	@GetMapping("/page")
	public Page<Student2> withPAgination(@RequestParam int page, @RequestParam int size)
	{
		return service.withPagination(page, size);
	}
}
