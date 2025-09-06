package com.interview.challenge;

import java.util.HashSet;
import java.util.Set;

public class WishList {

    User user;
    Set<Item> items;

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Set<Item>  getItems() {
        return items;
    }

    public void setItems(Set<Item> items) {
        this.items = items;
    }

    public WishList(User user) {
        this.user = user;
        this.items = new HashSet<>();
    }

    @Override
    public String toString() {


        return "WishList{" +
                "user=" + user.toString() +
                ", items=" + items.toString() +
                '}';
    }

    public WishList(User user, Set<Item>  items) {
        this.user = user;
        this.items = items;
    }

    public WishList getWishlist(String id){
       return this;
    }


}
