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

import in.sp.main.entities.Teacher;
import in.sp.main.services.Teacher_service;

@RestController
@RequestMapping("/teacher")
public class Teacher_controller {

	@Autowired
	private Teacher_service service;
	
	@PostMapping
	public Teacher addt(@RequestBody Teacher teacher)
	{
		return service.addt(teacher);
	}
	@GetMapping
	public List<Teacher> getall()
	{
		return service.getall();
	}
	@GetMapping("/{id}")
	public ResponseEntity<?> getid(@PathVariable int id)
	{
		Teacher get = service.getid(id);
		
		if(get !=null)
		{
			return ResponseEntity.ok(get);
		}
		else {
			return ResponseEntity.status(404).body("not found id");
		}
	}
	@PutMapping("/{id}")
	public ResponseEntity<?> updateid(@PathVariable int id, @RequestBody Teacher teacher)
	{
		Teacher update = service.updateid(id, teacher);
		
		if(update !=null)
		{
			return ResponseEntity.ok(update);
		}
		else
		return ResponseEntity.status(404).body("not fund id");
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteid(@PathVariable int id)
	{
		boolean isdeleted=service.deleteid(id);
		if(isdeleted)
		{
			return ResponseEntity.ok("deledted");
		}
		else {
			return ResponseEntity.status(404).body("not found id");
		}
	}
	
	@GetMapping("/page")
	public Page<Teacher> withPagnation(@RequestParam int page, @RequestParam int size)
	{
		return service.withPagination(page, size);
	}
	
}
