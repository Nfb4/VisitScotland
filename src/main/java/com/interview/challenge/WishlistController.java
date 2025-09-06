package com.interview.challenge;

import org.json.JSONObject;
import org.springframework.cglib.core.Local;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestBody;

import java.text.DateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;

@RestController
public class WishlistController {

    private final WishlistService wishlistService;

    public WishlistController(WishlistService wishlistService){
        this.wishlistService = wishlistService;
    }

    @GetMapping("wishlist/{id}")
    public String getWishlist(@PathVariable String id){
        WishList wishList = this.wishlistService.getWishList(id);

        if(wishList != null){
            return wishList.toString();
        }else return null;
    }
    @GetMapping("wishlist/{id}/{category}")
    public String getWishlist(@PathVariable String id, @PathVariable Category category){
        return this.wishlistService.getWishList(id, category).toString();
    }

    @PostMapping("/wishlist/createList/{id}")
    public void createWishlist(@PathVariable String id) {
        this.wishlistService.createWishlist(id);
    }

    @PostMapping("/wishlist/addItem/{id}")
    public void addItem(@PathVariable String id, @RequestParam String itemId,
                            @RequestParam String title, @RequestParam String description,
                            @RequestParam String category, @RequestParam String image, @RequestParam String date,
                            @RequestParam String json) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        Item item = new Item(itemId, title, description, Category.valueOf(category),
                image, LocalDate.parse(date, formatter),new JSONObject(json));

        this.wishlistService.addItem(id, item);
    }

    @PostMapping("/wishlist/removeItem/{id}")
    public void removeItem(@PathVariable String id, @RequestParam String itemId) {

        this.wishlistService.removeItem(id, itemId);
    }

    @DeleteMapping("/wishlist/deleteList/{id}")
    public void deleteWishList(@PathVariable String id){
        this.wishlistService.deleteWishlist(id);
    }


}
