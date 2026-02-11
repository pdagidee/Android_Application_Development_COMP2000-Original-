package com.example.comp2000_cw2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

class MenuListItem {
    int image_path;

    String menu_title;

    String menu_price;

    MenuListItem(int image_path, String menu_title, String menu_price){
        this.image_path = image_path;
        this.menu_title = menu_title;
        this.menu_price = menu_price;
    }
}
public class GuestMenuItemAdapter extends RecyclerView.Adapter<GuestMenuItemAdapter.MenuListItemViewHolder> {


    private Context context;
    private List<MenuListItem> menuList;

    private OnItemClickListener <MenuListItem> listener;


    public GuestMenuItemAdapter(Context context, List<MenuListItem> menuList, OnItemClickListener<MenuListItem> listener){
        this.context = context;
        this.menuList = menuList;
        this.listener = listener;

    }

     static class MenuListItemViewHolder extends RecyclerView.ViewHolder {

        ImageView menuImageView;
        TextView titleTextView;
        TextView priceTextView;

        public MenuListItemViewHolder (@NonNull View menuitemView) {
            super(menuitemView);
            menuImageView = menuitemView.findViewById(R.id.menu_item_layout_icon2);
            titleTextView = menuitemView.findViewById(R.id.guest_res_item_title_layout);
            priceTextView = menuitemView.findViewById(R.id.guest_res_item_layout);
        }

    }

    @NonNull
    @Override
    public MenuListItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType){
        View view = LayoutInflater.from(context).inflate(R.layout.guest_menu_item_layout, parent,false);
        return new MenuListItemViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MenuListItemViewHolder holder, int position){

        //Get current item
       MenuListItem menulistitem = menuList.get(position);

        // Bind data to the view
        holder.menuImageView.setImageResource(menulistitem.image_path);
        holder.titleTextView.setText(menulistitem.menu_title);
        holder.priceTextView.setText(menulistitem.menu_price);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(menulistitem);
            }

        });
    }

    // Return the size of dataset
    @Override
    public int getItemCount(){
        return menuList.size();
    }


}
