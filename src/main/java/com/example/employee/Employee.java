package com.example.employee;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
@Document(collection = "employees")
public class Employee {
  @Id private String id;
  private String name;
  private String email;
  private String department;
  private String position;
  private double salary;
  public Employee() {}
  public Employee(String name, String email, String department, String position, double salary) {
    this.name=name; this.email=email; this.department=department; this.position=position; this.salary=salary;
  }
  public String getId(){return id;} public void setId(String id){this.id=id;}
  public String getName(){return name;} public void setName(String name){this.name=name;}
  public String getEmail(){return email;} public void setEmail(String email){this.email=email;}
  public String getDepartment(){return department;} public void setDepartment(String department){this.department=department;}
  public String getPosition(){return position;} public void setPosition(String position){this.position=position;}
  public double getSalary(){return salary;} public void setSalary(double salary){this.salary=salary;}
}
