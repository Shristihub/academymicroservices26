package com.productview.model;

import com.productview.model.enums.OfferType;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Data
@ToString
public class Offers {
	
	private Integer offersId;
	private OfferType offerName; //CASH BACK, NOCOST EMI, PARTNER OFFER, BANK OFFER
	private String description;

}