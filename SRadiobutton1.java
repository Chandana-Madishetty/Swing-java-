package SwingApps;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ButtonGroup;
import javax.swing.JFrame;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

class MyWindow6 extends JFrame implements ActionListener {
	JRadioButton r1, r2;
	ButtonGroup bg;
	JTextField t1;

	public MyWindow6(String title) {
		super(title);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new FlowLayout(FlowLayout.CENTER));

		// 1. create objects
		r1 = new JRadioButton("Male", true);
		r2 = new JRadioButton("Female", false);
		bg = new ButtonGroup();
		bg.add(r1);
		bg.add(r2);
		t1 = new JTextField(15);// 15 length

		// add objects to cointainer
		add(r1);
		add(r2);
		add(t1);

		// add listener to objects
		r1.addActionListener(this);
		r2.addActionListener(this);
	}

	public void actionPerformed(ActionEvent e) {
		String s = e.getActionCommand();// returns text of the action
		t1.setText(s);// set radio button text to t1
	}
}

public class SRadiobutton1 {

	public static void main(String[] args) {
		MyWindow6 w1 = new MyWindow6("RaioButton  Window ");
		w1.setSize(400, 400);
		w1.setVisible(true);

	}

}
