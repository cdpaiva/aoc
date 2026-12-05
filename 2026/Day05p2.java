import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Set;
import java.util.HashSet;
import java.util.Deque;
import java.util.ArrayDeque;


public class Day05p2 {

	record Input(String op, int input) {};

	static int applyOp(String op, int input) {
	    int output = 0;

	    switch (op) {
		case String s when s.contains("->") -> {
		    output = Integer.parseInt(
			String.valueOf(input).replace(op.charAt(1), op.charAt(4))
		    );
		}
		case "[oct]" -> {
		    output = Integer.parseInt(Integer.toOctalString(input));
		}
		case "[bksp]" -> {
		    output = input / 10;
		}
		default -> {
		    if (op.charAt(1) == '*') {
			output = input * Integer.parseInt(op.substring(2, 3));
		    } else if (op.charAt(1) == '/') {
			output = input / Integer.parseInt(op.substring(2, 3));
		    } else {
			output = input * 10 + Integer.parseInt(op.substring(1, 2));
		    }
		}
	    }

	    return output;
	}

	static Set<Integer> getPermutations(String[] ops) {
		Set<Integer> values = new HashSet<>();
		Set<Input> seen = new HashSet<>();
		Deque<Input> stack = new ArrayDeque<>();

		for (String op : ops) {
			stack.push(new Input(op, 0));
		}

		while (!stack.isEmpty()) {
			Input curr = stack.pop();
			if (seen.contains(curr) || curr.input() >= 10000) {
				continue;
			}
			seen.add(curr);
			String op = curr.op();
			int val = curr.input();
			values.add(val);
			int newVal = applyOp(op, val);

			for (String newOp : ops) {
				stack.push(new Input(newOp, newVal));
			}
		}

		return values;
	}

	public static void main(String[] args) {

		try {
			String line = Files.readString(Path.of(args[0])).trim();

			String[] ops = line.split("\s");

			int ans = getPermutations(ops).stream().reduce(0, Integer::sum);

			System.out.println(ans);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
