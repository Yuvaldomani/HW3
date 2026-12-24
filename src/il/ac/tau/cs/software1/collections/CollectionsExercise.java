package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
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
		// TODO: implement
		Map<Character, Map<String, Integer>> charMap = new HashMap<>();
		for (Map<Character, Set<String>> dict : mapsList){
			for (Character ch : dict.keySet()) {
				charMap.putIfAbsent(ch, new HashMap<>());
				Map<String, Integer> stringMap = charMap.get(ch);
    			for (String str : dict.get(ch)){
					stringMap.putIfAbsent(str,0);
					stringMap.put(str, stringMap.get(str)+1);
				}
			}
		}	
		Map<Character, Integer> maxMap = new HashMap<>();
		for (Character ch:  charMap.keySet()){
			int max = 0;
			Map<String, Integer> stringMap = charMap.get(ch);
			for (Integer count : stringMap.values())
				if (count > max)
					max = count;				 
			maxMap.put(ch,max);
		}
		return maxMap;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		// TODO: implement
		if (lst == null)
			return null;
		List<Integer> newList = new ArrayList<>(lst);
		Comparator<Integer> comp = new Comparator<Integer>() {
    		@Override
    		public int compare(Integer n1, Integer n2) {
				return Double.compare(Math.cos(n1%p),Math.cos(n2%p));
    		}
		};
		Collections.sort(newList,comp);
		return newList;
	}
}
