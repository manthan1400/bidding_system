package com.example.bidding_system.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class Bid {

    private User user;
    private double amount;
    private LocalDateTime timestamp;
}
