import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ApartmentManagementSystem
{
    public static void main(String[] args)
	{
        new MyTab();
    }
}
class MyTab
{
    JFrame frame = new JFrame("JTable Example");
    private JTable table;
    private JTextField t1, t2, t3, t4, t5, t6, t7, t8;
    private JButton b1, b2, b3, b4;
    private JPanel p1, p2;
    private DefaultTableModel model;

    public MyTab()
	{
        frame.setTitle("Apartment Management System");
        frame.setSize(800, 700);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

       
        p1 = new JPanel();
        p1.setLayout(new GridLayout(0, 2));

        p2 = new JPanel();
        p2.setLayout(new FlowLayout());

       
        t1 = new JTextField(20); // Flat No.
        t2 = new JTextField(20); // Name
        t3 = new JTextField(20); // Deposited Money
        t4 = new JTextField(20); // Contact Number
        t5 = new JTextField(20); // Email Address
        t6 = new JTextField(20); // Occupation
        t7 = new JTextField(20); // Family Members
        t8 = new JTextField(20); // Date of Occupancy

        
        b1 = new JButton("Add");
        b2 = new JButton("Delete");
        b3 = new JButton("Clear");
        b4 = new JButton("Close");

        
        p1.add(new JLabel("Flat No."));
        p1.add(t1);
        p1.add(new JLabel("Name"));
        p1.add(t2);
        p1.add(new JLabel("Deposited Money"));
        p1.add(t3);
        p1.add(new JLabel("Contact Number"));
        p1.add(t4);
        p1.add(new JLabel("Email Address"));
        p1.add(t5);
        p1.add(new JLabel("Occupation"));
        p1.add(t6);
        p1.add(new JLabel("No. of Residents"));
        p1.add(t7);
        p1.add(new JLabel("Date of Occupancy"));
        p1.add(t8);

 
        p2.add(b1);
        p2.add(b2);
        p2.add(b3);
        p2.add(b4);

     
        String[] columns = {"Flat No.", "Name", "Deposited Money", "Contact Number", "Email Address", "Occupation", "Family Members", "Date of Occupancy"};
		
        String[][] data ={
                {"101", "Lawannya Renghe", "10000", "1234567890", "lawannya123@gmail.com", "Software Engineer", "4", "18-07-2024"},
                {"102", "Gauri Selkar", "7000","9876543210", "gauri123@gmail.com", "Doctor", "3", "06-08-2023"},
				{"103", "Ashvini Tandale", "7000","9878788210", "ashvini123@gmail.com", "Lawyer", "4", "24-09-2023"},
				{"104", "Gayatri Narbariya", "6000","7647543210", "gayatri123@gmail.com", "Architect", "4", "20-10-2023"},
				{"105", "Suvarna Renghe", "9000","9876541010", "suvarna123@gmail.com", "Financial Advisor", "4", "15-10-2023"},
				{"106", "Jagruti Tandale", "5700","9865653210", "shubham123@gmail.com", "Government Officer", "3", "28-11-2023"},
				{"107", "Sunanda Selkar", "5300","9871133510", "parth123@gmail.com", "Police Officer", "3", "11-12-2023"}
        };

        model = new DefaultTableModel(data,columns);
		
        table = new JTable(model);
		
        JScrollPane j = new JScrollPane(table);

       
        frame.add(j, BorderLayout.CENTER);
        frame.add(p1, BorderLayout.NORTH);
        frame.add(p2, BorderLayout.SOUTH);

        
        b1.addActionListener(new ActionListener()
		{
            @Override
            public void actionPerformed(ActionEvent e){
				
				if(t1.getText().isEmpty() || t2.getText().isEmpty()|| t3.getText().isEmpty() || t4.getText().isEmpty() || t5.getText().isEmpty() || t6.getText().isEmpty() || t7.getText().isEmpty() || t8.getText().isEmpty())
				{
					JOptionPane.showMessageDialog(frame, "Please Enter values in all fields !!");
				}
				else if(t1.getText().length() > 4)
			    {
					JOptionPane.showMessageDialog(frame, "Please enter valid flat No.!");
				}
				else if(t4.getText().length()!=10)
			    {
					JOptionPane.showMessageDialog(frame, "Please enter valid Mobile No.!");
				}
				else if(!t5.getText().toString().contains("@") || !t5.getText().toString().contains(".com") )
			    {
					JOptionPane.showMessageDialog(frame, "Please enter valid Email Address");
				}
				else
				{
					int flatNo = Integer.parseInt(t1.getText());
					String name = t2.getText();
					int deposited = Integer.parseInt(t3.getText());
					String contactNumber = t4.getText();
					String emailAddress = t5.getText();
					String occupation = t6.getText();
					String familyMembers = t7.getText();
					String dateOfOccupancy = t8.getText();


					Object[] newRow = {flatNo, name, deposited,contactNumber,emailAddress, occupation, familyMembers, dateOfOccupancy};
					
					model.addRow(newRow);
				}
            }
        });

        b2.addActionListener(new ActionListener()
		{
            @Override
            public void actionPerformed(ActionEvent e){
         
                int selectedRow = table.getSelectedRow();
                if (selectedRow != -1)
				{
                    model.removeRow(selectedRow);
                }
				else
				{
                    JOptionPane.showMessageDialog(frame, "No row selected!");
                }
            }
        });

        b3.addActionListener(new ActionListener()
		{
            @Override
			public void actionPerformed(ActionEvent e){
                t1.setText("");
                t2.setText("");
                t3.setText("");
                t4.setText("");
                t5.setText("");
                t6.setText("");
                t7.setText("");
                t8.setText("");
			}
		});
		
		b4.addActionListener(new ActionListener()
		{
            @Override
			public void actionPerformed(ActionEvent e){
				frame.setVisible(false);
			}
		});		
	}
}