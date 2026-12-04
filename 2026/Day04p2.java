import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Collectors;


public class Day04p2 {
	static boolean matchWithGaps(StringBuilder sb, String target) {
		for (int i = 0; i < target.length(); i++) {
			if (sb.charAt(i) == '?') {
				sb.setCharAt(i, target.charAt(i));
			}
			if (target.charAt(i) != '?' && target.charAt(i) != sb.charAt(i)) {
				return false;
			}
		}
		return true;
	}

	static int minInstructions(String barcode) {
		for (int i = 0; i < barcode.length(); i++) {
			StringBuilder sb = new StringBuilder(barcode.substring(0, i + 1));
			int winLen = sb.length();

			boolean found = true;
			for (int j = 0; j < barcode.length(); j += winLen) {
				int end = j + winLen < barcode.length() ? j + winLen : barcode.length();
				if (!matchWithGaps(sb, barcode.substring(j, end))) {
					found = false;
					break;
				}
			}

			if (found) {
				return i + 1;
			}
		}

		throw new IllegalStateException("Failed to parse barcode %s".formatted(barcode));
	}

	public static void main(String[] args) {
		try {
			String line = Files.lines(Path.of(args[0])).collect(Collectors.joining());

			System.out.println(minInstructions(line));
		} catch (IOException e) {
			e.printStackTrace();
		}

	}
}
