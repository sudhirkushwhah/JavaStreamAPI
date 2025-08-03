package com.order.Students;


import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import java.util.stream.Collectors;


public class Registration_student {

	public static void main(String[] args) {
		List<Student> studentsList = new ArrayList<>();
		studentsList.add(new Student("Sudhir", 412, 25, (double) 25000, "Kasia"));
		studentsList.add(new Student("Adity", 512, 27, (double) 28000, "Gorakhpur"));
		studentsList.add(new Student("Prashant", 612, 26, (double) 32000, "Kasia"));
		studentsList.add(new Student("Chetan", 312, 20, (double) 20000, "Kushinagar"));
		studentsList.add(new Student("Saurabh", 212, 22, (double) 56000, "Kasia"));
		studentsList.add(new Student("Abhinav", 812, 30, (double) 18000, "Gorakhpur"));
		studentsList.add(new Student("Rituraj", 912, 35, (double) 32000, "Noida"));

		studentsList.stream().map(Map -> Map.getCity()).distinct().forEach(System.out::println);
		System.out.println("-----------------");

		long studentageIntegers = studentsList.stream().filter(a -> a.getAge() > 25).count();

		System.out.println("age of the student : " + studentageIntegers);

		System.out.println("--------------------------");
		System.out.println("# Terminal operation !!!");
		System.out.println("boolean return type method() its veryify the objects ");

		// boolean allMatch()
		boolean isavailable = studentsList.stream().allMatch(fee -> fee.getFeeStructure() > 25000);
		System.out.println("allMatch method : " + isavailable);

		// boolean anyMatch()
		boolean isanyavailable = studentsList.stream().anyMatch(age -> age.getAge() > 25);
		System.out.println("anyMatch method : " + isanyavailable);

		// boolean noneMatch()
		boolean isnoneavailable = studentsList.stream().noneMatch(age -> age.getAge() < 60);
		System.out.println("noneMatch method : " + isnoneavailable);

		System.out.println("-------------");
		long studentageIntegers2 = studentsList.stream().map(age->age.getAge()).sorted().count();

		System.out.println("age of the student : " + studentageIntegers2);
		
		System.out.println("=============");
		
		// find  average 
		double avgfee = studentsList.stream().mapToDouble(fees->fees.getFeeStructure())
		                     .average()
		                     .getAsDouble();
		System.out.println("average of feeStructure : "+avgfee);
		
		System.out.println("============");
		// use mapToint
		double avgage = studentsList.stream().mapToInt(age->age.getAge())
				                          .average()
				                          .getAsDouble();
		System.out.println("average of age :"+avgage);
		
		double longuse = studentsList.stream().mapToLong(map-> map.getId())
				                              .average()
				                              .getAsDouble();
		System.out.println("average of id : "+longuse);
		
		double sumage = studentsList.stream().mapToInt(age->age.getAge())
                                            .sum();
             
                System.out.println("sum of age :"+sumage);
		
		System.out.println("-------------");
		
		//use sort and sort.comparator
		
		studentsList.stream().map(map->map.getId())
		                     .sorted()
		                     .forEach(System.out::println); 
		
		System.out.println("Reverse order");
		// use collect for list the object 
		List<Integer>lisrev= studentsList.stream().map(map->map.getId())
		                     .sorted(Comparator.reverseOrder())
                             .collect(Collectors.toList());  
		System.out.println(lisrev);
		
		//
		System.out.println("====================");
		System.out.println("find operation");
		Optional<Integer> findStream= studentsList.stream().map(map->map.getAge())
				                                .sorted()
				                                .findAny();
		System.out.println("findany : "+findStream);
		
		Optional<String> findanyOptional= studentsList.stream()
				                                      .map(map->map.getCity())
				                                      .findAny();
		System.out.println("city : "+findanyOptional);
		
		Optional<String> findfirstOptional= studentsList.stream()
				                                        .map(map->map.getName())
				                                        .sorted(Comparator.reverseOrder())
				                                        .skip(1)
				                                        .findFirst();
		                                                
		System.out.println(findfirstOptional);
			
		System.out.println("filter with more operation +++++++");
		
		studentsList.stream().map(map->map.getName())
		                     
		                     .sorted()
		                     .forEach(System.out::println);
		
		
		
		
		
		
		
		                     
		
	}

}
