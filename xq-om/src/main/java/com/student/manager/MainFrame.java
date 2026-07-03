package com.student.manager;
import java.util.List;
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
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
public class MainFrame extends JFrame {

	private JPanel contentPane;
	private JTextField textStudentNo;
	private JTextField textName;
	private JTextField textAge;
	private JTextField textMajor;
	private JTextField textPhone;
	private JTextField textGender;
	private JTable table;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MainFrame frame = new MainFrame();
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
	private void initTable() {
	    DefaultTableModel model = new DefaultTableModel();

	    model.setColumnIdentifiers(new String[] {
	            "ID", "学号", "姓名", "性别", "年龄", "专业", "电话"
	    });

	    StudentDao dao = new StudentDao();

	    try {
	        List<Student> list = dao.findAll();

	        for (Student student : list) {
	            model.addRow(new Object[] {
	                    student.getId(),
	                    student.getStudentNo(),
	                    student.getName(),
	                    student.getGender(),
	                    student.getAge(),
	                    student.getMajor(),
	                    student.getPhone()
	            });
	        }

	        table.setModel(model);
	    } catch (Exception e) {
	        e.printStackTrace();
	        JOptionPane.showMessageDialog(null, "查询学生信息失败");
	    }
	}
	private void clearInput() {
	    textStudentNo.setText("");
	    textName.setText("");
	    textGender.setText("");
	    textAge.setText("");
	    textMajor.setText("");
	    textPhone.setText("");
	}
	private void addStudentToTable() {
	    String studentNo = textStudentNo.getText();
	    String name = textName.getText();
	    String gender = textGender.getText();
	    String ageText = textAge.getText();
	    String major = textMajor.getText();
	    String phone = textPhone.getText();

	    if (studentNo.equals("") || name.equals("")) {
	        JOptionPane.showMessageDialog(null, "学号和姓名不能为空");
	        return;
	    }

	    int age = 0;

	    if (!ageText.equals("")) {
	        age = Integer.parseInt(ageText);
	    }

	    Student student = new Student();
	    student.setStudentNo(studentNo);
	    student.setName(name);
	    student.setGender(gender);
	    student.setAge(age);
	    student.setMajor(major);
	    student.setPhone(phone);

	    StudentDao dao = new StudentDao();

	    try {
	        int count = dao.addStudent(student);

	        if (count > 0) {
	            JOptionPane.showMessageDialog(null, "新增成功");
	            initTable();
	            clearInput();
	        } else {
	            JOptionPane.showMessageDialog(null, "新增失败");
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	        JOptionPane.showMessageDialog(null, "新增失败，请检查输入信息");
	    }
	}
	private void updateStudentInTable() {
	    int row = table.getSelectedRow();

	    if (row < 0) {
	        JOptionPane.showMessageDialog(null, "请先选择要修改的学生");
	        return;
	    }

	    int id = Integer.parseInt(table.getValueAt(row, 0).toString());

	    String studentNo = textStudentNo.getText();
	    String name = textName.getText();
	    String gender = textGender.getText();
	    String ageText = textAge.getText();
	    String major = textMajor.getText();
	    String phone = textPhone.getText();

	    if (studentNo.equals("") || name.equals("")) {
	        JOptionPane.showMessageDialog(null, "学号和姓名不能为空");
	        return;
	    }

	    int age = 0;

	    if (!ageText.equals("")) {
	        age = Integer.parseInt(ageText);
	    }

	    Student student = new Student();
	    student.setId(id);
	    student.setStudentNo(studentNo);
	    student.setName(name);
	    student.setGender(gender);
	    student.setAge(age);
	    student.setMajor(major);
	    student.setPhone(phone);

	    StudentDao dao = new StudentDao();

	    try {
	        int count = dao.updateStudent(student);

	        if (count > 0) {
	            JOptionPane.showMessageDialog(null, "修改成功");
	            initTable();
	            clearInput();
	        } else {
	            JOptionPane.showMessageDialog(null, "修改失败");
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	        JOptionPane.showMessageDialog(null, "修改失败，请检查输入信息");
	    }
	}
	private void deleteStudentFromTable() {
	    int row = table.getSelectedRow();

	    if (row < 0) {
	        JOptionPane.showMessageDialog(null, "请先选择要删除的学生");
	        return;
	    }

	    int id = Integer.parseInt(table.getValueAt(row, 0).toString());

	    int result = JOptionPane.showConfirmDialog(
	            null,
	            "确定要删除这条学生信息吗？",
	            "删除确认",
	            JOptionPane.YES_NO_OPTION
	    );

	    if (result == JOptionPane.YES_OPTION) {
	        StudentDao dao = new StudentDao();

	        try {
	            int count = dao.deleteStudent(id);

	            if (count > 0) {
	                JOptionPane.showMessageDialog(null, "删除成功");
	                initTable();
	                clearInput();
	            } else {
	                JOptionPane.showMessageDialog(null, "删除失败");
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	            JOptionPane.showMessageDialog(null, "删除失败");
	        }
	    }
	}
	private void searchStudentInTable() {
	    String studentNo = textStudentNo.getText();
	    String name = textName.getText();

	    if (studentNo.equals("") && name.equals("")) {
	        JOptionPane.showMessageDialog(null, "请输入学号或姓名进行查询");
	        return;
	    }

	    StudentDao dao = new StudentDao();

	    try {
	        List<Student> list = dao.searchStudent(studentNo, name);

	        DefaultTableModel model = new DefaultTableModel();
	        model.setColumnIdentifiers(new String[] {
	                "ID", "学号", "姓名", "性别", "年龄", "专业", "电话"
	        });

	        for (Student student : list) {
	            model.addRow(new Object[] {
	                    student.getId(),
	                    student.getStudentNo(),
	                    student.getName(),
	                    student.getGender(),
	                    student.getAge(),
	                    student.getMajor(),
	                    student.getPhone()
	            });
	        }

	        table.setModel(model);

	        if (list.size() == 0) {
	            JOptionPane.showMessageDialog(null, "没有查询到相关学生");
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	        JOptionPane.showMessageDialog(null, "查询失败");
	    }
	}
	public MainFrame() {
		setTitle("\u5B66\u751F\u4FE1\u606F\u7BA1\u7406\u7CFB\u7EDF");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 900, 600);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblTitle = new JLabel("\u5B66\u751F\u4FE1\u606F\u7BA1\u7406\u7CFB\u7EDF");
		lblTitle.setFont(new Font("宋体", Font.BOLD, 26));
		lblTitle.setBounds(318, 13, 265, 39);
		contentPane.add(lblTitle);
		
		JLabel lblStudentNo = new JLabel("\u5B66\u53F7\uFF1A");
		lblStudentNo.setBounds(62, 85, 72, 18);
		contentPane.add(lblStudentNo);
		
		JLabel lblName = new JLabel("\u59D3\u540D\uFF1A");
		lblName.setBounds(318, 85, 72, 18);
		contentPane.add(lblName);
		
		JLabel label = new JLabel("\u6027\u522B\uFF1A");
		label.setBounds(582, 85, 72, 18);
		contentPane.add(label);
		
		JLabel lblAge = new JLabel("\u5E74\u9F84\uFF1A");
		lblAge.setBounds(62, 144, 72, 18);
		contentPane.add(lblAge);
		
		JLabel lblMajor = new JLabel("\u4E13\u4E1A\uFF1A");
		lblMajor.setBounds(318, 144, 72, 18);
		contentPane.add(lblMajor);
		
		JLabel lblPhone = new JLabel("\u7535\u8BDD\uFF1A");
		lblPhone.setBounds(582, 144, 72, 18);
		contentPane.add(lblPhone);
		
		textStudentNo = new JTextField();
		textStudentNo.setBounds(136, 82, 128, 24);
		contentPane.add(textStudentNo);
		textStudentNo.setColumns(10);
		
		textName = new JTextField();
		textName.setColumns(10);
		textName.setBounds(380, 82, 128, 24);
		contentPane.add(textName);
		
		textAge = new JTextField();
		textAge.setColumns(10);
		textAge.setBounds(136, 141, 128, 24);
		contentPane.add(textAge);
		
		textMajor = new JTextField();
		textMajor.setColumns(10);
		textMajor.setBounds(380, 141, 128, 24);
		contentPane.add(textMajor);
		
		textPhone = new JTextField();
		textPhone.setColumns(10);
		textPhone.setBounds(641, 141, 128, 24);
		contentPane.add(textPhone);
		
		textGender = new JTextField();
		textGender.setColumns(10);
		textGender.setBounds(641, 82, 128, 24);
		contentPane.add(textGender);
		
		JButton btnAdd = new JButton("\u65B0\u589E");
		btnAdd.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				addStudentToTable();
			}
		});
		btnAdd.setBounds(46, 192, 88, 27);
		contentPane.add(btnAdd);
		
		JButton btnUpdate = new JButton("\u4FEE\u6539");
		btnUpdate.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				updateStudentInTable();
			}
		});
		btnUpdate.setBounds(148, 192, 88, 27);
		contentPane.add(btnUpdate);
		
		JButton btnDelete = new JButton("\u5220\u9664");
		btnDelete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				deleteStudentFromTable();
			}
		});
		btnDelete.setBounds(649, 192, 88, 27);
		contentPane.add(btnDelete);
		
		JButton btnSearch = new JButton("\u67E5\u8BE2");
		btnSearch.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				searchStudentInTable();
			}
		});
		btnSearch.setBounds(263, 192, 113, 27);
		contentPane.add(btnSearch);
		
		JButton btnQueryAll = new JButton("\u67E5\u8BE2\u5168\u90E8");
		btnQueryAll.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				initTable();
			}
		});
		btnQueryAll.setBounds(395, 192, 113, 27);
		contentPane.add(btnQueryAll);
		
		JButton btnClear = new JButton("\u6E05\u7A7A");
		btnClear.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				clearInput();	
			}
		});
		btnClear.setBounds(522, 192, 113, 27);
		contentPane.add(btnClear);
		
		JButton btnChat = new JButton("\u6253\u5F00\u804A\u5929");
		btnChat.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				ChatServerFrame serverFrame = new ChatServerFrame();
				serverFrame.setLocation(100, 100);
				serverFrame.setVisible(true);
				
				javax.swing.Timer timer = new javax.swing.Timer(500, new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						ChatClientFrame clientFrame = new ChatClientFrame();
						clientFrame.setLocation(600, 100);
						clientFrame.setVisible(true);
					}
				});
				timer.setRepeats(false);
				timer.start();
			}
		});
		btnChat.setBounds(755, 192, 113, 27);
		contentPane.add(btnChat);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(14, 232, 854, 300);
		contentPane.add(scrollPane);

		table = new JTable();
		table.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				int row = table.getSelectedRow();

				if (row >= 0) {
				    textStudentNo.setText(table.getValueAt(row, 1).toString());
				    textName.setText(table.getValueAt(row, 2).toString());
				    textGender.setText(table.getValueAt(row, 3).toString());
				    textAge.setText(table.getValueAt(row, 4).toString());
				    textMajor.setText(table.getValueAt(row, 5).toString());
				    textPhone.setText(table.getValueAt(row, 6).toString());
				}
			}
		});
		scrollPane.setViewportView(table);
		initTable();
	}
}

