package com.example.comp2000_cw2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

class StaffResListItem {
    String res_status;

    String res_name;

    String res_date;

    StaffResListItem(String res_status, String res_name, String res_date){
        this.res_status = res_status;
        this.res_name = res_name;
        this.res_date = res_date;
    }
}
public class StaffResItemAdapter extends RecyclerView.Adapter<StaffResItemAdapter.StaffResListItemViewHolder>{

    private Context context;
    private List<StaffResListItem> staffResList;

    private OnItemClickListener <StaffResListItem> listener;


    public StaffResItemAdapter(Context context
            , List<StaffResListItem> staffResList, OnItemClickListener <StaffResListItem> listener){
        this.context = context;
        this.staffResList = staffResList;
        this.listener = listener;

    }

    class StaffResListItemViewHolder extends RecyclerView.ViewHolder {

        TextView statusTextView;
        TextView titleTextView;
        TextView dateTextView;

        public StaffResListItemViewHolder(@NonNull View resitemView) {
            super(resitemView);
            statusTextView = resitemView.findViewById(R.id.staff_res_status_layout);
            titleTextView = resitemView.findViewById(R.id.staff_res_item_title_layout);
            dateTextView = resitemView.findViewById(R.id.staff_res_date_layout);
        }

    }

    @NonNull
    @Override
    public StaffResItemAdapter.StaffResListItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType){
        View view = LayoutInflater.from(context).inflate(R.layout.staff_res_item_layout, parent,false);
        return new StaffResItemAdapter.StaffResListItemViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StaffResItemAdapter.StaffResListItemViewHolder holder, int position){

        //Get current item
        StaffResListItem staffreslistitem = staffResList.get(position);

        // Bind data to the view
        holder.statusTextView.setText(staffreslistitem.res_status);
        holder.titleTextView.setText(staffreslistitem.res_name);
        holder.dateTextView.setText(staffreslistitem.res_date);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(staffreslistitem);
            }

        });
    }

    // Return the size of dataset
    @Override
    public int getItemCount(){
        return staffResList.size();
    }
}
