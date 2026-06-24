package com.productinventory.service;

import com.productinventory.repository.IInventoryRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import com.productinventory.exception.RecordNotFoundException;
import com.productinventory.exception.InsufficientStockException;
import com.productinventory.model.Inventory;

@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements IInventoryService {

	private final IInventoryRepository inventoryRepository;

	@Override
	public String addStock(int productId, int stock) {
		// create an inventoryobject
		Inventory inventory = new Inventory(null, productId, stock);
		inventoryRepository.save(inventory);
		return "Stock added";
	}

	@Override
	public String updateStock(int productId, int quantity, String type) throws RecordNotFoundException {
		// check if there is a record with this product id
		// if yes get it as an inventory object
		// else throw exception
		Inventory inventory = inventoryRepository.findByProductId(productId)
				.orElseThrow(() -> new RecordNotFoundException("invalid id"));
		// get the existing stock
		int existingStock = inventory.getStock();
		int newstock = 0;
		// check type for "a","r"
		if (type.equals("a")) {
			// add the the quantity to the existingStock
			newstock = existingStock + quantity;
		} else {
			// check if quantity is greater than existingstock, then throw exception
			if (quantity > existingStock)
				throw new InsufficientStockException("stock below level");

			// reduce the quantity from the existingStock
			newstock = existingStock - quantity;
		}
		// set the stock to the inventory
		inventory.setStock(newstock);
		// save the inventory object
		inventoryRepository.save(inventory);

		return "Stock updated";
	}

	@Override
	public int checkStock(int productId) throws RecordNotFoundException, InsufficientStockException {
		// check if there is a record with this product id
		// if yes get it as an inventory object
		// else throw exception
		Inventory inventory = inventoryRepository.findByProductId(productId)
				.orElseThrow(() -> new RecordNotFoundException("invalid id"));
		// get the existing stock
		int existingStock = inventory.getStock();
		if (existingStock < 2)
			throw new InsufficientStockException("stock below level");
		return existingStock;
	}

}
