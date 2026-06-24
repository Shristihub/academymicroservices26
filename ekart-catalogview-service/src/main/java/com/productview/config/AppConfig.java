package com.productview.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.web.client.RestClient;

@Configuration
public class AppConfig {

	
	//eureka- httpClient - http://localhost:8761/eureka
	
	@Bean
	@Primary
	RestClient.Builder restClientBuilder(){
		return RestClient.builder();
	}
	
	//service to service communication
	
//	catalogview->LoadbaLancedInterceptor-> take the name of the service from the url
//	product-catalog-> look up in the registry -> resolve to an ipconfig
	@Bean
	@LoadBalanced
	RestClient.Builder loadBalancedBuilder(){
		return RestClient.builder();
	}
}







