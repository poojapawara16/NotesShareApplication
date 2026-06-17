package com.example.notesshareapp;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.SearchView;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;

import adapters.NotesAdapter;

public class ViewNotesActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    SearchView searchView;
    Spinner filterSpinner;

    // DISPLAY LISTS
    ArrayList<String> titles, subjects, urls, docIds, userIds, categories;

    // ORIGINAL LISTS (IMPORTANT FOR FILTER FIX)
    ArrayList<String> allTitles, allSubjects, allUrls, allDocIds, allUserIds, allCategories;

    NotesAdapter adapter;
    FirebaseFirestore db;

    String selectedCategory = "All";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_notes);

        recyclerView = findViewById(R.id.recyclerView);
        searchView = findViewById(R.id.searchView);
        filterSpinner = findViewById(R.id.filterSpinner);

        // DISPLAY LISTS
        titles = new ArrayList<>();
        subjects = new ArrayList<>();
        urls = new ArrayList<>();
        docIds = new ArrayList<>();
        userIds = new ArrayList<>();
        categories = new ArrayList<>();

        // ORIGINAL LISTS
        allTitles = new ArrayList<>();
        allSubjects = new ArrayList<>();
        allUrls = new ArrayList<>();
        allDocIds = new ArrayList<>();
        allUserIds = new ArrayList<>();
        allCategories = new ArrayList<>();

        db = FirebaseFirestore.getInstance();

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new NotesAdapter(this, titles, subjects, urls, docIds, userIds, categories);
        recyclerView.setAdapter(adapter);

        // ✅ CATEGORY OPTIONS
        String[] options = {"All", "AI", "DSBDA", "SMA", "WT", "Internship"};

        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                options
        );

        filterSpinner.setAdapter(spinnerAdapter);

        // ✅ CATEGORY FILTER
        filterSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedCategory = options[position];
                applyFilters(searchView.getQuery().toString());
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // ✅ SEARCH FILTER
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) { return false; }

            @Override
            public boolean onQueryTextChange(String newText) {
                applyFilters(newText);
                return true;
            }
        });

        loadNotes();
    }

    // ✅ FIXED METHOD (MY NOTES + ALL NOTES)
    private void loadNotes() {

        String mode = getIntent().getStringExtra("mode");

        if (mode != null && mode.equals("my")) {

            String uid = FirebaseAuth.getInstance().getCurrentUser().getUid();

            db.collection("notes")
                    .whereEqualTo("user", uid)   // 🔥 ONLY MY NOTES
                    .get()
                    .addOnSuccessListener(this::setData);

        } else {

            db.collection("notes")
                    .get()   // 🔥 ALL NOTES
                    .addOnSuccessListener(this::setData);
        }
    }

    private void setData(QuerySnapshot snapshots) {

        // CLEAR ALL
        titles.clear();
        subjects.clear();
        urls.clear();
        docIds.clear();
        userIds.clear();
        categories.clear();

        allTitles.clear();
        allSubjects.clear();
        allUrls.clear();
        allDocIds.clear();
        allUserIds.clear();
        allCategories.clear();

        for (var doc : snapshots) {

            String t = doc.getString("title");
            String s = doc.getString("subject");
            String u = doc.getString("url");
            String id = doc.getId();
            String uid = doc.getString("user");
            String c = doc.getString("category");

            // ORIGINAL LIST
            allTitles.add(t);
            allSubjects.add(s);
            allUrls.add(u);
            allDocIds.add(id);
            allUserIds.add(uid);
            allCategories.add(c);

            // DISPLAY LIST
            titles.add(t);
            subjects.add(s);
            urls.add(u);
            docIds.add(id);
            userIds.add(uid);
            categories.add(c);
        }

        adapter.notifyDataSetChanged();
    }

    // ✅ FINAL FILTER (SEARCH + CATEGORY)
    private void applyFilters(String text) {

        ArrayList<String> ft = new ArrayList<>();
        ArrayList<String> fs = new ArrayList<>();
        ArrayList<String> fu = new ArrayList<>();
        ArrayList<String> fd = new ArrayList<>();
        ArrayList<String> fuids = new ArrayList<>();
        ArrayList<String> fc = new ArrayList<>();

        for (int i = 0; i < allTitles.size(); i++) {

            boolean matchesSearch =
                    allTitles.get(i).toLowerCase().contains(text.toLowerCase()) ||
                            allSubjects.get(i).toLowerCase().contains(text.toLowerCase());

            boolean matchesCategory =
                    selectedCategory.equals("All") ||
                            allCategories.get(i).equals(selectedCategory);

            if (matchesSearch && matchesCategory) {

                ft.add(allTitles.get(i));
                fs.add(allSubjects.get(i));
                fu.add(allUrls.get(i));
                fd.add(allDocIds.get(i));
                fuids.add(allUserIds.get(i));
                fc.add(allCategories.get(i));
            }
        }

        adapter.updateData(ft, fs, fu, fd, fuids, fc);
    }
}