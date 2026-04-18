/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package HospitalManagementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
//import java.util.Scanner;

/**
 *
 * @author balek
 */
public class Doctor {
    private Connection con;
    
//    private Scanner scanner;
    
    public Doctor(Connection con)
    {
        this.con = con;
    }
     
    public void viewDoctors(){
        
        try{
            
            String query = "select * from doctors";
            PreparedStatement ps = con.prepareStatement(query);
            
            ResultSet res = ps.executeQuery();
            System.out.println("DOCTORS: ");
            System.out.println("+------+------------------+-----------------+");
            System.out.println("|  Id  |  Doctor Name     |  Specialization |");
            System.out.println("+------+------------------+-----------------+");
            
            while(res.next())
            {
                int id = res.getInt("id");
                String name = res.getString("name");
//                int age = res.getInt("age");
                String field = res.getString("field");
//                int phno = res.getInt("phone_no");

                System.out.printf("|%-6s|%-18s|%-17s|%n",id,name,field);  
                System.out.println("+------+------------------+-----------------+");
                
            }
            
        }catch(SQLException e)
        {
            e.printStackTrace();
        }
    }
    
//    check patient
    public boolean getDoctorById(int id)
    {
        String query = "select * from doctors where id = ?";
        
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
