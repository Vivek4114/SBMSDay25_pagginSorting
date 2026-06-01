package com.nit.main.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.nit.main.service.ProductService;

@Component
public class ProdcutRunner implements CommandLineRunner {

	 

	@Autowired
	ProductService service;

	 

	@Override
	public void run(String... args) throws Exception {

		service.displayRecordBySorting(true, "price");
		System.out.println("=====================================");

		service.displayRecordById(1, 10, false, "category");

	}

}
