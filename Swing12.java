//craeting buttons 
package SwingApps;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;

import javax.swing.*;

class Buttonwindow extends JFrame {
	public Buttonwindow(String title) {
		super(title);
		setLayout(new FlowLayout());
		// Design of controls
		JButton b1, b2;
		b1 = new JButton("Red");
		b1.setBackground(Color.RED);
		b1.setFont(new Font("Arial", Font.BOLD, 45));
		b1.setForeground(Color.WHITE);
		b2 = new JButton("Green");
		b2.setBackground(Color.GREEN);
		b2.setFont(new Font("Lucida Fax", Font.ITALIC, 45));
		b2.setForeground(Color.RED);

		add(b1);
		add(b2);
	}
}

public class Swing12 {

	public static void main(String[] args) {
		Buttonwindow bw = new Buttonwindow("Chandu");
		bw.setSize(400, 400);
		bw.setVisible(true);

	}

}