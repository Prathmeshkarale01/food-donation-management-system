package com.example.foodwise;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.List;

public class History extends AppCompatActivity {
    FirebaseFirestore database = FirebaseFirestore.getInstance();
    RecyclerView productView;
    List<ModelClass> modelClassList;
    AllfoodAdapter foodAdapter;
    RecyclerView recyclerView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        database =FirebaseFirestore.getInstance();

        recyclerView=findViewById(R.id.allrec);
        recyclerView.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        ;

        modelClassList = new ArrayList<>();
        foodAdapter = new AllfoodAdapter(getApplicationContext(),modelClassList);
        recyclerView.setAdapter(foodAdapter);


        //if (type != null && type.equalsIgnoreCase("Email")) {
        database.collection("Donate")
                .get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()) {
                            for (QueryDocumentSnapshot document : task.getResult()) {
                                ModelClass feedmodel = document.toObject(ModelClass.class);
                                modelClassList.add(feedmodel);
                                // product_adapter.notifyDataSetChanged();
                                foodAdapter.notifyDataSetChanged();
                            }
                        } else {
                            Toast.makeText(getApplication(), "Error", Toast.LENGTH_SHORT).show();
                        }
                    }

                });




    }
}