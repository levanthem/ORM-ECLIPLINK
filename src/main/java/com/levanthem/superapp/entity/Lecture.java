package com.levanthem.superapp.entity;

// test github update
import jakarta.persistence.*;

@Entity
@Table(name= "Lecture") // ten table co the khac ten class phai them @table name =
public class Lecture {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // tự generate key
    @Column(name = "Id")
    private int id;
    @Column(name = "Name", columnDefinition = "NVARCHAR(50)", nullable = false)
    private String name;
    @Column(name= "Yob", nullable = false)
    private int yob;
    @Column(name =  "Salary")
    private double salary;

    public Lecture() {
    }

    public Lecture(String name, int yob, double salary) {
        this.name = name;
        this.yob = yob;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getYob() {
        return yob;
    }

    public void setYob(int yob) {
        this.yob = yob;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Lecture{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", yob=" + yob +
                ", salary=" + salary +
                '}';
    }
}
