//creating an window with a title the title is passed from constructor
package SwingApps;
import java.awt.FlowLayout;

import javax.swing.JFrame;
class Mywindow1 extends JFrame { //jFrame is the super class and Mywindow1 is sub class
	public Mywindow1(String title) {
		super(title);
		setLayout(new FlowLayout());
}
}

public class Swing2 {
	

	public static void main(String[] args) {
		// 1 object or window and title using constructor yjat pass to sub class then to super class
		Mywindow1 w1 = new Mywindow1("chandu");
		w1.setSize(400, 400); // width and height
		w1.setVisible(true); // true to visible flase not to visible
	}

}

