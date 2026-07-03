package com.student.manager;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.net.Socket;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JTextArea;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class ChatClientFrame extends JFrame {
	private JTextArea textArea;
	private Socket socket;
	private DataInputStream dis;
	private DataOutputStream dos;
	private JPanel contentPane;
	private JTextField textMessage;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ChatClientFrame frame = new ChatClientFrame();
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
	public ChatClientFrame() {
		setTitle("Client");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		textMessage = new JTextField();
		textMessage.setBounds(43, 23, 191, 24);
		contentPane.add(textMessage);
		textMessage.setColumns(10);
		
		JButton btnSend = new JButton("\u53D1\u9001");
		btnSend.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				sendMessage();
			}
		});
		btnSend.setBounds(282, 22, 113, 27);
		contentPane.add(btnSend);
		
		JButton btnReceive = new JButton("\u63A5\u6536");
		btnReceive.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				receiveMessage();
			}
		});
		btnReceive.setBounds(282, 62, 113, 27);
		contentPane.add(btnReceive);
		
		textArea = new JTextArea();
		textArea.setBounds(46, 126, 336, 101);
		contentPane.add(textArea);
		
		initClient();
	}
	private void initClient() {
	    new Thread(new Runnable() {
	        public void run() {
	            try {
	                socket = new Socket("127.0.0.1", 8888);
	                textArea.append("连接服务器成功\n");

	                dis = new DataInputStream(socket.getInputStream());
	                dos = new DataOutputStream(socket.getOutputStream());
	            } catch (Exception e) {
	                e.printStackTrace();
	                textArea.append("连接服务器失败，请先启动Server\n");
	            }
	        }
	    }).start();
	}
	private void sendMessage() {
	    try {
	    	if (dos == null) {
	    		textArea.append("尚未连接服务器，不能发送消息\n");
	    		return;
	    	}
	    	
	        String msg = textMessage.getText();

	        if (msg.equals("")) {
	            return;
	        }

	        dos.writeUTF(msg);
	        dos.flush();

	        textArea.append("Client: " + msg + "\n");
	        textMessage.setText("");
	    } catch (Exception e) {
	        e.printStackTrace();
	        textArea.append("消息发送失败\n");
	    }
	}
	private void receiveMessage() {
	    try {
	    	if (dis == null) {
	    		textArea.append("尚未连接服务器，不能接收消息\n");
	    		return;
	    	}
	    	
	        String msg = dis.readUTF();
	        textArea.append("Server: " + msg + "\n");
	    } catch (Exception e) {
	        e.printStackTrace();
	        textArea.append("消息接收失败\n");
	    }
	}
}


