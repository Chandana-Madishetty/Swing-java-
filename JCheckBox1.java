package SwingApps;

import java.awt.FlowLayout;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JTextField;

class Window5 extends JFrame implements ItemListener {
	// 1.create ref.var of controls
	JCheckBox c1, c2;
	JTextField t1, t2;

	public Window5(String title) {
		super(title);
		setLayout(new FlowLayout());

		// 2.create objects of controls
		c1 = new JCheckBox("Check1", true);
		c2 = new JCheckBox("Check2", false);
		t1 = new JTextField(15);
		t2 = new JTextField(15);

		// 3.add objects to the container
		add(c1);
		add(t1);
		add(c2);
		add(t2);
		// 4.add Listener to objects
		c1.addItemListener(this);
		c2.addItemListener(this);
	}

	public void itemStateChanged(ItemEvent i) {
		// login for checkboxes
		if (c1.isSelected())
			t1.setText("Check1 selected");
		else
			t1.setText("Check1 de-selected");
		if (c2.isSelected())
			t2.setText("Check1 selected");
		else
			t2.setText("Check1 de-selected");

	}
}

public class JCheckBox1 {

	public static void main(String[] args) {
		Window5 w1 = new Window5("Sample Window ");
		w1.setSize(400, 400);
		w1.setVisible(true);
	}

}
