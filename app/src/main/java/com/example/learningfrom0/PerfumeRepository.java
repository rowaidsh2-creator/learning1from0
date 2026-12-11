package com.example.learningfrom0;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

// صنف الحفظ المحلي لضمان بقاء العطور المضافة دائمياً على الهاتف حتى بدون إنترنت
public class PerfumeRepository {

    private static final String PREF_NAME = "AuraPerfumesCache";
    private static final String KEY_PERFUMES = "custom_perfumes_json";

    public static void saveCustomPerfumeLocal(Context context, Perfume perfume) {
        List<Perfume> list = getLocalPerfumes(context);
        list.add(0, perfume);

        try {
            JSONArray array = new JSONArray();
            for (Perfume p : list) {
                JSONObject obj = new JSONObject();
                obj.put("name", p.getName());
                obj.put("brand", p.getBrand());
                obj.put("price", p.getPrice());
                obj.put("rating", p.getRating());
                obj.put("description", p.getDescription());
                array.put(obj);
            }

            SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
            prefs.edit().putString(KEY_PERFUMES, array.toString()).apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<Perfume> getLocalPerfumes(Context context) {
        List<Perfume> list = new ArrayList<>();
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        String json = prefs.getString(KEY_PERFUMES, null);
        if (json == null) return list;

        try {
            JSONArray array = new JSONArray(json);
            for (int i = 0; i < array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);
                String name = obj.getString("name");
                String brand = obj.getString("brand");
                double price = obj.getDouble("price");
                double rating = obj.getDouble("rating");
                String description = obj.optString("description", "");

                Perfume perfume = new Perfume(name, brand, price, description, rating, R.drawable.perfume_aura);
                list.add(perfume);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
