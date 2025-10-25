package SwingApps;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

class LoginWindow extends JFrame implements ActionListener {
	JLabel logintitle, usernameLabel, passwordLabel;
	JTextField usernameTxt, passwordTxt;
	JButton signin;
  //constructor
	public LoginWindow(String title) {
		super(title);
		setLayout(null);

		// Design
		logintitle = new JLabel("Login");
		logintitle.setFont(new Font("Lucida Fax", Font.BOLD, 40));
		//setBounds is used to fix the windows and objets not to move /flow
		logintitle.setBounds(100, 30, 250, 40);

		usernameLabel = new JLabel("UserName : ");
		usernameLabel.setBounds(50, 100, 100, 20);

		passwordLabel = new JLabel("Password : ");
		passwordLabel.setBounds(50, 150, 100, 30);

		usernameTxt = new JTextField(20);
		usernameTxt.setBounds(230, 100, 250, 30);
		passwordTxt = new JTextField(20);
		passwordTxt.setBounds(230, 150, 250, 30);

		signin = new JButton("Sign In");
		signin.setBounds(100, 200, 100, 40);

		add(logintitle);
		add(usernameLabel);
		add(passwordLabel);
		add(usernameTxt);
		add(passwordTxt);
		add(signin);
    //to register the button and perform event /action
		signin.addActionListener(this);

	}

	@Override
	public void actionPerformed(ActionEvent e) {
		String username = usernameTxt.getText();
		String password = passwordTxt.getText();

		if (username.equals("chandu") && password.equals("12345")) {
			JOptionPane.showMessageDialog(null, "Login Sucessfull!!!!");
		} else {
			JOptionPane.showMessageDialog(null, "InValid UserName And Password......");
		}

	}
}

public class TextBoxsField1 {

	public static void main(String[] args) {
		LoginWindow l1 = new LoginWindow("Chandu");
		l1.setSize(550, 550);
		l1.setVisible(true);

	}

}
