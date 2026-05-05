package receivers;

public class PixelGrid {
    public static final int SIZE = 8;

    private boolean[][] pixels = new boolean[SIZE][SIZE];
    private int cursorRow = 0;
    private int cursorCol = 0;

    public boolean isPixelOn(int r, int c) {
        return pixels[r][c];
    }

    public void togglePixel() {
        pixels[cursorRow][cursorCol] = !pixels[cursorRow][cursorCol];
    }

    public int getCursorRow() { return cursorRow; }
    public int getCursorCol() { return cursorCol; }

    // returns copy to prevent outside code from modifying the internal pixel array directly
    public boolean[][] getPixels() {
        boolean[][] copy = new boolean[SIZE][SIZE];
        for (int r = 0; r < SIZE; r++) {
            System.arraycopy(pixels[r], 0, copy[r], 0, SIZE);
        }
        return copy;
    }

    public void moveUp()    { cursorRow = Math.max(0, cursorRow - 1); }
    public void moveDown()  { cursorRow = Math.min(SIZE - 1, cursorRow + 1); }
    public void moveLeft()  { cursorCol = Math.max(0, cursorCol - 1); }
    public void moveRight() { cursorCol = Math.min(SIZE - 1, cursorCol + 1); }


}