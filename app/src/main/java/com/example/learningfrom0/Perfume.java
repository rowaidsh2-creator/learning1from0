package com.example.learningfrom0;

public class Perfume {
    private String name;       // اسم العطر (مثل Aura Gold)
    private String brand;      // الشركة العالمية (مثل شانيل، ديور، إلخ)
    private double price;      // سعر العطر
    private String description;// وصف العطر ومكوناته
    private double rating;     // تقييم العطر
    private int imageResId;    // معرّف صورة العطر (معرف الـ drawable)
    private int quantity = 1;  // كمية العطر المطلوبة (الافتراضي 1)

    // المُشيد الأساسي مع الصورة
    public Perfume(String name, String brand, double price, String description, double rating, int imageResId) {
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.description = description;
        this.rating = rating;
        this.imageResId = imageResId;
        this.quantity = 1;
    }

    // مُشيد بدون صورة (يستخدم صورة افتراضية)
    public Perfume(String name, String brand, double price, String description, double rating) {
        this(name, brand, price, description, rating, R.drawable.perfume_aura);
    }

    // دالة للحصول على اسم العطر
    public String getName() {
        return name;
    }

    // دالة للحصول على اسم الماركة/الشركه العالمية
    public String getBrand() {
        return brand;
    }

    // دالة للحصول على سعر العطر
    public double getPrice() {
        return price;
    }

    // دالة للحصول على التقييم
    public double getRating() {
        return rating;
    }

    // دالة للحصول على وصف العطر
    public String getDescription() {
        return description;
    }

    // دالة للحصول على صورة العطر
    public int getImageResId() {
        return imageResId;
    }

    // دالة للحصول على الكمية
    public int getQuantity() {
        return quantity;
    }

    // ==========================================
    // دوال لتعديل البيانات (Setters)
    // ==========================================

    public void setName(String name) {
        this.name = name;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public void setImageResId(int imageResId) {
        this.imageResId = imageResId;
    }

    public void setQuantity(int quantity) {
        this.quantity = Math.max(1, quantity);
    }
}
