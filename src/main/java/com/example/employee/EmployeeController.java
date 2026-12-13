package com.example.employee;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
@RestController
@RequestMapping("/api/employees")
@CrossOrigin
public class EmployeeController {
  private final EmployeeRepository repository;
  public EmployeeController(EmployeeRepository repository){this.repository=repository;}
  @GetMapping public List<Employee> all(){return repository.findAll();}
  @GetMapping("/{id}") public Employee one(@PathVariable String id){return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Employee not found"));}
  @PostMapping public Employee create(@RequestBody Employee employee){
    if(employee.getName()==null || employee.getName().isBlank() || employee.getEmail()==null || employee.getEmail().isBlank())
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Name and email are required");
    if(repository.existsByEmail(employee.getEmail())) throw new ResponseStatusException(HttpStatus.CONFLICT,"Email already exists");
    employee.setId(null); return repository.save(employee);
  }
  @PutMapping("/{id}") public Employee update(@PathVariable String id,@RequestBody Employee input){
    Employee e=one(id); e.setName(input.getName()); e.setEmail(input.getEmail()); e.setDepartment(input.getDepartment());
    e.setPosition(input.getPosition()); e.setSalary(input.getSalary()); return repository.save(e);
  }
  @DeleteMapping("/{id}") public void delete(@PathVariable String id){repository.delete(one(id));}
}
