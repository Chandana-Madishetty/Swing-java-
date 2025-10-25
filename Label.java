package SwingApps;

import java.awt.Color;
import java.awt.FlowLayout;

import javax.swing.JFrame;
import javax.swing.JLabel;

class Labelwindow extends JFrame{
	JLabel l1,l2;
	public Labelwindow(String title) {
		super(title);
		setLayout(new FlowLayout()); // these is used to 
		//design  the label 
		l1=new JLabel("Apex Computers Education");
		l1.setForeground(Color.BLUE);
		add(l1);
		
	}
}
public class Label {

	public static void main(String[] args) {
		Labelwindow w1=new Labelwindow("label");
		w1.setSize(400, 400);
		w1.setVisible(true);

	}

}
