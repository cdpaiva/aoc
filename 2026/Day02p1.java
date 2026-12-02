import java.util.Map;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;

public class Day02p1 {

	public static void main(String[] args) {
		try {
			String program = Files.readString(Path.of(args[0])).trim();

			Map<Character, Integer> waypoints = Map.of(
				'r', 0,
				'o', 1,
				'y', 2,
				'g', 3,
				'b', 4,
				'v', 5
			);

			int totalDistance = 0;
			int prev = 0;
			for (int i = 0; i < program.length(); i++) {
				char curr = program.charAt(i);
				int dist = waypoints.get(curr) - prev;
				if (dist <= 0) {
					dist += 6;
				}
				totalDistance += dist;
				prev = waypoints.get(curr);
			}

			System.out.println(totalDistance);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
