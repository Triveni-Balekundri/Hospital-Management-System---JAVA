/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package HospitalManagementSystem;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;
/**
 *
 * @author balek
 */



public class Patient {

//    Connection object
    private Connection con;
    
    private Scanner scanner;
    
    public Patient(Connection con,Scanner scanner)
    {
        this.con = con;
        this.scanner=scanner;
    }
    
    public void addPatient()
    {
        
        scanner.nextLine(); // clear leftover newline
        System.out.println("Enter patient name: ");
        String name = scanner.nextLine();
        System.out.println("Enter patient age: ");
        int age = scanner.nextInt();
        System.out.print("Enter patient gender: ");
        String gender = scanner.next();
        System.out.println("Enter patient's Phone no: ");
        int phone_no = (int) scanner.nextLong();
        
        try{
            String query = "insert into patients(name,age,gender,phone_no) values(?,?,?,?)";
            PreparedStatement preparedStatement = con.prepareStatement(query);
            preparedStatement.setString(1,name);
            preparedStatement.setInt(2,age);
            preparedStatement.setString(3,gender);
            preparedStatement.setInt(4,phone_no);

            
            
            int updatedrows = preparedStatement.executeUpdate();
            
            if(updatedrows>0)
            {
                System.out.println("Patient Added Successfully");
            }
            else{
                System.out.println("Failed to add patient !");
            }
            

    
            
        }catch(SQLException e)
        {
            e.printStackTrace();
        }
        
    }
    
    
    public void viewPatient(){
        

        
        try{
            
            String query = "select * from patients";
            PreparedStatement ps = con.prepareStatement(query);
            
            ResultSet res = ps.executeQuery();
            System.out.println("Patients: ");
            System.out.println("+------------+------------------+-------------+---------+-----------------+");
            System.out.println("| Patient Id | Patient Name     | Age         | Gender  | Phone number    |");
            System.out.println("+------------+------------------+-------------+---------+-----------------+");
            
            while(res.next())
            {
                int id = res.getInt("id");
                String name = res.getString("name");
                int age = res.getInt("age");
                String gender = res.getString("gender");
                int phno = res.getInt("phone_no");

                System.out.printf("|%-12s|%-18s|%-13s|%-9s|%-17s|%n",id,name,age,gender,phno);  
                System.out.println("+------------+------------------+-------------+---------+-----------------+");
                
            }
            
        }catch(SQLException e)
        {
            e.printStackTrace();
        }
    }
    
//    check patient
    public boolean getPatientById(int id)
    {
        String query = "select * from patients where id = ?";
        
        try{
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);
            
            ResultSet rs = ps.executeQuery();
            
            if(rs.next())
            {
                return true;
            }else{
                return false;
            }
            
        }catch(SQLException e)
        {
            e.printStackTrace();
        }
        
        return false;
    }
    
    
        
}
