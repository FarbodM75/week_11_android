package com.example.week_11_android;


import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MatchesFragment extends Fragment {

    private RecyclerView recyclerView;
    private MatchAdapter adapter;
    private Repository<Match> repository;
    private SearchView searchView;
    private Button btnSort;
    // Loads data from the Repository<T> for that type
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_list, container, false);

        recyclerView = view.findViewById(R.id.recyclerView);
        searchView = view.findViewById(R.id.searchView);
        btnSort = view.findViewById(R.id.btnSort);

        repository = new Repository<>();
        DataProvider.createSampleMatches().forEach(repository::add);

        adapter = new MatchAdapter(repository.getAll());
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(adapter);

        setupSearch();
        setupSort();

        return view;
    }
    // A method for setting up SearchView to filter data with a lambda
    private void setupSearch() {
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) { return false; }

            @Override
            public boolean onQueryTextChange(String newText) {
                if(TextUtils.isEmpty(newText)) {
                    adapter.updateData(repository.getAll());
                } else {
                    List<Match> filtered = repository.filter(m ->
                            m.getName().toLowerCase().contains(newText.toLowerCase()));
                    adapter.updateData(filtered);
                }
                return true;
            }
        });
    }
    // A method for setting up Sort button to sort the list with a lambda
    private void setupSort() {
        btnSort.setOnClickListener(v -> {
            repository.sort((m1, m2) -> m1.getDate().compareTo(m2.getDate()));
            adapter.updateData(repository.getAll());
        });
    }
}