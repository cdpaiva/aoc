import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Day03p1 {

	static int getSquaresFromUpperLeftCorner(int r, int c, char[][] grid) {
		int totalSquares = 0;
		for (int nc = c + 1; nc < grid[0].length; nc++) {
			if (grid[r][nc] == '#') {
				int squareSize = nc - c;
				if (r + squareSize < grid.length && grid[r+squareSize][c] == '#' && grid[r+squareSize][c+squareSize] == '#') {
					totalSquares += 1;
				}
			}
		}
		return totalSquares;
	}

	public static void main(String[] args) {
		try {
			List<String> lines = Files.readAllLines(Path.of(args[0]));
			int rows = lines.size();
			int cols = lines.get(0).length();
			char[][] grid = new char[rows][cols];

			for (int r = 0; r < rows; r++) {
				for (int c = 0; c < cols; c++) {
					grid[r][c] = lines.get(r).charAt(c);
				}
			}

			int totalSquares = 0;
			for (int r = 0; r < rows; r++) {
				for (int c = 0; c < cols; c++) {
					if (grid[r][c] == '#') {
						totalSquares += getSquaresFromUpperLeftCorner(r, c, grid);
					}
				}
			}

			System.out.println(totalSquares);
		} catch (IOException e) {
			e.printStackTrace();
		}

	}
}
