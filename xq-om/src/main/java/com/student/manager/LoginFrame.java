package com.student.manager;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import javax.swing.JOptionPane;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class LoginFrame extends JFrame {
	private JTextField textUsername;
	private JTextField passwordField;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					LoginFrame frame = new LoginFrame();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public LoginFrame() {
		getContentPane().setFont(new Font("宋体", Font.BOLD, 24));
		setTitle(" \u5B66\u751F\u4FE1\u606F\u7BA1\u7406\u7CFB\u7EDF\u767B\u5F55");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 500, 350);
		getContentPane().setLayout(null);
		getContentPane().setLayout(null);
		getContentPane().setLayout(null);
		
		JLabel lblL = new JLabel("\u5B66\u751F\u4FE1\u606F\u7BA1\u7406\u7CFB\u7EDF");
		lblL.setBounds(180, 13, 150, 18);
		getContentPane().add(lblL);
		
		JLabel label = new JLabel("\u7528\u6237\u540D\uFF1A");
		label.setBounds(88, 65, 72, 21);
		getContentPane().add(label);
		
		textUsername = new JTextField();
		textUsername.setBounds(199, 63, 131, 24);
		getContentPane().add(textUsername);
		textUsername.setColumns(10);
		
		JLabel label_1 = new JLabel("\u5BC6\u7801\uFF1A");
		label_1.setBounds(104, 99, 72, 18);
		getContentPane().add(label_1);
		
		passwordField = new JTextField();
		passwordField.setBounds(199, 96, 131, 24);
		getContentPane().add(passwordField);
		passwordField.setColumns(10);
		
		JButton btnLogin = new JButton("\u767B\u5F55");
		btnLogin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				String username = textUsername.getText();
				String password = passwordField.getText();

				if ("admin".equals(username) && "123456".equals(password)) {
				    JOptionPane.showMessageDialog(null, "登录成功");

				    MainFrame mainFrame = new MainFrame();
				    mainFrame.setVisible(true);

				    dispose();
				} else {
				    JOptionPane.showMessageDialog(null, "用户名或密码错误");
				}
			}
		});
		btnLogin.setBounds(85, 165, 113, 27);
		getContentPane().add(btnLogin);
		
		JButton btnExit = new JButton("\u9000\u51FA");
		btnExit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				System.exit(0);
			}
		});
		btnExit.setBounds(273, 165, 113, 27);
		getContentPane().add(btnExit);
	}
}
