package com.productcatalog.model;

import com.productcatalog.model.enums.OfferType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;


@NoArgsConstructor
@AllArgsConstructor
@Data
@ToString
@Entity
public class Offers {
	@Id
	@GeneratedValue (generator = "offers_gen",strategy = GenerationType.AUTO)
	@SequenceGenerator(name = "offers_gen",sequenceName = "offers_seq",initialValue = 50, allocationSize = 1)
	private Integer offersId;
	@Column(length = 20)
	@Enumerated(EnumType.STRING)
	private OfferType offerName; //CASH BACK, NOCOST EMI, PARTNER OFFER, BANK OFFER
	@Column(length = 100)
	private String description;

}





