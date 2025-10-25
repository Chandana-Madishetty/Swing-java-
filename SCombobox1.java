package SwingApps;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JTextField;

class MyWindow7 extends JFrame implements ItemListener {
	JComboBox c;
	JTextField t;

	public MyWindow7(String title) {
		super(title);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new FlowLayout(FlowLayout.CENTER));

		// create objects
		c = new JComboBox();
		c.addItem("RED");
		c.addItem("GREEN");
		c.addItem("BLUE");
		// add objects to container
		add(c);
		add(t);
		// add listener to container
		c.addItemListener(this);
	}

	public void itemStateChanged(ItemEvent i) {
		String s = c.getSelectedItem().toString();
		int index = c.getSelectedIndex();
		t.setText(index + "-" + s);
		if (s.equals("RED"))
			this.getContentPane().setBackground(Color.RED);
		else if (s.equals("GREEN"))
			this.getContentPane().setBackground(Color.green);
		else if (s.equals("BLUE"))
			this.getContentPane().setBackground(Color.blue);
	}
}

public class SCombobox1 {

	public static void main(String[] args) {
		MyWindow7 w1 = new MyWindow7("JList  Window ");
		w1.setSize(400, 400);
		w1.setVisible(true);
	}

}
