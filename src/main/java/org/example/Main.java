package org.example;

import java.sql.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static Connection getConnection(){
        Connection conn = null;
        try{
            String url = "jdbc:mysql://localhost:3306/mydb";
            String user = "root";
            String password = "";
            conn = DriverManager.getConnection(url,user,password);
            if (conn != null) {
                System.out.println("Connected to Database");
            }
            }catch (Exception e){
            System.out.println("Not connected");
        }
        return  conn;
    }
    public static void insertStudent(){
        String insertURL = "insert into users(users,age) values(?,?)";
        try {Connection conn = getConnection();
        PreparedStatement ps = conn.prepareStatement(insertURL);
        ps.setString(1,"ram");
        ps.setInt(2,13);
        ps.executeUpdate();
            System.out.println("Data inserted successfully");
        }catch (Exception e){
            System.out.println("ERROR");}
    }

    public static void updateStudent(String name,int age,int id){
        String updateUrl = "update users set users = ?, age = ? where id = ?";
        try {
            Connection conn = getConnection();
            PreparedStatement ps = conn.prepareStatement(updateUrl);
            ps.setString(1,name);
            ps.setInt(2,age);
            ps.setInt(3,id);
            ps.executeUpdate();
            System.out.println("Inserted to database sucessfully");
        }catch (Exception e){
            System.out.println("Error"+e);

        }
    }

    public static void deleteStudent(int id ){
        String updateUrl = "delete from users where id = ?";
        try {
            Connection conn = getConnection();
            PreparedStatement ps = conn.prepareStatement(updateUrl);
            ps.setInt(1,id);
            ps.executeUpdate();
            System.out.println("Deleted Sucessfully");
        }catch (Exception e){
            System.out.println("Error"+e);

        }
    }

    public static void readStudent(int id){
        String selectUrl= "select * from users";
        try{
            Connection conn = getConnection();
            PreparedStatement ps = conn.prepareStatement(selectUrl);
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                System.out.println(rs.getInt("id")+ "|" +rs.getString("users")+ "|" +rs.getInt("age"));
            }
        } catch (Exception e) {
            System.out.println("Error"+e);
        }
    }


    public static void main(String[] args){
//        insertStudent();
        updateStudent("Shubharaj",21,1);
        updateStudent("undertaker",45,4);
        deleteStudent((1));
        readStudent(5);
    }
}