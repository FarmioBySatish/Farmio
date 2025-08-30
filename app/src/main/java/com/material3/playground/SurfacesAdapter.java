package com.material3.playground;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

/**
 * A flexible adapter for showcasing items in either a list or a grid.
 * It uses a layout resource id passed in the constructor to determine which item layout to inflate.
 */
public class SurfacesAdapter extends RecyclerView.Adapter<SurfacesAdapter.SurfaceViewHolder> {

    private final List<SurfaceItem> items;
    private final int layoutId;

    public SurfacesAdapter(List<SurfaceItem> items, int layoutId) {
        this.items = items;
        this.layoutId = layoutId;
    }

    @NonNull
    @Override
    public SurfaceViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(layoutId, parent, false);
        return new SurfaceViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SurfaceViewHolder holder, int position) {
        SurfaceItem item = items.get(position);
        holder.bind(item);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    /**
     * A generic ViewHolder that can hold views for both list and grid items.
     */
    static class SurfaceViewHolder extends RecyclerView.ViewHolder {
        private final TextView title;
        private final TextView subtitle; // Can be null for grid items
        private final ImageView image; // Can be null for list items
        private final ImageView avatar; // Can be null for grid items

        public SurfaceViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.item_title);
            subtitle = itemView.findViewById(R.id.item_subtitle);
            image = itemView.findViewById(R.id.item_image);
            avatar = itemView.findViewById(R.id.item_avatar);
        }

        public void bind(SurfaceItem item) {
            if (title != null) {
                title.setText(item.getTitle());
            }
            if (subtitle != null) {
                subtitle.setText(item.getSubtitle());
            }
            // Use placeholder if a real image is not provided
            int imageRes = item.getImageResId() != 0 ? item.getImageResId() : R.drawable.placeholder_image;
            if (image != null) {
                image.setImageResource(imageRes);
            }
            if (avatar != null) {
                avatar.setImageResource(imageRes);
            }
        }
    }
}
