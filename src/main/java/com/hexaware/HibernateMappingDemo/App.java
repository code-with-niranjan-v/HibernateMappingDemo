package com.hexaware.HibernateMappingDemo;

import java.util.Arrays;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Student.class)
                .addAnnotatedClass(Address.class)
                .addAnnotatedClass(Course.class)
                .addAnnotatedClass(Club.class)
                .buildSessionFactory();
    	
    	 Session session = factory.openSession();
         Transaction tx = session.beginTransaction();

      
         Course course = new Course();
         course.setCourseName("Computer Science");

     
         Club club1 = new Club();
         club1.setClubName("Coding Club");

         Club club2 = new Club();
         club2.setClubName("Robotics Club");

        
         Address address = new Address();
         address.setCity("Chennai");
         address.setState("Tamil Nadu");

         
         Student student = new Student();
         student.setName("Niranjan");
         student.setAddress(address);
         student.setCourse(course);
         student.setClubs(Arrays.asList(club1, club2));

         Address a2 = new Address();
         a2.setCity("Coimbatore");
         a2.setState("Tamil Nadu");

         Student s2 = new Student();
         s2.setName("Arun");
         s2.setAddress(a2);
         
         
         session.save(course);
         session.save(club1);
         session.save(club2);
         session.save(student); 
         session.save(s2);

         tx.commit();
         session.close();

         System.out.println("Data Inserted!");
         
         Session session2 = factory.openSession();
         Transaction tx2 = session2.beginTransaction();
         List<Student> students = session2.createQuery("from Student",Student.class).list();
         System.out.println(students);
//         Student s3 = session2.find(Student.class,2);
//         session2.delete(s3);
//         tx2.commit();
    }
}
