package com.nit.main.entity;


import org.jspecify.annotations.NonNull;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
@Table(name = "products")
public class Products {
	
	@Id
//	@GeneratedValue(strategy = GenerationType.AUTO)
	Integer productId;
	@NonNull
	String productName;
	
	@NonNull
	String category;
	
	@NonNull
	String Qty;
	
	@NonNull
	Double price;
	
	@NonNull
	Double weight;
	

}
