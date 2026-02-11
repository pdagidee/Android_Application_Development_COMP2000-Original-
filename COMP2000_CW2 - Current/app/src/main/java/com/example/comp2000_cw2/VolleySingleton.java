package com.example.comp2000_cw2;

import android.content.Context;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.Volley;

// Creating Singleton for Volley Request Queue
public class VolleySingleton {
     private static VolleySingleton instance;
     private static RequestQueue requestQueue;
     private static Context ctx;

     // Private constructor for VolleySingleton Class
     private VolleySingleton(Context context){
         ctx = context.getApplicationContext();
         requestQueue = getRequestQueue();
     }

     // Public method to get one instance
    public static synchronized VolleySingleton getInstance(Context context){
         if (instance == null) {
             instance = new VolleySingleton(context);
         }
         return instance;
    }

    // Method to create a request queue using lazy instantiation
    public static RequestQueue getRequestQueue() {
         if (requestQueue == null){
             requestQueue = Volley.newRequestQueue(ctx);
         }
         return requestQueue;
    }

    // Method to add things to request queue
    public <T> void addToRequestQueue(Request<T> req) {
         getRequestQueue().add(req);
    }

}
