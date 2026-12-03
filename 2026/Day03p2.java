import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Day03p2 {

	static int getSquaresFromUpperLeftCorner(int r, int c, char[][] grid) {

		int totalSquares = 0;

		for (int nr = r; nr < grid.length; nr++) {
			for (int nc = c + 1; nc < grid[0].length; nc++) {
				if (grid[nr][nc] == '#') {
					// break square size into dr and dc components, check bottom left and bottom right
					int dr = nr - r;
					int dc = nc - c;
					int bottomLeftRow = r + dc;
					int bottomLeftCol = c - dr;
					if (bottomLeftCol >= 0 && bottomLeftRow < grid.length && grid[bottomLeftRow][bottomLeftCol] == '#') {
						int bottomRightRow = bottomLeftRow + dr; 
						int bottomRightCol = bottomLeftCol + dc; 
						if (bottomRightRow < grid.length && bottomRightCol < grid[0].length && grid[bottomRightRow][bottomRightCol] == '#') {
							totalSquares += 1;
						}
					}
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
