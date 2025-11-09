package javadesktopapp;

import javax.swing.*;
import java.awt.*;

public class SplashScreen {

	JFrame frame;
	JLabel text = new JLabel("Welcome To");
	JLabel text2 = new JLabel("Punjab National Bank");
	JLabel text3 = new JLabel("... the name you can BANK upon !");
	JProgressBar progressBar = new JProgressBar();
	JLabel message = new JLabel();

	SplashScreen() {

		frame = new JFrame();
		frame.getContentPane().setLayout(null);
		frame.setUndecorated(true);
		frame.setSize(600, 400);
		frame.setLocationRelativeTo(null);
		frame.getContentPane().setBackground(Color.gray);
		frame.setVisible(true);

		text.setFont(new Font("arial", Font.BOLD, 50));
		text.setBounds(140, 100, 600, 60);
		text.setForeground(Color.white);
		frame.add(text);
		
		text2.setFont(new Font("arial", Font.BOLD, 30));
		text2.setBounds(140, 160, 600, 60);
		text2.setForeground(Color.white);
		frame.add(text2);
		
		text3.setFont(new Font("arial", Font.BOLD, 15));
		text3.setBounds(210, 190, 600, 60);
		text3.setForeground(Color.white);
		frame.add(text3);

		message.setBounds(250, 320, 200, 40);
		message.setForeground(Color.WHITE);
		message.setFont(new Font("arial", Font.BOLD, 15));
		frame.add(message);

		progressBar.setBounds(100, 280, 400, 30);
		progressBar.setBorderPainted(true);
		progressBar.setStringPainted(true);
		progressBar.setBackground(Color.WHITE);
		progressBar.setForeground(Color.BLACK);
		progressBar.setValue(0);
		frame.add(progressBar);

		int i = 0;
		while (i < 100) {
			try {
				Thread.sleep(100);
				{
					int val = progressBar.getValue();
					if (val <= 100) {
						progressBar.setValue(++val);
					}

					if (val == 10) {
						message.setText("Initializing Modules");

					}

					if (val == 30) {
						message.setText("Loading Modules");

					}
					if (val == 50) {
						message.setText(" ");

					}
					if (val == 60) {
						message.setText("Almost Done");

					}

					if (val == 80) {
						message.setText("Loaded Succesfully");
					}
					if (val == 100) {

						frame.dispose();
						 new ApplicationMainMenu().setVisible(true);
					}

				}

			} catch (Exception e) {
				e.printStackTrace();
			}

		}

	}

	public static void main(String args[]) {
		new SplashScreen();
	}
}