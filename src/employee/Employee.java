package employee;

import java.math.BigDecimal;
import java.sql.Date;

public class Employee {
    private int id;
    private String name;
    private String email;
    private String department;
    private BigDecimal salary;
    private String phone;
    private Date hireDate;
    
    // Constructors
    public Employee() {}
    
    public Employee(String name, String email, String department, 
                   BigDecimal salary, String phone, Date hireDate) {
        this.name = name;
        this.email = email;
        this.department = department;
        this.salary = salary;
        this.phone = phone;
        this.hireDate = hireDate;
    }
    
    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getDepartment() { return department; }
    public BigDecimal getSalary() { return salary; }
    public String getPhone() { return phone; }
    public Date getHireDate() { return hireDate; }
    
    // Setters
    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setDepartment(String department) { this.department = department; }
    public void setSalary(BigDecimal salary) { this.salary = salary; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setHireDate(Date hireDate) { this.hireDate = hireDate; }
    
    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Dept: %s | Salary: ₹%.2f",
                id, name, department, salary);
    }
}