package employee.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Home extends JFrame implements ActionListener {
    JButton view,add,update,remove;
    
    Home(){
        
        setLayout(null);
        
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/Home.png"));
        Image i2=i1.getImage().getScaledInstance(1120,630,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,1120,630);
        add(image);
        
        JLabel heading=new JLabel("Employee Mangaement System");
        heading.setBounds(500,20,700,30);
        heading.setFont(new Font("algerian",Font.BOLD,30));
        image.add(heading);
        
        add=new JButton("Add employee");
        add.setBounds(500,80,150,40);
        add.addActionListener(this);
        image.add(add);
        
        view=new JButton("View employee");
        view.setBounds(700,80,150,40);
        view.addActionListener(this);
        image.add(view);
        
        update=new JButton("Update employee");
        update.setBounds(500,140,150,40);
        update.addActionListener(this);
        image.add(update);
        
        remove=new JButton("Remove employee");
        remove.setBounds(700,140,150,40);
        remove.addActionListener(this);
        image.add(remove);
        
        
        setSize(1120,630);
        setLocation(250,100);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        if (ae.getSource()==add){
            
        }else if (ae.getSource()==view){
            
        }else if (ae.getSource()==update){
            
        }else{
            
        }
        
    }
    
    public static void main(String[] args){
    new Home();
    }
    
}
