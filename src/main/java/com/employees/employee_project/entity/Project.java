package com.employees.employee_project.entity;

import javax.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "projects")
public class Project {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer Id;

    @Column(name = "title")
    private String title;

    @Column(name = "startdate")
    private Date startdate;

    @Column(name = "endDate")
    private Date endDate;

    @Column(name = "budget")
    private Integer budget;

    @ManyToMany
    @JoinTable(
            name = "employees_projects",
            joinColumns = @JoinColumn(name =  "project_id"),
            inverseJoinColumns = @JoinColumn(name = "employee_id")
    )
    private List<Employee> employees;

    public Project(Integer id, String title, Date startdate, Date endDate, Integer budget) {
        Id = id;
        this.title = title;
        this.startdate = startdate;
        this.endDate = endDate;
        this.budget = budget;
    }

    public Project() {
    }

    public Integer getId() {
        return Id;
    }

    public String getTitle() {
        return title;
    }

    public Date getStartdate() {
        return startdate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public Integer getBudget() {
        return budget;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setId(Integer id) {
        Id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setStartdate(Date startdate) {
        this.startdate = startdate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public void setBudget(Integer budget) {
        this.budget = budget;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }
}
