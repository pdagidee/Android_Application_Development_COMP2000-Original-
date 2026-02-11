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

class StaffMenuListItem {
    int image_path;

    String menu_title;

    String menu_price;

    StaffMenuListItem(int image_path, String menu_title, String menu_price){
        this.image_path = image_path;
        this.menu_title = menu_title;
        this.menu_price = menu_price;
    }
}
public class StaffMenuItemAdapter extends RecyclerView.Adapter<StaffMenuItemAdapter.StaffMenuListItemViewHolder>{

    private Context context;
    private List<StaffMenuListItem> staffMenuList;

    private OnItemClickListener<StaffMenuListItem> listener;


    public StaffMenuItemAdapter(Context context, List<StaffMenuListItem> staffMenuList, OnItemClickListener<StaffMenuListItem> listener){
        this.context = context;
        this.staffMenuList = staffMenuList;
        this.listener = listener;

    }

    class StaffMenuListItemViewHolder extends RecyclerView.ViewHolder {

        ImageView menuImageView;
        TextView titleTextView;
        TextView priceTextView;

        public StaffMenuListItemViewHolder (@NonNull View menuitemView) {
            super(menuitemView);
            menuImageView = menuitemView.findViewById(R.id.menu_item_layout_icon);
            titleTextView = menuitemView.findViewById(R.id.staff_menu_item_layout_title);
            priceTextView = menuitemView.findViewById(R.id.menu_item_layout_price);
        }

    }

    @NonNull
    @Override
    public StaffMenuItemAdapter.StaffMenuListItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType){
        View view = LayoutInflater.from(context).inflate(R.layout.staff_menu_item_layout, parent,false);
        return new StaffMenuItemAdapter.StaffMenuListItemViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StaffMenuItemAdapter.StaffMenuListItemViewHolder holder, int position){

        //Get current item
        StaffMenuListItem staffmenulistitem = staffMenuList.get(position);

        // Bind data to the view
        holder.menuImageView.setImageResource(staffmenulistitem.image_path);
        holder.titleTextView.setText(staffmenulistitem.menu_title);
        holder.priceTextView.setText(staffmenulistitem.menu_price);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(staffmenulistitem);
            }

        });
    }

    // Return the size of dataset
    @Override
    public int getItemCount(){
        return staffMenuList.size();
    }
}
