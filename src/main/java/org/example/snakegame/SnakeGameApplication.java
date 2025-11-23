package org.example.snakegame;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

import javax.swing.SwingUtilities;

@SpringBootApplication
public class SnakeGameApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = new SpringApplicationBuilder(SnakeGameApplication.class)
                .headless(false)
                .run(args);

        SwingUtilities.invokeLater(() -> {
            SnakeGameUi ex = new SnakeGameUi();
            ex.setVisible(true);
        });
    }
}
