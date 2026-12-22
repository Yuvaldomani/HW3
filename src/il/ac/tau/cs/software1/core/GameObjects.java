package il.ac.tau.cs.software1.core;

import java.util.ArrayList;
import java.util.List;

import il.ac.tau.cs.software1.components.IComponent;

/*
 * Static helper methods that work on lists of game objects
 * (in the same way that java.util.Collections works on collections).
 */
public class GameObjects {

	// Returns a new list with all the objects of the given list that are instances of the
	// given type, in the same order. If there are no such objects, the new list is empty.
	public static <T extends GameObject> List<T> findAll(List<? extends GameObject> objects, Class<T> type) {
		// TODO (Question 13): implement
		List<T> type_objects = new ArrayList<>();
		if (type == null || objects == null) 
			return type_objects;
		for (GameObject object : objects)
			if (type.isInstance(object))
				type_objects.add(type.cast(object));
		return  type_objects;
	}
}
