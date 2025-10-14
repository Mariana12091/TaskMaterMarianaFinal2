package com.example.taskmatermariana;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;


public class TaskManagementActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task_management);


        List<TaskAdapter> tasks = new ArrayList<>();
        tasks.add(new TaskAdapter("Terminar informe de ventas", "Trabajo", 4.0f, true, false));
        tasks.add(new TaskAdapter("Llamar al médico", "Personal", 2.0f, true, true));
        tasks.add(new TaskAdapter("Estudiar Java/Android", "Estudio", 5.0f, false, false));
        tasks.add(new TaskAdapter("Comprar víveres", "Personal", 1.0f, false, true));
        tasks.add(new TaskAdapter("Diseñar UI de TaskMaster", "Trabajo", 3.0f, true, false));


        RecyclerView recyclerView = findViewById(R.id.recycler_tasks);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));


    }
}