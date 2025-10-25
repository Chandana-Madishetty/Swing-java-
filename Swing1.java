//creating a window with a title by setting methods 
package SwingApps;
import javax.swing.*;

class Mywindow extends JFrame {

}

public class Swing1 {

	public static void main(String[] args) {
		// 1 object or window
		Mywindow w1 = new Mywindow();
		w1.setTitle("My window");
		w1.setSize(400, 400); // width and height
		w1.setVisible(true); // true to visible flase not to visible

		// 2.window
		Mywindow w2 = new Mywindow();
		w2.setTitle("Apex");
		w2.setSize(400, 200); // width and height
		w2.setVisible(true);
	}

}
