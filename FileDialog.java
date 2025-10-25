package SwingApps;

import java.awt.*;
import java.awt.event.*;
import java.io.*;

import javax.swing.*;

class MyWindow15 extends JFrame implements ActionListener {
	JButton b1;
	JTextField t;
	JTextArea ta;

	public MyWindow15(String title) {
		super(title);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(null); // Absolute positioning

		// Button to open file dialog
		b1 = new JButton("File Dialog");
		b1.setBounds(50, 50, 100, 40);
		add(b1);
		b1.addActionListener(this);

		// TextField to show file path
		t = new JTextField();
		t.setBounds(160, 50, 200, 40);
		add(t);

		// TextArea to show file contents
		ta = new JTextArea(30, 50);
		JScrollPane sp = new JScrollPane(ta); // Scrollable area
		sp.setBounds(50, 100, 400, 300);
		add(sp);
	}

	public void actionPerformed(ActionEvent e) {
		JFileChooser fileChooser = new JFileChooser(); // Open dialog
		int option = fileChooser.showOpenDialog(this);

		if (option == JFileChooser.APPROVE_OPTION) {
			File file = fileChooser.getSelectedFile(); // User-selected file
			String filePath = file.getAbsolutePath(); // Full file path

			t.setText(filePath); // Show path in text field

			try {
				FileReader fr = new FileReader(filePath); // Read file or open file
				BufferedReader br = new BufferedReader(fr);
				String line;
				StringBuilder text = new StringBuilder();

				while ((line = br.readLine()) != null) {
					text.append(line).append("\n");
				}

				ta.setText(text.toString()); // Show contents in text area

				br.close();
				fr.close();

			} catch (Exception e1) {
				JOptionPane.showMessageDialog(this, "Error reading file.");
				e1.printStackTrace();
			}
		} else {
			t.setText("Open command canceled"); // If user cancels dialog
		}
	}
}

public class FileDialog {
	public static void main(String argv[]) {
		MyWindow15 w = new MyWindow15("Open File Viewer");
		w.setSize(500, 500);
		w.setVisible(true);
	}
}
