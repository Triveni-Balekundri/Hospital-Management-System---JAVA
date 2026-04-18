/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package HospitalManagementSystem;

import static java.lang.System.exit;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

/**
 *
 * @author balek
 */
public class HospitalSystem {
    private static final String url="jdbc:mysql://localhost:3306/hospital";
    private static final String username = "root";
    private static final String passw ="root";
    
    public static void main(String[] args) {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            
        }catch(ClassNotFoundException e)
        {
            e.printStackTrace();
        }
        Scanner sc = new Scanner(System.in);
        try{
            
            Connection con = DriverManager.getConnection(url,username,passw);
            Patient patient = new Patient(con,sc);
            Doctor dr = new Doctor(con);
            
            while(true)
            {
                System.out.println("HOSPITAL MANAGEMENT SYSTEM");
                System.out.println("1. Add patient");
                System.out.println("2. View patient");
                System.out.println("3. View doctors");
                System.out.println("4. book Appointments");
                System.out.println("5. Exit");
                System.out.println("Enter your choice: ");
                int choice = sc.nextInt();
                
                switch(choice)
                {
                    case 1:
                        patient.addPatient();
                        break;
                    case 2:
                        patient.viewPatient();
                        break;
                    case 3:
                        dr.viewDoctors();
                        break;
                    case 4:
//                        appointments
                        bookAppointments(con,sc,patient,dr);
                        break;
                                case 5:
                                    exit(0);
                                default:
                                    System.out.println("Enter valid choice");
                                    break;
                             
                }

                                
            }
        }catch(SQLException e)
        {
            e.printStackTrace();
        }
    }
    public static void bookAppointments(Connection con,Scanner sc,Patient patient,Doctor dr){
        
                    

            System.out.println("Enter Patient id: ");
            int patientid = sc.nextInt();
            System.out.println("Enter doctors id: ");
            int did = sc.nextInt();
            System.out.println("Enter appointments date (YYYY-MM-DD) : ");
            String date = sc.next();
            
            
//            check for id 
            if(patient.getPatientById(patientid) && dr.getDoctorById(did))
            {
//                insert the details for appointments
                  if(checkDoctorAvailability(con,did,date))
                  {
                        String adate = "insert into appointments(p_id,d_id,appointment_date) values(?,?,?)";

                        try{
                            PreparedStatement ps = con.prepareStatement(adate);
                            ps.setInt(1,patientid);
                            ps.setInt(2, did);
                            ps.setString(3,date);
                            
                            int rowsUpdated = ps.executeUpdate();
                            if(rowsUpdated>0)
                            {
                                System.out.println("Appointment booked");
                            }
                            else{
                                System.out.println("Appointment failed ");
                            }
                            
                        }catch(SQLException e){
                            e.printStackTrace();
                            
                        }
                  }
                  else{
                      System.out.println("Doctor not avaiable on this date");
                  }
            }else{
                System.out.println("Either doctor or patient doesnt exist !");
            }
    }
    
    public static boolean checkDoctorAvailability(Connection con,int did, String date)
    {
        String query = "select count(*) from appointments where d_id=? and appointment_date=?";
        try{
                            PreparedStatement ps = con.prepareStatement(query);
//                            setting placeholder for ?
                            ps.setInt(1, did);
                            ps.setString(2,date);
                            
                            ResultSet rs = ps.executeQuery();
                            
                           
                            if(rs.next())
                            {
                                
//                                check total rows affected
                                
                                int count = rs.getInt(1);
                                if(count==0)
                                {
                                    return true;
                                }else{
                                    return false;
                                }
                            }
                            else{
                                System.out.println("Appointment failed ");
                            }
                            
                        }catch(SQLException e){
                            e.printStackTrace();
                            
                        }
        return false;
    }   
    
}
