package com.order.Students;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import java.util.stream.Collectors;

public class Student_details {

	public static void main(String[] args) {
		List<Student> studentsList = new ArrayList<>();
		studentsList.add(new Student("Sudhir", 412, 25, (double) 25000, "Kasia"));
		studentsList.add(new Student("Adity", 512, 27, (double) 28000, "Gorakhpur"));
		studentsList.add(new Student("Prashant", 612, 26, (double) 32000, "Kasia"));
		studentsList.add(new Student("Chetan", 312, 20, (double) 20000, "Kushinagar"));
		studentsList.add(new Student("Saurabh", 212, 22, (double) 56000, "Kasia"));
		studentsList.add(new Student("Abhinav", 812, 30, (double) 18000, "Gorakhpur"));
		studentsList.add(new Student("Rituraj", 912, 35, (double) 32000, "Noida"));
		
		
		
		System.out.println("=====collect() method ======");
		//collect method 
		//get Name whose age is greater than 25 years
		
		List<String> ageandName = studentsList.stream().filter(point -> point.getAge() > 25)
		                     .map(Student::getName)
		                     .collect(Collectors.toList());
		System.out.println("name whose age is > 25  : "+ageandName);
		
		// getCity name whose feeStructure is higher
		
		List<String> nameandcityList= studentsList.stream().filter(point->point.getFeeStructure() > 30000)
				                                           .map(Student::getCity)
				                                           .collect(Collectors.toList());
		System.out.println("city fee high : "+nameandcityList);
		
		//getId whose whose feeStructure is higher
		
		List<Integer> feehigherIntegers= studentsList.stream().filter(pointer->pointer.getFeeStructure() > 25000)
		                     .map(Student::getId)
		                     .collect(Collectors.toList());
		
		System.out.println("getid whose fee is higher : "+feehigherIntegers);
		
		//getName whose city is belong to k words
		
		List<String> nameofstud = studentsList.stream().filter(p->p.getCity().startsWith("K"))
		                     .map(Student::getName)
		                     .collect(Collectors.toList());
		System.out.println("name student whose city is K :"+nameofstud);
		
		// print the city whose whose name is start with S
		
		List<Double> feenameList = studentsList.stream().filter(n->n.getName().startsWith("S"))
		                     .map(Student::getFeeStructure)
		                     .collect(Collectors.toList());
		System.out.println(feenameList);
		
		
		//unique element find 
		List<Integer> unique= studentsList.stream().map(Student::getAge)
		                     .distinct()
		                     .toList();
		System.out.println(unique);
		
		System.out.println("-----------------------");
		//collect student name and there fee structure
		
		Map<String, Double> nameandfeeMap = studentsList.stream()
				                           .collect(Collectors.toMap(Student::getName , Student::getFeeStructure));
		System.out.println(nameandfeeMap);
		 
		//collect student name and there fee structure and whose fee > 30000
		Map<String, Double> nameandfeeMap2 = studentsList.stream().filter(m->m.getFeeStructure() > 30000)
                .collect(Collectors.toMap(Student::getName , Student::getFeeStructure));
        System.out.println(nameandfeeMap2);
        
        
        //grouping By 
        System.out.println("=====grouping ========");
        // average age and fee structure
        Map<Integer, Double> ageandfee = studentsList.stream().collect(Collectors.groupingBy(
        		              Student::getAge,
        		              Collectors.averagingDouble(Student::getFeeStructure)
        		              
        		));
        System.out.println("age and fee"+ageandfee);
        
        // grouping the name and city 
        Map<String, Double> nameandcityMap= studentsList.stream().collect(Collectors.groupingBy(
        		Student::getName,
        		Collectors.averagingInt(Student::getAge)
        		
        		));
        System.out.println("name and city :"+nameandcityList);
        
		                     

		// summing and summarizing
		
		// summarizing ->> When we go with the summarizing method() and when we went to get all the information at
		//  a time like a max value , minimum value , average and sum value the we go summarizing method().
		// if we want only sum value out of all the value then we go with summing method.
		

		System.out.println(
				"sum of the all age : " + studentsList.stream().collect(Collectors.summingDouble(Student::getAge)));

		System.out.println(studentsList.stream().collect(Collectors.summingInt(Student::getId)));

		System.out.println(studentsList.stream().collect(Collectors.summarizingDouble(Student::getFeeStructure)));
		
		//joining 
		System.out.println("----------");
		String nameList = studentsList.stream().map(Student::getName)
		                     .collect(Collectors.joining(":::"));
		System.out.println(nameList);
		
		String citynameString = studentsList.stream().map(Student::getCity)
		                     . collect(Collectors.joining(" # "));
		System.out.println(citynameString);
		
		//maxBy
		               
		

	}

}
