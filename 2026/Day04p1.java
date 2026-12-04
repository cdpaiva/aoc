import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.ArrayList;
import java.util.Set;
import java.util.HashSet;


public class Day04p1 {
	static void backtrack(char[] chars, int len, StringBuilder curr, List<String> combs) {
		if (curr.length() == len) {
			combs.add(curr.toString());
			return;
		}

		for (int i = 0; i < chars.length; i++) {
			curr.append(chars[i]);
			backtrack(chars, len, curr, combs);
			curr.deleteCharAt(curr.length() - 1);
		}
	}


	static List<String> getPermutations(char[] chars, int len) {
		List<String> combs = new ArrayList<>();
		backtrack(chars, len, new StringBuilder(), combs);
		return combs;
	}

	static int minInstructions(String barcode) {
		Set<Character> uniques = new HashSet<>();

		for (int i = 0; i < barcode.length(); i++) {
			char curr = barcode.charAt(i);
			if (curr == '?') {
				continue;
			}
			uniques.add(curr);
		}


		if (uniques.size() <= 1) {
			return 1;
		}

		char[] chars = new char[uniques.size()];
		int i = 0;
		for (Character c : uniques) {
			chars[i++] = c;
		}

		// brute force!
		int currLength = uniques.size();
		while (currLength <= barcode.length()) {
			List<String> combs = getPermutations(chars, currLength);

			for (String comb : combs) {
				if (comb.chars().distinct().count() != uniques.size()) {
					continue;
				}
				
				boolean found = true;
				for (int j = 0; j < barcode.length(); j++) {
					char curr = comb.charAt(j % comb.length());
					if (barcode.charAt(j) != curr && barcode.charAt(j) != '?') {
						found = false;
						break;
					} 
				}
				if (found) {
					return comb.length();
				}
			}
			currLength++;
		}

		throw new IllegalStateException("Failed to parse barcode %s".formatted(barcode));
	}

	public static void main(String[] args) {
		try {
			List<String> lines = Files.readAllLines(Path.of(args[0]));

			int ans = 0;
			for (int i = 0; i < lines.size(); i++) {
				ans += minInstructions(lines.get(i));
			}

			System.out.println(ans);
		} catch (IOException e) {
			e.printStackTrace();
		}

	}
}
