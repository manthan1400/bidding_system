package com.example.bidding_system.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class Item {

    private String itemId;
    private String itemName;
    private double startingPrice;
    private double highestBid;
    private User highestBidder;
    List<Bid> bidHistory=new ArrayList<>();
    private LocalDateTime auctionEndTime;


   public void placeBid(Bid bid){
        if (!isAuctionOpen()) return;
        if(bid.getAmount() > highestBid){
            highestBid=bid.getAmount();
            highestBidder=bid.getUser();
            bidHistory.add(bid);
        }
   }

    public boolean isAuctionOpen(){
        return auctionEndTime.isAfter(LocalDateTime.now());
    }


}
