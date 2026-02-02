package com.vacation.travelagency.services;

import com.vacation.travelagency.dao.CartRepository;
import com.vacation.travelagency.dao.CustomerRepository;
import com.vacation.travelagency.entities.Cart;
import com.vacation.travelagency.entities.CartItem;
import com.vacation.travelagency.entities.Customer;
import jakarta.transaction.Transactional;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.UUID;

import static com.vacation.travelagency.entities.StatusType.ordered;

@Data
@Getter
@Setter

@Service
public class CheckoutServiceImpl implements CheckoutService {

    private CustomerRepository customerRepository;
    private CartRepository cartRepository;

    public CheckoutServiceImpl(CartRepository cartRepository){
        this.cartRepository = cartRepository;
    }
    @Override
    @Transactional
    public PurchaseResponse placeOrder(Purchase purchase){
        //retrieve the order info from dto
        Cart cart = purchase.getCart();
        //generate tracking number
        String orderTrackingNumber = generateOrderTrackingNumber();
        cart.setOrderTrackingNumber(orderTrackingNumber);
        //populate cart with cart items
        Set<CartItem> cartItems = purchase.getCartItems();
        cartItems.forEach(item-> cart.add(item));

        //populate cart with cartItems and customer
        cart.setCartItems(purchase.getCartItems());
        cart.setCustomer(purchase.getCustomer());

        //populate customer with cart
        Customer customer = purchase.getCustomer();
        customer.add(cart);

        //save to the database
        cart.setStatus(ordered);
        cart.setId(null);

        cartRepository.save(cart);


        //return a response
        return new PurchaseResponse(orderTrackingNumber);
    }

    private String generateOrderTrackingNumber() {


        return UUID.randomUUID().toString();
    }



}



