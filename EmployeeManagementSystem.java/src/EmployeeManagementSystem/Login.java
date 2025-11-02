package EmployeeManagementSystem;

import java.awt.Color;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class Login  extends JFrame implements ActionListener{
	
	JButton login;
	JTextField tusername ;
	JPasswordField tpassword ;
	
	
	Login(){
		
		getContentPane().setBackground(Color.white);
		setLayout(null);
		
		JLabel username = new JLabel("Username");
		username.setBounds(40,20,100,30);
		add(username);
		
		tusername = new JTextField();
		tusername.setBounds(150,20,150,30);
		add(tusername);
		
		
		JLabel password = new JLabel("Password");
		password.setBounds(40,70,100,30);
		add(password);
		
		tpassword = new JPasswordField();
		tpassword.setBounds(150,70,150,30);
		add(tpassword);
		
		login = new JButton("LOGIN");
		login.setBounds(150 , 140, 150 , 30);
		login.setBackground(Color.black);
		login.setForeground(Color.WHITE);
		login.addActionListener(this);
		add(login);
		

		ImageIcon i1 = new ImageIcon(getClass().getResource("/icons/second.jpg"));
		Image i2 = i1.getImage().getScaledInstance(200 , 200 ,  Image.SCALE_DEFAULT);
		ImageIcon i3 = new ImageIcon(i2);
		JLabel image = new JLabel(i3);
		image.setBounds(350 , 0 ,200,200);
		add(image);
		
		setSize(600,300);
		setLocation(450, 200);
		setVisible(true);
			
	}
	public void actionPerformed(ActionEvent ae) {
	
		if(ae.getSource() == login) {
			Conn c = new Conn();
			String username = tusername.getText();
			String password = tpassword.getText();
			
			String query = "select * from loginpage where username = '" +username+"' and password = '"+password+"'";
			
			
		try {
			ResultSet rs = c.s.executeQuery(query);

			if(rs.next()) {
				JOptionPane.showMessageDialog(null, "Login Successful!");
				setVisible(false);
				new Home();
			}else {
				JOptionPane.showMessageDialog(null, "Invalid Username or Password");
				setVisible(false);
			}
			
		}catch(Exception e ) {
			e.printStackTrace();
		}
		}
	}
	
	public static void main(String args[]) {
		new Login();
	}
}
