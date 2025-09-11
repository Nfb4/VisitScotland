package com.interview.challenge;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@Service
public class WishlistService {
    public Map<String, User> users = new HashMap<>();
    public Map<User, WishList> map = new HashMap<>();

    public WishList getWishList(String id){
        User user = users.get(id);
        return map.get(user);
    }

    public WishList getWishList(String id, Category category){
        User user = users.get(id);

        Set<Item> items = map.get(user).getItems();
        Set<Item> filtered = new HashSet<>();

        for(Item i : items){
            if(i.category == category){
                filtered.add(i);
            }
        }
        return new WishList(user, filtered);
    }

    public void createWishlist(String id){
        users.putIfAbsent(id, new User(id));
        User user = users.get(id);
        map.put(user, new WishList(user));
    }

    public void deleteWishlist(String id){
        User user = users.get(id);
        map.remove(user);
    }

    public void addItem(String id, Item item) throws Exception {
        User user = users.get(id);
        WishList wl = map.get(user);
        for(Item i : wl.getItems()){
            if(i.id.equals(item.id)){
                throw new Exception("Item with this id already in list");
            }
        }
        wl.items.add(item);
    }

    public void removeItem(String id, String itemId){
        User user = users.get(id);
        WishList wl = map.get(user);
        wl.items.removeIf(i -> i.id.equals(itemId));
    }
}
