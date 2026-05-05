package components;

import receivers.PixelGrid;

public class GenerateCodeCommand implements Command {
    private PixelGrid grid;

    public GenerateCodeCommand(PixelGrid grid) {
        this.grid = grid;
    }

    @Override
    public void execute() {
        boolean[][] pixels = grid.getPixels();
        System.out.println("int[][] pixelArt = {");

        for (int r = 0; r < PixelGrid.SIZE; r++) {
            System.out.print("  { ");
            for (int c = 0; c < PixelGrid.SIZE; c++) {
                System.out.print(pixels[r][c] ? "1" : "0");
                if (c < 7) System.out.print(", ");
            }
            System.out.println(" },");
        }
        System.out.println("};");
    }
}