package com.nt.document;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "EMPLOYEE_DOC")
public class Employee {
	@Id
	private String id;
	@NonNull
	private String name;
	@NonNull
	private String eadd;
	@NonNull
	private Double salary;
	private String company;

}
