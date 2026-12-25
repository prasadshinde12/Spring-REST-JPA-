package example.spring.rest.data.jpa.model;

import jakarta.persistence.*;

import java.util.Collection;
@Entity
@Table(name = "Dept_Master")
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "dept_no")

    private Integer deptNo;
    @Column(name = "dept_name", length = 15)
    private String name;
    @Column(name = "dept_location", length = 15)
    private String location;
    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "dept_no")
    public Collection<Employee> employees;
    public Department() {

    }
    public Department(Integer deptNo, String name, String location, Collection<Employee> employees) {
        super();
        this.deptNo = deptNo;
        this.name = name;
        this.location = location;
        this.employees = employees;
    }
    public Integer getDeptNo() {
        return deptNo;
    }
    public void setDeptNo(Integer deptNo) {
        this.deptNo = deptNo;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    }
    public Collection<Employee> getEmployees() {
        return employees;
    }
    public void setEmployees(Collection<Employee> employees) {
        this.employees = employees;
    }
    public void addEmployee(Employee emp)
    {
        employees.add(emp);
    }
    @Override
    public String toString() {
        return "Department [deptNo=" + deptNo + ", name=" + name + ", location=" + location + ", employees=" + employees
                + "]";
    }

}