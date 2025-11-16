package com.scaler.Splitwise.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
// not marked as Entity annotation as we'll not store this in DB
public class Transaction {
    private User from;
    private User to;
    private Double amount;
}
