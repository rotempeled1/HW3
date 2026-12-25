package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> counts = new HashMap<>();

		for (Map<Character, Set<String>> map : mapsList) {
			for (Map.Entry<Character, Set<String>> entry : map.entrySet()) {
				Character ch = entry.getKey();
				Set<String> strings = entry.getValue();

				Map<String, Integer> strCounts = counts.get(ch);
				if (strCounts == null) {
					strCounts = new HashMap<>();
					counts.put(ch, strCounts);
				}

				for (String s : strings) {
					strCounts.put(s, strCounts.getOrDefault(s, 0) + 1);
				}
			}
		}

		Map<Character, Integer> result = new HashMap<>();
		for (Map.Entry<Character, Map<String, Integer>> entry : counts.entrySet()) {
			int maxCount = 0;
			for (int count : entry.getValue().values()) {
				if (count > maxCount) {
					maxCount = count;
				}
			}
			result.put(entry.getKey(), maxCount);
		}

		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> result = new ArrayList<>(lst);
		result.sort(Comparator.comparingDouble(x -> Math.cos(x % p)));
		return result;
	}
}
