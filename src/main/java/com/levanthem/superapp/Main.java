package com.levanthem.superapp;

import com.levanthem.superapp.entity.Lecture;
import com.levanthem.superapp.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.criteria.From;
import jakarta.persistence.criteria.Selection;

import java.sql.SQLOutput;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    private static EntityManagerFactory emf = Persistence.createEntityManagerFactory("com.levanthem.superapp.eclipseLink-PU");

    public static void main(String[] args) {
//        insertLecture();
//        searchLecture();
        getAllLectures();
//        insertStudents(); //tạo bảng, chèn data qua OOP, CODE FIRST
        getAllStudents();  //select * from style OOP, CODE FIRST
//        removeById();
//        updateById();
//        findById();
    }

    public static void updateById() {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Lecture x = em.find(Lecture.class,5);  // gia tri pk muon tim
        Student y = em.find(Student.class, "SE3");
//        em.remove(x);
//        em.remove(y);
        x.setSalary(25_000_000);
        y.setGpa(9.2);
        em.getTransaction().commit();
        System.out.println("Update successully");
//        System.out.println("Student info: " + y);

    }
    public static void removeById() {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Lecture x = em.find(Lecture.class,1);  // gia tri pk muon tim
        Student y = em.find(Student.class, "SE2");
        em.remove(x);
        em.remove(y);
        em.getTransaction().commit();
        System.out.println("Delete successully");
//        System.out.println("Student info: " + y);

    }
    public static void findById() {
        EntityManager em = emf.createEntityManager();

        Lecture x = em.find(Lecture.class,5);  // gia tri pk muon tim
        Student y = em.find(Student.class, "SE3");
        System.out.println("Lecture info: " + x);
        System.out.println("Student info: " + y);
        emf.close();
        }


    public static void insertLecture(){
        Lecture an = new Lecture("AN NGUYỄN", 1990, 20_000_000);
        Lecture binh = new Lecture("BÌNH LÊ", 1991, 21_000_000);
        EntityManager em = emf.createEntityManager();
        // hoac tat ca hoac ko gì ca.
        em.getTransaction().begin();
        em.persist(an);
        em.persist(binh);
        em.getTransaction().commit();
        em.close();
    }
    // jpql : java persistan query language
    //From Lecture
            // Select lec from Lecture lec   Tu db lay 1 dong new len bo nho RAM xong select object trene RAM do )
    public static void searchLecture(){
        EntityManager em = emf.createEntityManager();
        List<Lecture> result = em.createQuery("SELECT x FROM Lecture x WHERE x.salary = :pSalary", Lecture.class).setParameter("pSalary", 21000000).getResultList();
        System.out.println("Search Result is");
        for (Lecture x : result) {
            System.out.println(x); //gọi thầm tên em toString() của Lecture
        }
    }
    public static void getAllLectures() {
        EntityManager em = emf.createEntityManager();
//        List<Lecture> result = em.createQuery("FROM Lecture", Lecture.class).getResultList();
        List<Lecture> result = em.createQuery("SELECT x FROM Lecture x ", Lecture.class).getResultList();

        System.out.println("The list of students " + result.size() + " Lectures");

        for (Lecture x : result) {
            System.out.println(x); //gọi thầm tên em toString() của Lecture
        }
        //dùng biểu thức Lambda để in cx đc
        System.out.println("The list of lecture printed by lambda expression");
        result.forEach(x->
        {
            System.out.println(x);
//            System.out.println("the list of number from 1 to 100");
//            for (int i = 1; i <= 100; i++){
//                System.out.print(i + " ");
//            }

        });
        em.close();
//        emf.close();
    }

    //SPRING DATA, SPRING JPA

    //INSERT/TẠO MỚI SV...

    public static void insertStudents() {
//        EntityManagerFactory emf = Persistence.createEntityManagerFactory("com.giaolang.superapp-PU"); //gửi thông số cấu hình Server, nhà thầu JPA: Hibernate, nhà thầu JDBC cho JPA class lo để tạo kết nối tới CSDL cụ thể SQL Server
        EntityManager em = emf.createEntityManager();
        //tạo ra 1 object dùng để quản lí các entity class ~ map ngang sang table. Class Student chịu sự quản lí của em/EntityManager
        //em/EntityManager sẽ lo CRUD trên 1 table nào đó!
        //qua mấy hàm huyền thoại: persit() find() merge() remove()
        //TOÀN CHƠI OBJECT, ĐẰNG SAU LÀ TABLE BỊ ẢNH HƯỞNG - TỰ SINH SQL NGẦM, VÀ NÓ CHO MÌNH THẤY CÂU SQL NÀY LUÔN KHI MÌNH CHẤM CÁC HÀM Ở TRÊN .persit() .find() .merge() .remove()
        //chuẩn bị data Student - object nhen - OOP nhen
        Student an = new Student("SE10", "AN NGUYỄN", 2004, 8.6);
        Student binh = new Student("SE2", "BÌNH LÊ", 2004, 8.7);
        Student cuong = new Student("SE3", "CƯỜNG VÕ", 2004, 8.8);

        //gọi sếp EntityManage giúp CRUD
        em.getTransaction().begin(); //BẮT BUỘC PHẢI CÓ TRANSACTION KHI CÓ SỰ THAY ĐỔI TRONG DB
        em.persist(an);      //CREATE TABLE DIỄN RA NGẦM
        em.persist(binh);    //GỌI LÀ CODE FIRST, CODE RA TABLE
        em.persist(cuong);   //                   CODE RA DATA
                             //INSERT INTO STUDENT VALUES
        em.getTransaction().commit();  //HOẶC CẢ 3 INSERT THÀNH CÔNG, HOẶC CHƯA BẠN NÀO ĐC INSERT
        //SELECT KO CẦN, VÌ KO THAY ĐỔI TRẠNG THÁI TABLE 
        em.close();  //sa thải ông sếp vì đã xong
        //emf.close(); //ngắt kết nối csdl vì đã xong
    }

    //SELECT * ĐỂ LẤY HẾT DATA...
    public static void getAllStudents() {

        EntityManager em = Main.emf.createEntityManager();
//        List<Student> result = em.createQuery("FROM Student", Student.class).getResultList();  //HẬU TRƯỜNG LÀ SELECT * FROM STUDENT SQL TRUYỀN THỐNG - SẼ IN XEM NẾU KHAI BÁO CẤU HÌNH TRONG FILE .XML
        List<Student> result = em.createQuery("SELECT x FROM Student x", Student.class).getResultList();  //HẬU TRƯỜNG LÀ SELECT * FROM STUDENT SQL TRUYỀN THỐNG - SẼ IN XEM NẾU KHAI BÁO CẤU HÌNH TRONG FILE .XML

        //QUERY NÀY CÚ PHÁP GẦN GIỐNG SQL, NHƯNG THEO STYLE OOP, CÓ OBJECT VÀ DẤU CHẤM, GỌI LÀ JPQL, HQL

        System.out.println("The list of students (3 records)");
        for (Student x : result) {
            System.out.println(x); //gọi thầm tên em toString() của Student
        }
        //dùng biểu thức Lambda để in cx đc

        em.close();
        emf.close();
    }
}