package com.example.student.main.skeleton;

import com.example.student.main.user.User;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;


@Entity
@Table(name = "students")
public class Students {
	
	@OneToOne
	@JoinColumn(name = "user_id")
	private User user;

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	//@JsonProperty(access = JsonProperty.Access.READ_ONLY)
	private Integer id;
	
	@NotBlank(message = "Name cannot be empty")
	private String name;
	
    @Min(value = 1, message = "Age must be greater than 0")
	private int age;
	
	public Students() {
    }

	public Students(Integer id, String name, int age, boolean present) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	@Override
	public String toString() {
		return "Students [id=" + id + ", name=" + name + ", age=" + age + "]";
	}

}
