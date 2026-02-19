package com.example.bidding_system.service;

import com.example.bidding_system.model.Bid;
import com.example.bidding_system.model.Item;

import java.util.HashMap;
import java.util.Map;

public class AuctionSystem {

    Map<String,Item> items = new HashMap<>();

    public void addItem(Item item){
        items.put(item.getItemId(),item);
    }

    public void placeBid(String itemId, Bid bid){
        Item item = items.get(itemId);
        if(item == null){
            return;
        }
        item.placeBid(bid);
    }

    public void getItemStatus(String itemId){
        Item item = items.get(itemId);
        if(item != null){
            System.out.println("Iteam ID: " + item.getItemId());
            System.out.println("Highest Bid: " + item.getHighestBid());
            System.out.println("Highest Bidder: " +
                    (item.getHighestBidder() != null ? item.getHighestBidder().getUserName() : "None"));
        }

    }
}
