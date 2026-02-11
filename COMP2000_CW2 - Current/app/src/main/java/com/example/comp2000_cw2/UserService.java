package com.example.comp2000_cw2;

import com.android.volley.Request;

import android.content.Context;
import android.util.Log;

import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.List;

public class UserService {

    public interface UserCallback {
        void onSuccess(User user);
        void onError(String error);
    }

    interface ValidationCallback {
        void onValidated(boolean isValid);
    }

    public interface OperationCallback {
        void onSuccess (String message);
        void onError (String error);
    }

    public class UserResponse {
        private List<User> users;

        public List<User> getUsers() {
            return users;
        }

        public void setUsers(List<User> users) {
            this.users = users;
        }
    }

    private static final String BASE_URL = "http://10.240.72.69/comp2000/coursework";
    private static final Gson gson = new Gson();


    // Method to get all users (GET)
    public static void getAllUsers(Context context) {

        String url = BASE_URL + "/read_all_users/10925828";

        JsonObjectRequest request = new JsonObjectRequest(Request.Method.GET, url, null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            UserResponse usersResponse = gson.fromJson(response.toString(), UserResponse.class);

                            List<User> users = usersResponse.getUsers();


                            for (User user : users) {
                                Log.d("UserInfo", "First Name: " + user.getFirstname() + ", Last Name: " + user.getLastname() + ", Email: " + user.getEmail());
                            }
                        } catch (JsonSyntaxException e){
                            Log.e("Error: ", "JSON parsing error");
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        // Logging the error
                        Log.e("EmployeeError", "Error retrieving users: " + error.getMessage());
                    }
                }
        );

        VolleySingleton.getInstance(context).addToRequestQueue(request);

    }

    //Method to get one user specifically (GET)
    public static void getUserByUserName(Context context, User user, UserCallback callback) {
        String url = BASE_URL + "/read_user/10925828/" + user.getUsername();

        JsonObjectRequest request = new JsonObjectRequest(Request.Method.GET, url, null,
                new Response.Listener<JSONObject>() {
                    @Override
                    // Making a response for a successful callback
                    public void onResponse(JSONObject response) {

                        try {

                            Log.d("RAW JSON Response", "Response: " + response.toString());

                            JSONObject userObject = response.getJSONObject("user");

                            User user = gson.fromJson(userObject.toString(), User.class);

                            Log.d("UserInfo", "First Name: " + user.getFirstname() + ", Last Name: " + user.getLastname()+ ", Email: " + user.getEmail());
                            callback.onSuccess(user);
                        } catch (JSONException e) {
                            Log.e("UserError", "Error parsing JSON: " + e.getMessage());
                            callback.onError("Error parsing user data");
                            throw new RuntimeException(e);
                        }

                    }
                },
                new Response.ErrorListener() {
                    @Override
                    // Making a response for the error callback
                    public void onErrorResponse(VolleyError error) {

                        Log.e ("UserError", "Error retrieving user by ID: " + error.getMessage());
                        callback.onError(error.getMessage());
                    }
                }
        );
        VolleySingleton.getInstance(context).addToRequestQueue(request);
    }

    // Method to add a new employee
    public static void addUser(Context context, User newuser, OperationCallback callback) {
        String url = BASE_URL + "/create_user/10925828";
        String message = "User added successfully";

        try {
            String JsonBody = gson.toJson(newuser);
            Log.d("UserService", "Sending JSON: " + JsonBody);
            JsonObjectRequest request = new JsonObjectRequest(Request.Method.POST, url, new JSONObject(JsonBody),
                    new Response.Listener<JSONObject>() {
                        @Override
                        // Method for message in successful callback
                        public void onResponse(JSONObject response) {
                            String message = response.optString("message", "User added successfully");
                            Log.d("UserService", message);
                            callback.onSuccess(message);
                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        // Method for message in erroneous callback
                        public void onErrorResponse(VolleyError error) {
                            Log.e("UserError", "Error adding user: " + error.getMessage());
                            callback.onError(error.getMessage());
                        }
                    }
            );

            VolleySingleton.getInstance(context).addToRequestQueue(request);
        } catch (JSONException e) {
            Log.e ("UserError", "Invalid JSON format: " + e.getMessage());
        }
    }

    //Method to update an existing user
    public static void updateUser(Context context, User user, OperationCallback callback) {
        String url = BASE_URL + "/update_user/10925828/" + user.getUsername();
        String message = "User updated successfully";

        try {
            String JsonBody = gson.toJson(user);
            Log.d("UserService", "Sending JSON: " + JsonBody);

            JsonObjectRequest request = new JsonObjectRequest(Request.Method.PUT, url, new JSONObject(JsonBody),
                    new Response.Listener<JSONObject>() {
                @Override
                public void onResponse(JSONObject response) {
                    // Method to log successful callback
                    String message = response.optString("message", "User updated successfully");
                    Log.d("UserService", message);
                    callback.onSuccess(message);

                }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error){
                            String errorMessage = "Unknown error";

                            if (error.networkResponse != null) {
                                errorMessage = "Status Code: " + error.networkResponse.statusCode;
                                String responseBody = new String(error.networkResponse.data);
                                Log.e("UserError", "Error Body:"  + responseBody);
                            }

                            Log.e("UserError", "Error updating user: " + errorMessage);
                            callback.onError(errorMessage);
                        }
                    }
                    );
            VolleySingleton.getInstance(context).addToRequestQueue(request);
        } catch (JSONException e) {
            Log.e ("UserError", "Invalid JSON format: " + e.getMessage());
        }

    }

    //Method to delete an existing user
    public static void deleteUser(Context context, User user, OperationCallback callback) {
        String url = BASE_URL + "/delete_user/10925828/" + user.getUsername();
        String message = "User deleted successfully";

        try{
        String jsonBody = gson.toJson(user);

        JsonObjectRequest request = new JsonObjectRequest(Request.Method.DELETE, url, new JSONObject(jsonBody),
                new Response.Listener<JSONObject>() {
                    // Method to print message for successful callback
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("UserService", "User deleted successfully");
                        callback.onSuccess(message);

                    }
                },
                new Response.ErrorListener() {
            // Method to print message for erroneous callback
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("UserError", "Error deleting user: " + error.getMessage());
                        callback.onError(error.getMessage());
                    }
                }
        );

        VolleySingleton.getInstance(context).addToRequestQueue(request);

    } catch (JSONException e) {
            Log.d("JSON Exception", "Error");
        }
    }
}

