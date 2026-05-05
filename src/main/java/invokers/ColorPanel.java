package invokers;

import javafx.scene.Scene;
import components.*;
import receivers.PixelGrid;

public class ColorPanel {

    private Command command;
    private final Runnable redrawCallback;

    public ColorPanel(Scene scene, PixelGrid grid, Runnable redrawCallback) {
        this.redrawCallback = redrawCallback;

        scene.setOnKeyPressed(event -> {

            switch (event.getCode()) {
                case UP    -> setCommand(new MoveCursorUpCommand(grid));
                case DOWN  -> setCommand(new MoveCursorDownCommand(grid));
                case LEFT  -> setCommand(new MoveCursorLeftCommand(grid));
                case RIGHT -> setCommand(new MoveCursorRightCommand(grid));
                case SPACE -> setCommand(new TogglePixelCommand(grid));
                default    -> setCommand(null);
            }

            press();
        });
    }

    // ✅ Invoker API
    public void setCommand(Command command) {
        this.command = command;
    }

    public void press() {
        if (command != null) {
            command.execute();
            redrawCallback.run();
        }
    }
}