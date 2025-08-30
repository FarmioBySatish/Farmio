package com.material3.playground;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import java.util.List;

/**
 * Adapter for the RecyclerView in MainActivity.
 * It displays a list of showcases and handles navigation to them.
 */
public class ShowcaseAdapter extends RecyclerView.Adapter<ShowcaseAdapter.ShowcaseViewHolder> {

    private final List<ShowcaseItem> showcaseItems;
    private final Context context;

    public ShowcaseAdapter(Context context, List<ShowcaseItem> showcaseItems) {
        this.context = context;
        this.showcaseItems = showcaseItems;
    }

    @NonNull
    @Override
    public ShowcaseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_showcase, parent, false);
        return new ShowcaseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ShowcaseViewHolder holder, int position) {
        ShowcaseItem item = showcaseItems.get(position);
        holder.title.setText(item.getTitle());

        holder.cardView.setOnClickListener(v -> {
            if (item.getActivityClass() != null) {
                Intent intent = new Intent(context, item.getActivityClass());
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return showcaseItems.size();
    }

    /**
     * ViewHolder for a showcase item.
     */
    static class ShowcaseViewHolder extends RecyclerView.ViewHolder {
        final MaterialCardView cardView;
        final TextView title;

        ShowcaseViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = (MaterialCardView) itemView;
            title = itemView.findViewById(R.id.showcase_title);
        }
    }
}
