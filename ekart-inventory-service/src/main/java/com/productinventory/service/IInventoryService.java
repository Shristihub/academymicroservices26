package com.productinventory.service;

import com.productinventory.exception.RecordNotFoundException;
import com.productinventory.exception.InsufficientStockException;

public interface IInventoryService {

	String addStock( int productId,int stock);
	String updateStock( int productId,int stock,String type) throws RecordNotFoundException;
	int checkStock( int productId)throws RecordNotFoundException,InsufficientStockException;
}
