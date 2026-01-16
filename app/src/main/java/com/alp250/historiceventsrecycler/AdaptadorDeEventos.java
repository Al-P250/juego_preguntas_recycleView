package com.alp250.historiceventsrecycler;

import static android.view.View.GONE;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.util.ArrayList;

public class AdaptadorDeEventos extends RecyclerView.Adapter<AdaptadorDeEventos.SostenDeVistas> {
   Context context;
   ArrayList<EventModel> events;

   ArrayList<Integer> cartasSelecciondas=new ArrayList<>();




    public AdaptadorDeEventos(Context context, ArrayList<EventModel> events) {
        this.context = context;
        this.events = events;
    }

    @NonNull
    @Override
    public AdaptadorDeEventos.SostenDeVistas onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater=LayoutInflater.from(context);
        View view=layoutInflater.inflate(R.layout.cv_row,parent,false);
        return new AdaptadorDeEventos.SostenDeVistas(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AdaptadorDeEventos.SostenDeVistas sosten, int position) {
        sosten.tvName.setText(events.get(position).getEventName());
        sosten.tvDate.setText(events.get(position).getEventDate());
        sosten.tvDate.setVisibility(GONE);
        sosten.tvLocation.setText(events.get(position).getEventLocation());
        if (cartasSelecciondas.contains(position)){
            sosten.tarjeta.setCardBackgroundColor(context.getResources().getColor(R.color.cafe2));
        }else {
            sosten.tarjeta.setCardBackgroundColor(context.getResources().getColor(R.color.cafe));
        }
        sosten.tarjeta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int pos = sosten.getBindingAdapterPosition();
                AlertDialog.Builder builder=new AlertDialog.Builder(context);
                LayoutInflater inflater=LayoutInflater.from(context);
                View alertPopUpView=inflater.inflate(R.layout.pop_up_activity, null);
                TextInputLayout tilIntento=alertPopUpView.findViewById(R.id.popUpTIL);
                String fecha=String.valueOf(sosten.tvDate.getText());
                builder.setTitle(sosten.tvName.getText())
                       .setView(alertPopUpView)
                       .setPositiveButton("Aceptar", ((dialog, which) -> {
                           String intento= String.valueOf(tilIntento.getEditText().getText());
                           if(fecha.equals(intento)) {
                               events.remove(pos);
                               cartasSelecciondas.clear();
                               notifyItemRemoved(pos);
                               notifyItemRangeChanged(pos, events.size());
                           }else {
                               if (!cartasSelecciondas.contains(pos)) {
                                   cartasSelecciondas.add(pos);
                               }
                               notifyItemChanged(pos);
                           }
                       }))
                       .create()
                       .show();

            }
        });
    }

    @Override
    public int getItemCount() {
        return events.size();
    }

    public static class SostenDeVistas extends RecyclerView.ViewHolder {
        TextView tvName,tvDate,tvLocation;
        CardView tarjeta;

        public SostenDeVistas(@NonNull View itemView) {
            super(itemView);
            tvName=itemView.findViewById(R.id.tvEventName);
            tvDate=itemView.findViewById(R.id.tvDate);
            tvLocation=itemView.findViewById(R.id.tvLocation);
            tarjeta=itemView.findViewById(R.id.tarjeta);


        }
    }
}
