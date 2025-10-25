package SwingApps;

import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

class MyWindow9 extends JFrame {
	JTabbedPane tb;

	public MyWindow9(String title) {
		super(title);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new FlowLayout(FlowLayout.CENTER));

		tb = new JTabbedPane();

		JPanel p1, p2, p3;
		p1 = new JPanel();
		p1.add(new JButton("mybutton"));
		p1.add(new JLabel("mylabel"));

		p2 = new JPanel();
		p2.add(new JCheckBox("mycheckbox", true));
		p2.add(new JRadioButton("myradio", true));

		p3 = new JPanel();
		p3.add(new JButton("ok"));
		p3.add(new JTextField(15));

		tb.addTab("Tab1", p1);
		tb.addTab("Tab2", p2);
		tb.addTab("Tab3", p3);
		add(tb);
	}
}

public class STabbedPane1 {

	public static void main(String[] args) {
		MyWindow9 w1 = new MyWindow9("JList  Window ");
		w1.setSize(400, 400);
		w1.setVisible(true);

	}

}
