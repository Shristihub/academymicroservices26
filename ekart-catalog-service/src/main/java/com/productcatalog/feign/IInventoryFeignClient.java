package com.productcatalog.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


//this is the feign client for calling inventory service
// this is a declarative client
//pass the application name of the service with which you want to connect

@FeignClient(name = "product-inventory") //application name
public interface IInventoryFeignClient {
	
//	 copy and add the restendpoints that you want to call from this service
//	 add the proper mapping url of the restendpoints
	
//	 http://product-inventory/inventory-service/v1/inventories/addstock?productId=1&stock=10
	
	@GetMapping("/inventory-service/v1/inventories/addstock")
	String addStock(@RequestParam int productId,@RequestParam int stock);

}
