package com.nit.main.service;

 

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import com.nit.main.entity.Products;
import com.nit.main.repository.ProductRepository;

@Service
public class ProductService  implements IProductService{
	
	@Autowired
	ProductRepository repo;

	@Override
	public void displayRecordBySorting(boolean asc, String... name) {
		 
		Sort sort = Sort.by(asc?Direction.ASC: Direction.DESC, name);//id
		
		Iterable<Products> all = repo.findAll(sort);
		
		all.forEach(System.out::println);
		
	}

	@Override
	public void displayRecordById(int pageNo, int pageSize, boolean asc, String ...name) {
		
		Sort sort = Sort.by(asc?Direction.ASC:Direction.DESC, name);
		Pageable pageable = PageRequest.of(pageNo, pageSize, sort);		
		Page<Products> page = repo.findAll(pageable);	
		System.out.println((page.getNumber()+1)+"/"+page.getTotalPages());
		page.forEach(System.out::println);
		 		
	}

}
