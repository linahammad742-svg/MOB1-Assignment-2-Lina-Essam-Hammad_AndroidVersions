package com.example.androidversions;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.text.Normalizer;
import java.util.Collections;
import java.util.List;

public class AndroidVersionAdapter extends RecyclerView.Adapter<AndroidVersionAdapter.VersionViewHolder> {

    private List<AndroidVersion> versionList;

    public AndroidVersionAdapter(List<AndroidVersion> versionList) {
        this.versionList = versionList;
    }

    @NonNull
    @Override
    public VersionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_android_version, parent, false);

        return new VersionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VersionViewHolder holder, int position) {

        AndroidVersion version = versionList.get(position);

        holder.ivLogo.setImageResource(version.getImageResId());

        holder.tvCodeName.setText(version.getCodeName());

        holder.tvVersion.setText("Version: " + version.getVersion());

        // Alternate row colors
        if (position % 2 == 0) {
            holder.cardView.setCardBackgroundColor(
                    android.graphics.Color.WHITE);
        } else {
            holder.cardView.setCardBackgroundColor(
                    android.graphics.Color.rgb(232, 237, 245));
        }

        // Handle item clicks
        holder.itemView.setOnClickListener(v -> {

            Toast.makeText(
                    v.getContext(),
                    "You selected: " + version.getCodeName()
                            + " (" + version.getVersion() + ")",
                    Toast.LENGTH_SHORT
            ).show();

        });
    }

    @Override
    public int getItemCount() {
        return versionList.size();
    }

    // Sort alphabetically (handles Éclair correctly)
    public void sortAlphabetically() {

        Collections.sort(versionList, (v1, v2) -> {

            String name1 = Normalizer.normalize(
                    v1.getCodeName(),
                    Normalizer.Form.NFD
            ).replaceAll("\\p{M}", "");

            String name2 = Normalizer.normalize(
                    v2.getCodeName(),
                    Normalizer.Form.NFD
            ).replaceAll("\\p{M}", "");

            return name1.compareToIgnoreCase(name2);
        });

        notifyDataSetChanged();
    }

    public static class VersionViewHolder extends RecyclerView.ViewHolder {

        ImageView ivLogo;
        TextView tvCodeName, tvVersion;
        CardView cardView;

        public VersionViewHolder(@NonNull View itemView) {
            super(itemView);

            ivLogo = itemView.findViewById(R.id.ivAndroidLogo);

            tvCodeName = itemView.findViewById(R.id.tvCodeName);

            tvVersion = itemView.findViewById(R.id.tvVersion);

            cardView = (CardView) itemView;
        }
    }
}
