package com.order.Students;

class Student {

	private String name;
	private int id;
	private int age;
	private double feeStructure;
	private String city;

	public Student(String name, int id, int age, Double feeStructure, String city) {
		this.name = name;
		this.id = id;
		this.age = age;
		this.feeStructure = feeStructure;
		this.city = city;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public double getFeeStructure() {
		return feeStructure;
	}

	public void setFeeStructure(Double feeStructure) {
		this.feeStructure = feeStructure;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	@Override
	public String toString() {
		return "Student [name = " + name + ",id= " + id + ", age=" + age + ", feeStructure =" + feeStructure
				+ ", city= " + city + "]";
	}
}
