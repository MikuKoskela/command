package client;

import components.*;
import invokers.ColorPanel;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import receivers.PixelGrid;

public class GUI extends Application {

    private static final int SIZE = 8;
    private static final int PIXEL = 40;

    private final PixelGrid gridModel = new PixelGrid();
    private final Rectangle[][] view = new Rectangle[SIZE][SIZE];

    private ColorPanel invoker;

    @Override
    public void start(Stage stage) {
        GridPane grid = new GridPane();

        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                Rectangle rect = new Rectangle(PIXEL, PIXEL);
                rect.setFill(Color.WHITE);
                rect.setStroke(Color.GRAY);
                view[r][c] = rect;
                grid.add(rect, c, r);
            }
        }


        Button generateCodeButton = new Button("Create Code");
        generateCodeButton.setFocusTraversable(false);
        generateCodeButton.setOnAction(e -> {
            invoker.setCommand(new GenerateCodeCommand(gridModel));
            invoker.press();
        });

        VBox root = new VBox(10, grid, generateCodeButton);
        Scene scene = new Scene(root);
        invoker = new ColorPanel(scene,gridModel,this::refresh);
        scene.setOnKeyPressed(e -> {
            switch (e.getCode()) {
                case UP -> invoker.setCommand(new MoveCursorUpCommand(gridModel));
                case DOWN -> invoker.setCommand(new MoveCursorDownCommand(gridModel));
                case LEFT -> invoker.setCommand(new MoveCursorLeftCommand(gridModel));
                case RIGHT -> invoker.setCommand(new MoveCursorRightCommand(gridModel));
                case SPACE -> invoker.setCommand(new TogglePixelCommand(gridModel));
                default -> { return; }
            }
            invoker.press();
            refresh();
        });

        stage.setScene(scene);
        stage.setTitle("Pixel Art Editor");
        stage.show();
        grid.requestFocus();
        refresh();
    }

    private void refresh() {
        boolean[][] pixels = gridModel.getPixels();

        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                Rectangle rect = view[r][c];
                rect.setFill(pixels[r][c] ? Color.BLACK : Color.WHITE);
                rect.setStroke(
                        (gridModel.getCursorRow() == r && gridModel.getCursorCol() == c)
                                ? Color.RED
                                : Color.GRAY
                );
            }
        }
    }
}
