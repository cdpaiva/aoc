import java.util.Map;
import java.util.HashMap;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;

public class Day02p2 {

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

			Map<Character, Integer> frequencies = new HashMap<>();
			for (int i = 0; i < program.length(); i++) {
				char curr = program.charAt(i);
				frequencies.put(curr, frequencies.getOrDefault(curr, 0) + 1);
			}

			String optimalOrder = "rvbgyo";

			int totalDistance = 0;
			int prev = 0;
			for (int i = 0; i < optimalOrder.length(); i++) {
				char curr = optimalOrder.charAt(i);
				if (!frequencies.containsKey(curr)) {
					continue;
				}
				int dist = waypoints.get(curr) - prev;
				if (dist <= 0) {
					dist += 6;
				}
				totalDistance += dist + 6 * (frequencies.get(curr) - 1);
				prev = waypoints.get(curr);
			}
			System.out.println(totalDistance);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
