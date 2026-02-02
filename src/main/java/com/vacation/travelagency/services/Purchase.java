package com.vacation.travelagency.services;

import com.vacation.travelagency.entities.Cart;
import com.vacation.travelagency.entities.CartItem;
import com.vacation.travelagency.entities.Customer;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Data
@Getter
@Setter
public class Purchase {
    private Customer customer;
    private Cart cart;
    private Set<CartItem> cartItems;

}

