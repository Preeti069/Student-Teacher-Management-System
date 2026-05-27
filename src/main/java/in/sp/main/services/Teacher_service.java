package in.sp.main.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import in.sp.main.entities.Teacher;
import in.sp.main.repositories.Teacher_repo;

@Service
public class Teacher_service {

	@Autowired
	private Teacher_repo repo;
	
	public Teacher addt(Teacher teacher)
	{
		return repo.save(teacher);
	}
	public List<Teacher> getall()
	{
		return repo.findAll();
	}
	public Teacher getid(int id)
	{
		return repo.findById(id).orElse(null);
	}
	public Teacher updateid(int id, Teacher teacher)
	{
		Teacher update = repo.findById(id).orElse(null);
		if(update !=null)
		{
			teacher.setId(id);
			return repo.save(teacher);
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
	//for pagination
	
	public Page<Teacher> withPagination(int page, int size)
	{
		Pageable pageable = PageRequest.of(page, size);
		return repo.findAll(pageable);
	}
	
}
