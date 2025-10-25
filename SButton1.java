package SwingApps;
//creating buttons 
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class Window2 extends JFrame implements ActionListener{
	//1.create ref.vars of al, swings controls 
	JButton b1,b2;
	public Window2(String title) { //constructor 
		super(title);
		setLayout(new FlowLayout());
		// 2.Design of controls
		b1 = new JButton("Red");
		b2 = new JButton("Green");
      //3. add objects  to container/windows 
		add(b1);
		add(b2);
		
		//4. add listener to controls
		b1.addActionListener(this);
		b2.addActionListener(this);
		
		//5.define the handler /method action
		
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		String buttonText=e.getActionCommand();
		if(buttonText.equalsIgnoreCase("Red")) {
			b1.setBackground(Color.red);
			JOptionPane.showMessageDialog(null,"Red button clicked");
		}else if(buttonText.equalsIgnoreCase("Green")) {
			b1.setBackground(Color.green);
			JOptionPane.showMessageDialog(null,"green button clicked");
	}
}

public class SButton1 {

	public static void main(String[] args) {
		Window2 bw = new Window2("Chandu");
		bw.setSize(400, 400);
		bw.setVisible(true);

	}

}
	}


