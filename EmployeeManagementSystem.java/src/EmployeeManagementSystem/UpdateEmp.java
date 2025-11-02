package EmployeeManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class UpdateEmp extends JFrame implements ActionListener {
    
    JTextField tname, tfname, tfsalary, tfaddress, tfphone, tfemail,tfeduc, tfdesi, tfaadhar;
    JLabel tfempid;
    
    JButton add, back;
    String empId;
    
    UpdateEmp(String EmpId) {
    	this.empId = empId;
        initUI();
    }

    private void initUI() {
        getContentPane().setBackground(Color.white);
        setLayout(null);
        
        JLabel heading = new JLabel("Update Employee Details");
        heading.setBounds(320, 30, 500, 50);
        heading.setFont(new Font("SAN_SERIF", Font.BOLD, 25));
        add(heading);
        
        JLabel name = new JLabel("Name :");
        name.setBounds(50, 150, 500, 30);
        name.setFont(new Font("serif", Font.PLAIN, 20));
        add(name);
        
        tname = new JTextField();
        tname.setBounds(200, 150, 150, 30);
        add(tname);
        
        JLabel fname = new JLabel("Father's Name :");
        fname.setBounds(400, 150, 500, 30);
        fname.setFont(new Font("serif", Font.PLAIN, 20));
        add(fname);
        
        tfname = new JTextField();
        tfname.setBounds(600, 150, 150, 30);
        add(tfname);
        
        JLabel fdob = new JLabel("Date Of Birth :");
        fdob.setBounds(50, 200, 150, 30);
        fdob.setFont(new Font("serif", Font.PLAIN, 20));
        add(fdob);
        
        JLabel lbldob = new JLabel();
        lbldob.setBounds(200 , 200 ,150,20);
        add(lbldob);
        
        JLabel fsalary = new JLabel("Salary :");
        fsalary.setBounds(400, 200, 150, 30);
        fsalary.setFont(new Font("serif", Font.PLAIN, 20));
        add(fsalary);
        
        tfsalary = new JTextField();
        tfsalary.setBounds(600, 200, 150, 30);
        add(tfsalary);
        
        JLabel faddress = new JLabel("Address :");
        faddress.setBounds(50, 250, 150, 30);
        faddress.setFont(new Font("serif", Font.PLAIN, 20));
        add(faddress);
        
        tfaddress = new JTextField();
        tfaddress.setBounds(200, 250, 150, 30);
        add(tfaddress);
        
        JLabel fphone = new JLabel("Phone :");
        fphone.setBounds(400, 250, 150, 30);
        fphone.setFont(new Font("serif", Font.PLAIN, 20));
        add(fphone);
        
        tfphone = new JTextField();
        tfphone.setBounds(600, 250, 150, 30);
        add(tfphone);
        
        JLabel femail = new JLabel("Email :");
        femail.setBounds(50, 300, 150, 30);
        femail.setFont(new Font("serif", Font.PLAIN, 20));
        add(femail);
        
        tfemail = new JTextField();
        tfemail.setBounds(200, 300, 150, 30);
        add(tfemail);
        
        JLabel feduc = new JLabel("Highest Education :");
        feduc.setBounds(400, 300, 180, 30);
        feduc.setFont(new Font("serif", Font.PLAIN, 20));
        add(feduc);
        
        
        tfeduc = new JTextField();
        tfeduc.setBounds(600, 300, 150, 30);
        tfeduc.setBackground(Color.white);
        add(tfeduc);
        
        JLabel fdesi = new JLabel("Designation :");
        fdesi.setBounds(50, 350, 150, 30);
        fdesi.setFont(new Font("serif", Font.PLAIN, 20));
        add(fdesi);
        
        tfdesi = new JTextField();
        tfdesi.setBounds(200, 350, 150, 30);
        add(tfdesi);
        
        JLabel faadhar = new JLabel("Aadhar No :");
        faadhar.setBounds(400, 350, 150, 30);
        faadhar.setFont(new Font("serif", Font.PLAIN, 20));
        add(faadhar);
        
        JLabel tfaadhar = new JLabel();
        tfaadhar.setBounds(600, 350, 150, 30);
        add(tfaadhar);
        
        JLabel lblempid = new JLabel("Employee ID :");
        lblempid.setBounds(50, 400, 150, 30);
        lblempid.setFont(new Font("serif", Font.PLAIN, 20));
        add(lblempid);
        
        // ✅ Properly assign to class variable (not local)
        tfempid = new JLabel();
        tfempid.setBounds(200, 400, 150, 30);
        tfempid.setFont(new Font("serif", Font.PLAIN, 20));
        add(tfempid);
        
        try {
        	Conn c =new Conn();
        	String query = "select * from employee where empId = '"+empId+"'";
        	ResultSet rs = c.s.executeQuery(query);
        	while(rs.next()) {
        		name.setText(rs.getString("name"));
        		tfname.setText(rs.getString("fname"));
        		lbldob.setText(rs.getString("dob"));
        		tfaddress.setText(rs.getString("address"));
        		tfsalary.setText(rs.getString("salary"));
        		tfphone.setText(rs.getString("phone"));
        		tfemail.setText(rs.getString("email"));
        		tfeduc.setText(rs.getString("educ"));
        		faadhar.setText(rs.getString("aadhar"));
        		tfdesi.setText(rs.getString("designation"));
        		tfempid.setText(rs.getString("empId"));
        		
        	}
        }catch(Exception e) {
        	e.printStackTrace();
        }
        
        add = new JButton("Update Details");
        add.setBounds(250, 550, 150, 40);
        add.setBackground(Color.black);
        add.setForeground(Color.white);
        add.addActionListener(this);
        add(add);
        
        back = new JButton("Back");
        back.setBounds(450, 550, 150, 40);
        back.setBackground(Color.black);
        back.setForeground(Color.white);
        back.addActionListener(this);
        add(back);
        
        setSize(900, 700);
        setLocation(300, 50);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == add) {
            String name = tname.getText();
            String fname = tfname.getText();
            String salary = tfsalary.getText();
            String address = tfaddress.getText();
            String phone = tfphone.getText();
            String email = tfemail.getText();
            String eduction = tfeduc.getText();
            String designation = tfdesi.getText();
            String aadhar = tfaadhar.getText();
            String empId = tfempid.getText();
            
            try {
                Conn conn = new Conn();
                String query = "Update employee set fname '" + fname + "', salary ='" + salary + "',address = '" + address + "',phone ='" + phone + "',email = '" + email + "',education ='" + designation + "',aadhar ='" + aadhar + "',designation='" +designation+ "' , "+ empId + "')";
                conn.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Details updated successfully!");
                setVisible(false);
                new Home();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == back) {
            setVisible(false);
            new Home();
        }
    }

    public static void main(String args[]) {
        new UpdateEmp("");
    }
}


