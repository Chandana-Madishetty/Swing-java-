package SwingApps;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class MyWindow10 extends JFrame implements ActionListener {
	JMenuBar mb;
	JLabel l;

	public MyWindow10(String title) {
		super(title);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(null);

		l = new JLabel("APEX COMPUTER EDUCATION");
		l.setBounds(20, 50, 300, 60);
		add(l);

		mb = new JMenuBar();
		setJMenuBar(mb);

		JMenu m1, m2;
		m1 = new JMenu("Colors");
		m2 = new JMenu("Draw");

		mb.add(m1);
		mb.add(m2);

		JMenuItem i1, i2, i3, i4;
		i1 = new JMenuItem("Red");
		i2 = new JMenuItem("Green");
		i3 = new JMenuItem("Line");
		i4 = new JMenuItem("Rect");

		m1.add(i1);
		m1.add(i2);
		m2.add(i3);
		m2.add(i4);

		i1.addActionListener(this);
		i2.addActionListener(this);
		i3.addActionListener(this);
		i4.addActionListener(this);

	}

	public void actionPerformed(ActionEvent e) {
		String str = e.getActionCommand();
		Graphics g = getGraphics();
		if (str.equals("Red"))
			l.setForeground(Color.red);
		else if (str.equals("Green"))
			l.setForeground(Color.green);
		else if (str.equals("Line"))
			g.drawLine(100, 100, 400, 300);
		else if (str.equals("Rect"))
			g.drawRect(200, 200, 150, 200);
	}
	
}

public class SMenu1 {
	public static void main(String argv[]) {
		MyWindow10 w = new MyWindow10("Frame Window");
		w.setSize(500, 500);
		w.setVisible(true);
	}
}
