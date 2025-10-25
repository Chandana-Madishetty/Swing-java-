package SwingApps;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

class Window4 extends JFrame implements ActionListener {
	// 1.creating ref.var of controls
	JTextArea ta;
	JScrollPane sp;
	JButton b1;

	// constructor
	public Window4(String title) {
		super(title);
		setLayout(null); // null layout

		// 2.create objects of controls
		ta = new JTextArea(15, 60);// row=15,column=60
		ta.append("TextArea Demo");
		sp = new JScrollPane(ta);// ta is textarea passed to the scrollpane
		b1 = new JButton("SHOW");

		// setBounds(EXIT_ON_CLOSE, ABORT, WIDTH, HEIGHT) position of the object
		sp.setBounds(20, 50, 400, 250);
		b1.setBounds(120, 310, 150, 40);

		// 3.add objects to container
		// the textarea is not added because it is passed into scrollpane so it is
		// present in scrollpane
		add(sp);
		add(b1);

		// 4.add listener to objects
		b1.addActionListener(this);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		String s = ta.getText();// get text area content into s
		JOptionPane.showMessageDialog(null, s);

	}

}

public class STextArea1 {

	public static void main(String[] args) {
		Window4 w1 = new Window4("Sample Window ");
		w1.setSize(400, 400);
		w1.setVisible(true);

	}

}
