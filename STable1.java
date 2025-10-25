package SwingApps;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;

class MyWindow8 extends JFrame {
	public MyWindow8(String title) {
		super(title);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new FlowLayout(FlowLayout.CENTER));

		String headings[] = { "Name", "Empno", "Esal" };
		Object data[][] = { { "Kumar", "101", "1000" }, { "rajesh", "102", "2000" }, { "kiran", "103", "3000" },
				{ "raju", "104", "4000" }, { "sridhar", "105", "5000" } };
		JTable t = new JTable(data, headings);
		JScrollPane sp = new JScrollPane(t);
		add(sp);
	}
}

public class STable1 {
	public static void main(String argv[]) {
		MyWindow8 w = new MyWindow8("Frame Window");
		w.setSize(500, 500);
		w.setVisible(true);
	}

}