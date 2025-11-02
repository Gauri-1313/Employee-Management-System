package EmployeeManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;
import java.awt.event.*;

public class ViewEmployee extends JFrame implements ActionListener{
	
	JTable table;
	Choice cemployeeId;
	
	JButton search , print , update , back;
	
	ViewEmployee(){
		
		getContentPane().setBackground(Color.WHITE);
		setLayout(null);
		
		JLabel searchlbl = new JLabel("Search by Employee Id");
		searchlbl.setBounds(20 , 20 , 150,20);
		add(searchlbl);
		
		cemployeeId = new Choice();
		cemployeeId.setBounds(180 , 20 , 150, 20);
		add(cemployeeId);
		
		table = new JTable();
		
//		try {
//			Conn c =new Conn();
//			ResultSet rs = c.s.executeQuery("select * from employee");
//			if (rs == null) {
//		        System.out.println("ResultSet is NULL!");
//		    } else {
//		        System.out.println("Query executed successfully!");
//		        table.setModel(DbUtils.resultSetToTableModel(rs));
//		    }
//			//table.setModel(DbUtils.resultSetToTableModel(rs));
//			rs = c.s.executeQuery("select * from employee");
//			while(rs.next()) {
//				cemployeeId.add(rs.getString("empId"));
//			}
//			
//	
//		}catch(Exception e) {
//			e.printStackTrace();
//		}
		try {
		    Conn c = new Conn();
		    ResultSet rs = c.s.executeQuery("select * from employee");
		    table.setModel(DbUtils.resultSetToTableModel(rs));

		    // Move cursor back to beginning or re-execute only for IDs
		    rs = c.s.executeQuery("select empId from employee");
		    while (rs.next()) {
		        cemployeeId.add(rs.getString("empId"));
		    }

		} catch (Exception e) {
		    e.printStackTrace();
		}
		
		JScrollPane jsp = new JScrollPane(table);
		jsp.setBounds(0,100,900,600);
		add(jsp);
		
		search = new JButton("search");
		search.setBounds(20,70,80,20);
		search.addActionListener(this);
		add(search);
		
		print = new JButton("Print");
		print.setBounds(120,70,80,20);
		print.addActionListener(this);
		add(print);
		
		update = new JButton("Update");
		update.setBounds(220,70,80,20);
		update.addActionListener(this);
		add(update);
		
		back = new JButton("Back");
		back.setBounds(320,70,80,20);
		back.addActionListener(this);
		add(back);
		
		setSize(900,700);
		setLocation(300,100);
		setVisible(true);
	}
	public void actionPerformed(ActionEvent ae) {
		if(ae.getSource() == search) {
			String query = "select * from employee  where empId = '"+cemployeeId.getSelectedItem()+"'";
			try {
				Conn c = new Conn();
				ResultSet rs = c.s.executeQuery(query);
				table.setModel(DbUtils.resultSetToTableModel(rs));
			}catch(Exception e) {
				e.printStackTrace();
			}
		}else if(ae.getSource() == print) {
			try {
				table.print();
			}catch(Exception e) {
				e.printStackTrace();
			}
		}else if(ae.getSource() == update) {
			setVisible(false);
			new UpdateEmp(cemployeeId.getSelectedItem());
		}else {
			setVisible(false);
			new Home();
		}
	}
	
	
	public static void main(String args[]) {
		new ViewEmployee();
	}
}
//package EmployeeManagementSystem;
//
//import javax.swing.*;
//import java.awt.*;
//import java.sql.*;
//import net.proteanit.sql.DbUtils;
//import java.awt.event.*;
//
//public class ViewEmployee extends JFrame implements ActionListener {
//
//    JTable table;
//    Choice cemployeeId;
//    JButton search, print, update, back;
//
//    ViewEmployee() {
//
//        // Frame setup
//        setTitle("View Employee");
//        getContentPane().setBackground(Color.WHITE);
//        setLayout(null);
//        setSize(950, 700);
//        setLocation(300, 100);
//
//        // Search label
//        JLabel searchlbl = new JLabel("Search by Employee ID");
//        searchlbl.setBounds(20, 20, 180, 25);
//        add(searchlbl);
//
//        // Employee ID dropdown
//        cemployeeId = new Choice();
//        cemployeeId.setBounds(200, 20, 150, 25);
//        add(cemployeeId);
//
//        // Buttons
//        search = new JButton("Search");
//        search.setBounds(370, 20, 100, 25);
//        search.addActionListener(this);
//        add(search);
//
//        print = new JButton("Print");
//        print.setBounds(490, 20, 100, 25);
//        print.addActionListener(this);
//        add(print);
//
//        update = new JButton("Update");
//        update.setBounds(610, 20, 100, 25);
//        update.addActionListener(this);
//        add(update);
//
//        back = new JButton("Back");
//        back.setBounds(730, 20, 100, 25);
//        back.addActionListener(this);
//        add(back);
//
//        // JTable
//        table = new JTable();
//        JScrollPane jsp = new JScrollPane(table);
//        jsp.setBounds(0, 100, 900, 600);
//        add(jsp);
//
//        // Load employee IDs and table
//        loadEmployees();
//
//        setVisible(true);
//    }
//
//    private void loadEmployees() {
//        try {
//            Conn c = new Conn();
//            ResultSet rs = c.s.executeQuery("SELECT * FROM employee");
//
//            // Fill dropdown
//            while (rs.next()) {
//                cemployeeId.add(rs.getString("empId"));
//            }
//
//            // Reload ResultSet for table
//            rs = c.s.executeQuery("SELECT * FROM employee");
//            table.setModel(DbUtils.resultSetToTableModel(rs));
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent ae) {
//        if (ae.getSource() == search) {
//            try {
//                Conn c = new Conn();
//                String query = "SELECT * FROM employee WHERE empId='" + cemployeeId.getSelectedItem() + "'";
//                ResultSet rs = c.s.executeQuery(query);
//                table.setModel(DbUtils.resultSetToTableModel(rs));
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//        } else if (ae.getSource() == print) {
//            try {
//                table.print();
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//        } else if (ae.getSource() == update) {
//            setVisible(false);
//            new UpdateEmp(cemployeeId.getSelectedItem());
//        } else if (ae.getSource() == back) {
//            setVisible(false);
//            new Home();
//        }
//    }
//
//    public static void main(String[] args) {
//        new ViewEmployee();
//    }
//}
