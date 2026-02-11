package com.example.comp2000_cw2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

class ResListItem {
    String res_status;

    String res_name;

    String res_date;

    ResListItem(String res_status, String res_name, String res_date){
        this.res_status = res_status;
        this.res_name = res_name;
        this.res_date = res_date;
    }
}
public class GuestResItemAdapter extends RecyclerView.Adapter<GuestResItemAdapter.ResListItemViewHolder>{

    private Context context;
    private List<ResListItem> resList;

    private OnItemClickListener <ResListItem> listener;


    public GuestResItemAdapter(Context context
            , List<ResListItem> resList, OnItemClickListener<ResListItem> listener){
        this.context = context;
        this.resList = resList;
        this.listener = listener;

    }

    class ResListItemViewHolder extends RecyclerView.ViewHolder {

        TextView resTextView;
        TextView titleTextView;
        TextView timeTextView;

        public ResListItemViewHolder(@NonNull View resitemView) {
            super(resitemView);
            resTextView = resitemView.findViewById(R.id.guest_res_status_layout);
            titleTextView = resitemView.findViewById(R.id.guest_res_item_title_layout);
            timeTextView = resitemView.findViewById(R.id.guest_res_date_layout);
        }

    }

    @NonNull
    @Override
    public GuestResItemAdapter.ResListItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType){
        View view = LayoutInflater.from(context).inflate(R.layout.guest_res_item_layout, parent,false);
        return new GuestResItemAdapter.ResListItemViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GuestResItemAdapter.ResListItemViewHolder holder, int position){

        //Get current item
        ResListItem reslistitem = resList.get(position);

        // Bind data to the view
        holder.resTextView.setText(reslistitem.res_status);
        holder.titleTextView.setText(reslistitem.res_name);
        holder.timeTextView.setText(reslistitem.res_date);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(reslistitem);
            }

        });
    }

    // Return the size of dataset
    @Override
    public int getItemCount(){
        return resList.size();
    }
}
