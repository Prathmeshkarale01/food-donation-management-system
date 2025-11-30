package com.example.foodwise;

import com.google.firebase.Timestamp;
import com.google.firebase.firestore.GeoPoint;

import java.io.Serializable;

public class ModelClass implements Serializable {
    String description,docId,fooditem,name,phone,type,vegnonveg,expiredate;
    GeoPoint location;
    Timestamp timestamp;

    public ModelClass() {
    }

    public ModelClass(String description, String docId, String fooditem, String name, String phone, String type, String vegnonveg, String expiredate, GeoPoint location, Timestamp timestamp) {
        this.description = description;
        this.docId = docId;
        this.fooditem = fooditem;
        this.name = name;
        this.phone = phone;
        this.type = type;
        this.vegnonveg = vegnonveg;
        this.expiredate = expiredate;
        this.location = location;
        this.timestamp = timestamp;
    }


    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDocId() {
        return docId;
    }

    public void setDocId(String docId) {
        this.docId = docId;
    }

    public String getFooditem() {
        return fooditem;
    }

    public void setFooditem(String fooditem) {
        this.fooditem = fooditem;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getVegnonveg() {
        return vegnonveg;
    }

    public void setVegnonveg(String vegnonveg) {
        this.vegnonveg = vegnonveg;
    }

    public String getExpiredate() {
        return expiredate;
    }

    public void setExpiredate(String expiredate) {
        this.expiredate = expiredate;
    }

    public GeoPoint getLocation() {
        return location;
    }

    public void setLocation(GeoPoint location) {
        this.location = location;
    }

    public Timestamp getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Timestamp timestamp) {
        this.timestamp = timestamp;
    }
}
