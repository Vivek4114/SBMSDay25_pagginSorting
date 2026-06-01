package com.nit.main.service;

public interface IProductService {
	
	public void displayRecordBySorting(boolean asc, String ...name);
	
	public void displayRecordById(int pageNo, int pageSize, boolean asc, String ...name);
	
	
	
}
