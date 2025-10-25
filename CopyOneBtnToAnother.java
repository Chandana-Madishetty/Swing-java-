package SwingApps;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

class window0 extends JFrame implements ActionListener{
	JTextField t1,t2;
	JButton btn;
	public window0(String title) {
		super(title);
		setLayout(new FlowLayout(FlowLayout.CENTER)); 
		t1=new JTextField(20);
		t2=new JTextField(20);
		btn=new JButton("Copy");
		add(t1);
		add(btn);
		add(t2);
		//add actionlistener to button so by clicking it the text in l1 copy to l2
	btn.addActionListener(this);
	}
	public void actionPerformed(ActionEvent e) {
		String textCopy=t1.getText();
		t2.setText(textCopy);
}
}
public class CopyOneBtnToAnother {

	public static void main(String[] args) {
		window0 w= new window0("labelcopy");
				w.setSize(400,400);
				w.setVisible(true);

	}

}
