package com.app.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class Student {

	private String prn;
	private String name;
	private int sub1;
	private int sub2;
	private int sub3;
	private int total;
	private double percentage;
 
}