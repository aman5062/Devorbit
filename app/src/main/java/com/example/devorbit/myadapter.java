package com.example.devorbit;


import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;

public class myadapter extends FirebaseRecyclerAdapter<model,myadapter.myviewholder> {


    public myadapter(@NonNull FirebaseRecyclerOptions<model> options) {
        super(options);
    }

    @Override
    protected void onBindViewHolder(@NonNull myviewholder holder, int position, @NonNull model model) {
        holder.title.setText(model.getTitle());
        holder.disc.setText(model.getDiscription());
        Glide.with(holder.image.getContext())
                .load(model.getImage())
                .centerCrop()
                .into(holder.image);
        holder.watchnow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(holder.watchnow.getContext(), videoplayer.class);
                intent.putExtra("Title",model.getTitle());
                intent.putExtra("Discription",model.getDiscription());
                intent.putExtra("Videourl",model.getVideo().toString());
                holder.watchnow.getContext().startActivity(intent);

            }
        });
    }

    @NonNull
    @Override
    public myviewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.video_design,parent,false);
        return new  myviewholder(view);
    }

    class myviewholder extends RecyclerView.ViewHolder{
        TextView title,disc;
        ImageView image;
        Button watchnow;

        public myviewholder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.image);
            title = itemView.findViewById(R.id.title);
            disc = itemView.findViewById(R.id.disc);
            watchnow = itemView.findViewById(R.id.watchnow);
        }
    }
}
