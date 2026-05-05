package components;


import receivers.PixelGrid;

public class MoveCursorDownCommand implements Command {
    private PixelGrid grid;

    public MoveCursorDownCommand(PixelGrid grid) {
        this.grid = grid;
    }

    @Override
    public void execute() {
        grid.moveDown();
    }
}
