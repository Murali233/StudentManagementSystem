package dao;

import db.*;
import model.student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class studentDao implements StudentDaoInterface {
    public boolean insertStudent(student s) {
        boolean flag = false;
        try {
            Connection con = DBConnection.getConnection();
            String query = "insert into student_details(sname,clgname,city,percentage) value(?,?,?,?)";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, s.getName());
            pst.setString(2, s.getClgName());
            pst.setString(3, s.getCity());
            pst.setDouble(4, s.getPercentage());
            pst.executeUpdate();
            flag = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return flag;
    }

    public boolean deleteStudent(int roll) {
        boolean flag = false;
        try {
            Connection con = DBConnection.getConnection();
            String query = "delete from student_details where rollno=?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, roll);
            int rowsAffected = pst.executeUpdate();

            // Only set flag to true if at least one row was deleted
            if (rowsAffected > 0) {
                flag = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return flag;
    }

    public boolean updateStudent(int roll, String update, int ch, student s) {
        boolean flag = false;
        try {
            Connection con = DBConnection.getConnection();
            String query = "";

            // Build query based on choice
            switch (ch) {
                case 1:
                    query = "update student_details set sname=? where rollno=?";
                    break;
                case 2:
                    query = "update student_details set clgname=? where rollno=?";
                    break;
                default:
                    return false; // Invalid choice
            }

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, update);
            ps.setInt(2, roll);
            ps.executeUpdate();
            flag = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return flag;
    }

    public void showAllStudent() {
        try {
            Connection con = DBConnection.getConnection();
            String query = "select * from student_details";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            while (rs.next()) {
                System.out.println("Roll No: " + rs.getInt(1));
                System.out.println("Name: " + rs.getString(2));
                System.out.println("College Name: " + rs.getString(3));
                System.out.println("City: " + rs.getString(4));
                System.out.println("Percentage: " + rs.getDouble(5));
                System.out.println("-----------------------------------");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean showStudentById(int roll) {
        boolean flag = false;
        try {
            Connection con = DBConnection.getConnection();
            String query = "select * from student_details where rollno=" + roll;
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            while (rs.next()) {
                System.out.println("Roll No: " + rs.getInt(1));
                System.out.println("Name: " + rs.getString(2));
                System.out.println("College Name: " + rs.getString(3));
                System.out.println("City: " + rs.getString(4));
                System.out.println("Percentage: " + rs.getDouble(5));
                System.out.println("-----------------------------------");
            }
            flag = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return flag;
    }
}
