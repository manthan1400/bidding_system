package com.example.bidding_system;

import com.example.bidding_system.model.Bid;
import com.example.bidding_system.model.Item;
import com.example.bidding_system.model.User;
import com.example.bidding_system.service.AuctionSystem;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDateTime;

@SpringBootApplication
public class BiddingSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(BiddingSystemApplication.class, args);
		System.out.println("Bidding project");

		AuctionSystem auctionSystem = new AuctionSystem();

		User alice = new User("U1", "Alice");
		User bob = new User("U2", "Bob");

		Item watch = new Item();
		watch.setItemId("I1");
		watch.setItemName("Vintage Watch");
		watch.setStartingPrice(100.0);
		watch.setAuctionEndTime(LocalDateTime.now().plusMinutes(10));

		auctionSystem.addItem(watch);

		Bid bid1 = new Bid(alice, 120.0, LocalDateTime.now());
		Bid bid2 = new Bid(bob, 150.0, LocalDateTime.now());

		auctionSystem.placeBid("I1", bid1);
		auctionSystem.placeBid("I1", bid2);

		auctionSystem.getItemStatus("I1");
	}

}
