package com.example.foodwise;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

import java.util.List;

public class AllfoodAdapter extends RecyclerView.Adapter<AllfoodAdapter.ViewHolder>{
    private Context context;
    private List<ModelClass> modelClassList;

    public AllfoodAdapter(Context context, List<ModelClass> modelClassList) {
        this.context = context;
        this.modelClassList = modelClassList;
    }

    @NonNull
    @Override
    public AllfoodAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new AllfoodAdapter.ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.allfood, parent, false));

    }

    @Override
    public void onBindViewHolder(@NonNull AllfoodAdapter.ViewHolder holder, int position) {
        holder.name.setText(modelClassList.get(position).getName());
        holder.item.setText(modelClassList.get(position).getFooditem());
        holder.number.setText(modelClassList.get(position).getPhone());
    }

    @Override
    public int getItemCount() {
        return modelClassList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder implements OnMapReadyCallback {
        TextView name,item,number;

        private GoogleMap googleMap;
        private MapView mapView;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            name = itemView.findViewById(R.id.name);
            item=itemView.findViewById(R.id.fooditem);
            number=itemView.findViewById(R.id.nphone);
            mapView = itemView.findViewById(R.id.mapView);
            mapView.onCreate(null);
            mapView.getMapAsync(this);
        }

        public void bindData(ModelClass location) {
            // Use the location data to set up the map marker or other map interactions
            if (googleMap != null) {
                LatLng latLng = new LatLng(location.getLocation().getLatitude(), location.getLocation().getLongitude());
                googleMap.addMarker(new MarkerOptions().position(latLng).title("Location Marker"));
                googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(latLng, 15));
            }
        }
        @Override
        public void onMapReady(@NonNull GoogleMap googleMap) {
            this.googleMap = googleMap;
            ModelClass location = modelClassList.get(getAdapterPosition());
            bindData(location);

        }
    }
}
