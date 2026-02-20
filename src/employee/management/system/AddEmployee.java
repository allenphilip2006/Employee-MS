package employee.management.system;
import java.awt.*;
import javax.swing.*;
import com.toedter.calendar.JDateChooser;

public class AddEmployee extends JFrame{
    AddEmployee(){
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel heading=new JLabel("Add Employee Details");
        heading.setBounds(320,30,500,50);
        heading.setFont(new Font("SAN_SERIF",Font.BOLD,25));
        add(heading);
        
        JLabel labelname=new JLabel("Name: ");
        labelname.setBounds(50,150,150,30);
        labelname.setFont(new Font("SERIF",Font.PLAIN,20));
        add(labelname);
        
        JTextField tfname=new JTextField();
        tfname.setBounds(200,150,150,30);
        add(tfname);
        
        JLabel labelfname=new JLabel("Father's Name: ");
        labelfname.setBounds(400,150,150,30);
        labelfname.setFont(new Font("SERIF",Font.PLAIN,20));
        add(labelfname);
        
        JTextField tffname=new JTextField();
        tffname.setBounds(600,150,150,30);
        add(tffname);
        
        JLabel labeldob=new JLabel("Date of Birth: ");
        labeldob.setBounds(50,200,150,30);
        labeldob.setFont(new Font("SERIF",Font.PLAIN,20));
        add(labeldob);
        
        JDateChooser dcdob=new JDateChooser();
        dcdob.setBounds(200,200,150,30);
        add(dcdob);
        
        JLabel labelsalary=new JLabel("Salary: ");
        labelsalary.setBounds(400,200,150,30);
        labelsalary.setFont(new Font("SERIF",Font.PLAIN,20));
        add(labelsalary);
        
        JTextField tfsalary=new JTextField();
        tfsalary.setBounds(600,200,150,30);
        add(tfsalary);
        
        JLabel labeladdress=new JLabel("Address: ");
        labeladdress.setBounds(50,250,150,30);
        labeladdress.setFont(new Font("SERIF",Font.PLAIN,20));
        add(labeladdress);
        
        JTextField tfaddress=new JTextField();
        tfaddress.setBounds(200,250,150,30);
        add(tfaddress);
        
        JLabel labelphone=new JLabel("Phone: ");
        labelphone.setBounds(400,250,150,30);
        labelphone.setFont(new Font("SERIF",Font.PLAIN,20));
        add(labelphone);
        
        JTextField tfphone=new JTextField();
        tfphone.setBounds(600,250,150,30);
        add(tfphone);
        
        JLabel labelemail=new JLabel("Email: ");
        labelemail.setBounds(50,300,150,30);
        labelemail.setFont(new Font("SERIF",Font.PLAIN,20));
        add(labelemail);
        
        JTextField tfemail=new JTextField();
        tfemail.setBounds(200,300,150,30);
        add(tfemail);
        
        JLabel labeleducation=new JLabel("Education: ");
        labeleducation.setBounds(400,300,150,30);
        labeleducation.setFont(new Font("SERIF",Font.PLAIN,20));
        add(labeleducation);
        
        String courses[]={" ","BBA","B.TECH","B.COM","BA","MBA","MA","PHD"};
        JComboBox cbeducation=new JComboBox(courses);
        cbeducation.setBounds(600,300,150,30);
        add(cbeducation);
        

        
        setSize(900,700);
        setLocation(300,50);
        setVisible(true);
    }
    
    public static void main(String args[]) {
        new AddEmployee();
    }
}
