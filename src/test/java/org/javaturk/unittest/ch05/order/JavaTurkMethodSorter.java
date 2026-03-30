package org.javaturk.unittest.ch05.order;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.Test;

/**
 * For execution order:
 * https://www.baeldung.com/junit-5-test-order 
 * https://www.baeldung.com/junit-5-extensions
 * https://github.com/junit-team/junit4/blob/master/src/main/java/org/junit/runners/MethodSorters.java 
 * 
 * This class sorts test methods of a given class. Compare it with the execution order of JUnit 5.
 * @author akin
 */
public class JavaTurkMethodSorter {

	public static void main(String[] args) {
		if(args.length != 1) {
			System.out.println("Problem. Usage: ");
			System.exit(1);
		}
		String testClassName = args[0];
		Class clazz = null;
		try {
			 clazz = Class.forName(testClassName);
		} catch (ClassNotFoundException e) {
			System.out.println("Problem with loading the class: + e.getMessage()");
			e.printStackTrace();
		}
		
		Method[] methods = clazz.getMethods();
		System.out.println("Methot count: " + methods.length);
		List<Method> testMethodList = new ArrayList<>();
		for(Method method : methods) {
			Annotation[] annotations = method.getAnnotations();
			for(Annotation annotation : annotations) {
				if(annotation.annotationType().getName().contentEquals("org.junit.jupiter.api.Test")) {
					testMethodList.add(method);
					break;
				}
			}
		}
		
		Collections.sort(testMethodList, MethodSorter.DEFAULT);
		
		testMethodList.stream().forEach((i)->System.out.println(i.getName()));
	}
}
