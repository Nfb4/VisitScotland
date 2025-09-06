package com.interview.challenge;

import java.util.List;

public class WishList {

    User user;
    List<Item> items;

    public WishList(User user, List<Item> items) {
        this.user = user;
        this.items = items;
    }

    public WishList getWishlist(String id){
       return this;
    }


}
