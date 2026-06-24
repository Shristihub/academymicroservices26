package com.productinventory.controllers;

import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.productinventory.service.IInventoryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/inventory-service/v1")
@RequiredArgsConstructor
@RefreshScope
public class InventoryController {

    private final IInventoryService inventoryService; 

//    http://localhost:8085/inventory-service/v1/inventories/addstock?productId=1&stock=10
	@GetMapping("/inventories/addstock")
	ResponseEntity<String> addStock(@RequestParam int productId,@RequestParam int stock){
		String result = inventoryService.addStock(productId, stock);
		return ResponseEntity.status(HttpStatus.CREATED).body(result);
	}
	
//  http://localhost:8085/inventory-service/v1/inventories/updatestock?productId=1&stock=10&type=a
	@GetMapping("/inventories/updatestock")
	ResponseEntity<String> updateStock(
			@RequestParam int productId,
			@RequestParam int stock,
			@RequestParam String type){
		String result = inventoryService.updateStock(productId, stock,type);
		return ResponseEntity.ok(result);
	}
	
//  http://localhost:8085/inventory-service/v1/inventories/checkstock/productId/1
	@GetMapping("/inventories/checkstock/productId/{productId}")
	ResponseEntity<Integer> checkStock(@PathVariable int productId){
		 int existingStock = inventoryService.checkStock(productId);
		return ResponseEntity.ok(existingStock);
	}
	

}





