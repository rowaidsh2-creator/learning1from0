package com.example.learningfrom0;

import java.util.ArrayList;
import java.util.List;

// صنف إدارة سلة المشتريات (يحفظ العطور التي يختارها المستخدم)
public class CartManager {

    private static CartManager instance;
    private List<Perfume> cartList = new ArrayList<>();

    private CartManager() {}

    // الحصول على النسخة الموحدة للسلة
    public static synchronized CartManager getInstance() {
        if (instance == null) {
            instance = new CartManager();
        }
        return instance;
    }

    // إضافة عطر للسلة
    public void addToCart(Perfume perfume) {
        if (!isInCart(perfume)) {
            cartList.add(perfume);
        }
    }

    // إزالة عطر من السلة
    public void removeFromCart(Perfume perfume) {
        for (int i = 0; i < cartList.size(); i++) {
            if (cartList.get(i).getName().equals(perfume.getName())) {
                cartList.remove(i);
                break;
            }
        }
    }

    // فحص هل العطر موجود في السلة حالياً أم لا
    public boolean isInCart(Perfume perfume) {
        if (perfume == null) return false;
        for (Perfume p : cartList) {
            if (p.getName().equals(perfume.getName())) {
                return true;
            }
        }
        return false;
    }

    // الحصول على قائمة عطور السلة
    public List<Perfume> getCartList() {
        return cartList;
    }
}
