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

public class AllFood extends AppCompatActivity {
    FirebaseFirestore database = FirebaseFirestore.getInstance();
    RecyclerView productView;
    List<ModelClass> modelClassList;
    FoodAdapter foodAdapter;
    RecyclerView recyclerView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_all_food);

        database =FirebaseFirestore.getInstance();

        recyclerView=findViewById(R.id.allrec);
        recyclerView.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        ;

        modelClassList = new ArrayList<>();
        foodAdapter = new FoodAdapter(getApplicationContext(),modelClassList);
        recyclerView.setAdapter(foodAdapter);


        //if (type != null && type.equalsIgnoreCase("Email")) {
        database.collection("Donate").whereEqualTo("accptedBy","")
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