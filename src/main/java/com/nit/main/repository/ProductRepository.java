package com.nit.main.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import com.nit.main.entity.*;

public interface ProductRepository extends PagingAndSortingRepository<Products, Long> , CrudRepository<Products, Long>{

}
