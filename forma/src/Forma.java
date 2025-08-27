import javax.swing.*;
public class Forma extends JFrame{
	private JTextField textfield1;
	private JTextArea textarea1;
                 private JButton boton1;
	public Forma(){
		setLayout(null);
		textfield1 = new JTextField ();
		textfield1.setBounds(10,10,200,30);
		add(textfield1);

		textarea1 = new JTextArea();
		textarea1.setBounds(10,50,400,300);
		add(textarea1);
                
                
                    boton1 = new JButton();
                    boton1.setBounds(260, 10, 150, 30);
                    
                    add(boton1);
                    
                                
                
	} 
	public static void main(String args[]){
		Forma forma1 = new Forma();
		forma1.setBounds(0,0,540,400);
		forma1.setVisible(true);
		forma1.setResizable(false);
		forma1.setLocationRelativeTo(null);
		forma1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
}