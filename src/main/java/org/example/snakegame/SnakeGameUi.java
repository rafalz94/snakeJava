package org.example.snakegame;

import javax.swing.JFrame;

public class SnakeGameUi extends JFrame {
	public SnakeGameUi() {
		add(new Board());
		setResizable(false);
		pack();
		setTitle("Snake");
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
}
