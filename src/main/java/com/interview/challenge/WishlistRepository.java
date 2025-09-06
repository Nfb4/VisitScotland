//package com.interview.challenge;
//
//import org.springframework.stereotype.Repository;
//
//import java.util.*;
//
//@Repository
//public class WishlistRepository  {
//    public Map<User, WishList> map = new HashMap<>();
//
//    public WishList getWishList(String id){
//       return map.get(new User(id));
//    }
//
//    public WishList getWishList(String id, Category category){
//        User user = new User(id);
//        Set<Item> items = map.get(user).getItems();
//        Set<Item> filtered = new HashSet<>();
//
//        for(Item i : items){
//            if(i.category == category){
//                filtered.add(i);
//            }
//        }
//        return new WishList(user, filtered);
//    }
//
//    public WishList createWishlist(String id){
//        User user = new User(id);
//        return map.put(user, new WishList(user));
//    }
//
//    public void deleteWishlist(String id){
//        map.remove(new User(id));
//    }
//
//    public void addItem(String id, Item item){
//        map.get(new User(id)).items.add(item);
//    }
//
//    public void removeItem(String id, Item item){
//        map.get(new User(id)).items.remove(item);
//    }
//
//}
