package in.learning.demoHibernate.dto;

import in.learning.demoHibernate.model.Address;

import jakarta.persistence.*;


import java.util.Set;

@Entity
@Table(name = "Students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "Student_name", nullable = false, length = 255)
    private String name;

    private Integer age;

    @Column(unique = true, nullable = false, length = 255)
    private String email;

    @ElementCollection
    @CollectionTable(name = "student_address", joinColumns = @JoinColumn(name = "student_id"))
    private Set<Address> CurrentAddress;

    @ElementCollection
    @CollectionTable(name = "student_skills", joinColumns = @JoinColumn(name = "student_id"))
    private Set<String> skills;

    public Student(Long id, String name, Integer age,
                   String email, Set<Address> currentAddress,
                   Set<String> skills) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.email = email;
        CurrentAddress = currentAddress;
        this.skills = skills;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Set<Address> getCurrentAddress() {
        return CurrentAddress;
    }

    public void setCurrentAddress(Set<Address> currentAddress) {
        CurrentAddress = currentAddress;
    }

    public Set<String> getSkills() {
        return skills;
    }

    public void setSkills(Set<String> skills) {
        this.skills = skills;
    }
}
