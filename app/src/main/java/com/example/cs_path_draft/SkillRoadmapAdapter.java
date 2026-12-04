package com.example.cs_path_draft;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cs_path_draft.models.Roadmap;

import java.util.List;

public class SkillRoadmapAdapter
        extends RecyclerView.Adapter<SkillRoadmapAdapter.RoadmapHolder> {

    public interface OnRoadmapClickListener {
        void onRoadmapClick(Roadmap roadmap);
    }

    private final List<Roadmap> roadmaps;
    private final OnRoadmapClickListener listener;
    private final String roadmapSubtitle;

    // Original constructor.
    // Keeps existing Matching Mode code compatible.
    public SkillRoadmapAdapter(
            List<Roadmap> roadmaps,
            OnRoadmapClickListener listener) {

        this(roadmaps, listener, "Skill learning roadmap");
    }

    // Additional constructor for Discovery Mode.
    public SkillRoadmapAdapter(
            List<Roadmap> roadmaps,
            OnRoadmapClickListener listener,
            String roadmapSubtitle) {

        this.roadmaps = roadmaps;
        this.listener = listener;
        this.roadmapSubtitle =
                roadmapSubtitle == null
                        ? "Skill learning roadmap"
                        : roadmapSubtitle;
    }

    @NonNull
    @Override
    public RoadmapHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(
                parent.getContext()
        ).inflate(
                R.layout.item_skill_roadmap,
                parent,
                false
        );

        return new RoadmapHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull RoadmapHolder holder,
            int position) {

        Roadmap roadmap = roadmaps.get(position);

        // Skill name
        holder.name.setText(
                roadmap.getName()
        );

        // Related career roadmap label
        holder.subtitle.setText(
                roadmapSubtitle
        );

        // Actual skill description from CSPath
        holder.description.setText(
                roadmap.getDescription()
        );

        // Open the learning resource
        holder.openButton.setOnClickListener(v -> {

            if (listener != null) {
                listener.onRoadmapClick(roadmap);
            }
        });

        // Entire card is also clickable
        holder.itemView.setOnClickListener(v -> {

            if (listener != null) {
                listener.onRoadmapClick(roadmap);
            }
        });
    }

    @Override
    public int getItemCount() {
        return roadmaps.size();
    }

    static class RoadmapHolder
            extends RecyclerView.ViewHolder {

        TextView name;
        TextView subtitle;
        TextView description;

        ImageButton openButton;

        RoadmapHolder(@NonNull View itemView) {
            super(itemView);

            name = itemView.findViewById(
                    R.id.tvSkillRoadmapName
            );

            subtitle = itemView.findViewById(
                    R.id.tvSkillRoadmapSubtitle
            );

            description = itemView.findViewById(
                    R.id.tvSkillRoadmapDescription
            );

            openButton = itemView.findViewById(
                    R.id.btnOpenSkillRoadmap
            );
        }
    }
}
