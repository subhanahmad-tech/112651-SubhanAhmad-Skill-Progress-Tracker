package com.example.myskilltracker;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RoadmapActivity extends AppCompatActivity {

    private EditText searchInput;
    private TextView roadmapContent;
    private Button searchBtn;
    private final ExecutorService executorService = Executors.newSingleThreadExecutor();
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    private final Map<String, String> roadmapData = new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_roadmap);

        searchInput = findViewById(R.id.roadmapSearch);
        roadmapContent = findViewById(R.id.roadmapContent);
        searchBtn = findViewById(R.id.searchBtn);

        setupMockData();

        searchBtn.setOnClickListener(v -> {
            String query = searchInput.getText().toString().trim().toLowerCase();
            if (!query.isEmpty()) {
                fetchRoadmapFromAPI(query);
            } else {
                Toast.makeText(this, "Enter a skill name", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void setupMockData() {
        roadmapData.put("java", "Java Programming Roadmap (Step-by-Step):\n" +
                "Step 1: Java Basics - Syntax, Variables, Data Types.\n" +
                "Step 2: Control Flow - If-else, Switch, Loops (For, While, Do-while).\n" +
                "Step 3: Object-Oriented Programming (OOP) - Classes, Objects, Inheritance, Polymorphism, Abstraction, Encapsulation.\n" +
                "Step 4: Exception Handling - Try-catch, Throw, Throws, Custom Exceptions.\n" +
                "Step 5: Java Collections Framework - List, Set, Map, Queue.\n" +
                "Step 6: Multithreading and Concurrency.\n" +
                "Step 7: Java I/O and File Handling.\n" +
                "Step 8: JDBC - Connecting Java with Databases.\n" +
                "Step 9: Frameworks - Learn Spring Boot, Hibernate, or Android Development.");

        roadmapData.put("android", "Android Development Roadmap:\nStep 1: Java/Kotlin basics.\nStep 2: Android Studio & UI Design.\nStep 3: Activities, Fragments, Intents.\nStep 4: API Integration (Retrofit).\nStep 5: Databases (Room).\nStep 6: MVVM & Compose.");
        
        roadmapData.put("python", "Python Roadmap:\nStep 1: Basics (Syntax, Data Types).\nStep 2: Control Flow & Loops.\nStep 3: Functions & Modules.\nStep 4: OOP Concepts.\nStep 5: Libraries (NumPy, Pandas).\nStep 6: Frameworks (Django/Flask).");
        
        roadmapData.put("c++", "C++ Programming Roadmap:\nStep 1: Basics (Syntax, Variables).\nStep 2: Control Flow (If, Loops).\nStep 3: Functions & Arrays.\nStep 4: Pointers & Memory Management.\nStep 5: OOPs (Classes, Inheritance).\nStep 6: STL (Standard Template Library).\nStep 7: Data Structures & Algorithms.");
        
        roadmapData.put("c#", "C# (.NET) Roadmap:\nStep 1: C# Syntax & Basics.\nStep 2: OOP Principles.\nStep 3: Collections & LINQ.\nStep 4: .NET Core / .NET 6+.\nStep 5: ASP.NET Core for Web or Unity for Games.\nStep 6: Entity Framework Core (Database).");
        
        roadmapData.put("javascript", "JavaScript Roadmap:\nStep 1: Syntax & Variables.\nStep 2: Functions & ES6 Features.\nStep 3: DOM Manipulation.\nStep 4: Async JS (Promises, Async/Await).\nStep 5: Frontend Frameworks (React/Vue).\nStep 6: Node.js for Backend.");
        
        roadmapData.put("flutter", "Flutter Roadmap:\nStep 1: Dart Language Basics.\nStep 2: Widgets (Stateless & Stateful).\nStep 3: Layouts & Navigation.\nStep 4: State Management (Provider/Bloc).\nStep 5: API Integration & Firebase.");
        
        roadmapData.put("e-commerce", "E-commerce Roadmap:\nStep 1: Niche Research.\nStep 2: Platform Selection (Shopify/Woo).\nStep 3: Store Setup & UX Design.\nStep 4: Payments & Logistics.\nStep 5: Marketing & SEO.");

        roadmapData.put("c", "C Language Roadmap:\nStep 1: Basic Syntax.\nStep 2: Data Types & Operators.\nStep 3: Control Statements.\nStep 4: Functions & Scope.\nStep 5: Arrays & Strings.\nStep 6: Pointers & Structures.\nStep 7: File Handling.");
    }

    private void fetchRoadmapFromAPI(String skill) {
        roadmapContent.setText("Fetching " + skill + " roadmap...");
        executorService.execute(() -> {
            try {
                Thread.sleep(1000); 
                String result = roadmapData.getOrDefault(skill, "No roadmap found for '" + skill + "'. Try: Java, Android, Python, C++, etc.");
                mainHandler.post(() -> roadmapContent.setText(result));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
    }
}
