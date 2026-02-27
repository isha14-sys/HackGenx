package com.mountreach.civicsan.fragment;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.mountreach.civicsan.R;
import com.mountreach.civicsan.CleanlinessActivity;
import com.mountreach.civicsan.ToiletDetailsActivity;
import com.mountreach.civicsan.adapter.ToiletAdapter;
import com.mountreach.civicsan.model.ToiletModel;

import java.util.ArrayList;

public class HomeFragment extends Fragment {

    RecyclerView recyclerView;
    ArrayList<ToiletModel> list;
    ToiletAdapter adapter;
    Button btnOpenLink, btnPriority;

    public HomeFragment() {
        super(R.layout.fragment_home);
    }

    @Override
    public void onViewCreated(@NonNull android.view.View view,
                              @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerView = view.findViewById(R.id.recyclerToilets);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        list = new ArrayList<>();
        adapter = new ToiletAdapter(list);
        recyclerView.setAdapter(adapter);

        addDummyToilets();
        enableSwipe();

        btnOpenLink = view.findViewById(R.id.btnOpenLink);
        btnOpenLink.setOnClickListener(v -> {
            try {
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse("https://swachhbharatmission.ddws.gov.in/"));
                startActivity(intent);
            } catch (Exception e) {
                Toast.makeText(getContext(), "No browser found", Toast.LENGTH_SHORT).show();
            }
        });

        btnPriority = view.findViewById(R.id.btnPriority);
        btnPriority.setOnClickListener(v ->
                startActivity(new Intent(getContext(), CleanlinessActivity.class)));
    }

    private void addDummyToilets() {

        list.clear();

        list.add(new ToiletModel("1",
                "Sipna CSE - Ground Floor - Men",
                "Ground Floor",
                "Needs Cleaning",
                20.8811196, 77.747167));

        list.add(new ToiletModel("2",
                "Sipna CSE - Ground Floor - Women",
                "Ground Floor",
                "Locked",
                20.8809069, 77.7475988));

        list.add(new ToiletModel("3",
                "Sipna CSE - 1st Floor - Men",
                "1st Floor",
                "No Water",
                20.9376, 77.7798));

        list.add(new ToiletModel("4",
                "Sipna CSE - 1st Floor - Women",
                "1st Floor",
                "Clean & Safe",
                20.9377, 77.7799));

        list.add(new ToiletModel("5",
                "Sipna CSE - 2nd Floor - Men",
                "2nd Floor",
                "Needs Cleaning",
                20.9380, 77.7800));

        list.add(new ToiletModel("6",
                "Sipna CSE - 2nd Floor - Women",
                "2nd Floor",
                "Clean & Safe",
                20.9382, 77.7802));

        adapter.notifyDataSetChanged();
    }

    private void enableSwipe() {

        ItemTouchHelper.SimpleCallback simpleCallback =
                new ItemTouchHelper.SimpleCallback(0,
                        ItemTouchHelper.LEFT | ItemTouchHelper.RIGHT) {

                    @Override
                    public boolean onMove(@NonNull RecyclerView recyclerView,
                                          @NonNull RecyclerView.ViewHolder viewHolder,
                                          @NonNull RecyclerView.ViewHolder target) {
                        return false;
                    }

                    @Override
                    public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder,
                                         int direction) {

                        int position = viewHolder.getAdapterPosition();
                        ToiletModel toilet = list.get(position);

                        if (direction == ItemTouchHelper.RIGHT) {

                            Intent intent = new Intent(getContext(),
                                    ToiletDetailsActivity.class);

                            intent.putExtra("name", toilet.getName());
                            intent.putExtra("location", toilet.getLocation());
                            intent.putExtra("status", toilet.getStatus());
                            intent.putExtra("lat", toilet.getLatitude());
                            intent.putExtra("lng", toilet.getLongitude());

                            startActivity(intent);

                            adapter.notifyItemChanged(position);

                        } else if (direction == ItemTouchHelper.LEFT) {

                            list.remove(position);
                            adapter.notifyItemRemoved(position);

                            Toast.makeText(getContext(),
                                    "Toilet removed",
                                    Toast.LENGTH_SHORT).show();
                        }
                    }
                };

        new ItemTouchHelper(simpleCallback)
                .attachToRecyclerView(recyclerView);
    }
}