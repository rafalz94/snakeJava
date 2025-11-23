package org.example.snakegame;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import javax.swing.JFrame;


@SpringBootApplication
public class SnakeGame extends JFrame {
	public SnakeGame() {
		add(new Board());
		setResizable(true);
		pack();
		setTitle("Snake");
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}

	public static void main(String[] args) {
		JFrame ex = new SnakeGame();
		ex.setVisible(true);
	}
}
