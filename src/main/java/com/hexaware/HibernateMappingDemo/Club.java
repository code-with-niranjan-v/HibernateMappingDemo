package com.hexaware.HibernateMappingDemo;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Club {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String clubName;

    @ManyToMany
    private List<Student> students;

	@Override
	public String toString() {
		return "Club [id=" + id + ", clubName=" + clubName + "]";
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getClubName() {
		return clubName;
	}

	public void setClubName(String clubName) {
		this.clubName = clubName;
	}

	public List<Student> getStudents() {
		return students;
	}

	public void setStudents(List<Student> students) {
		this.students = students;
	}

	public Club(int id, String clubName, List<Student> students) {
		super();
		this.id = id;
		this.clubName = clubName;
		this.students = students;
	}

	public Club() {
		super();
		
	}
    
    
}
