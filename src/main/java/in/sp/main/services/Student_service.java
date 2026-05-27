package in.sp.main.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import in.sp.main.entities.Student2;
import in.sp.main.repositories.Studnet_repo;

@Service
public class Student_service {

	@Autowired
	private Studnet_repo repo;
	

	public Student2 addstud(Student2 student)
	{
		return repo.save(student);
	}
	public List<Student2> getall()
	{
		return repo.findAll();
	}
	public Student2 getid(int id)
	{
		return repo.findById(id).orElse(null);
	}
	public Student2 updateid(int id, Student2 student)
	{
		Student2 update = repo.findById(id).orElse(null);
		
		if(update !=null)
		{
			student.setId(id);
			return repo.save(student);
		}
		else {
			return null;
		}
	}
	public boolean deleteid(int id)
	{
		if(repo.existsById(id))
		{
			repo.deleteById(id);
			return true;
		}
		else {
			return false;
		}
	}
	
	
	public Page<Student2> withPagination(int page, int size)
	{
		Pageable pageable=PageRequest.of(page, size);
		return repo.findAll(pageable);
	}
}
