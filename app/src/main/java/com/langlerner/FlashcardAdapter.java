package com.langlerner;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.example.langapp.R;
import com.example.langapp.db.Word;

import java.util.ArrayList;
import java.util.List;

public class FlashcardAdapter extends RecyclerView.Adapter<FlashcardAdapter.CardHolder> {

    private List<Word> items = new ArrayList<>();

    @Override
    public CardHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_flashcard, parent, false);
        return new CardHolder(v);
    }

    @Override
    public void onBindViewHolder(CardHolder holder, int position) {
        Word w = items.get(position);
        holder.front.setText(w.word);
        holder.back.setText(w.translation + "\n\n" + w.example);
        holder.card.setOnClickListener(v -> {
            // flip effect: toggle visibility
            if (holder.front.getVisibility() == View.VISIBLE) {
                holder.front.setVisibility(View.GONE);
                holder.back.setVisibility(View.VISIBLE);
            } else {
                holder.front.setVisibility(View.VISIBLE);
                holder.back.setVisibility(View.GONE);
            }
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public void setItems(List<Word> list) {
        items = list;
        notifyDataSetChanged();
    }

    static class CardHolder extends RecyclerView.ViewHolder {
        CardView card;
        TextView front, back;
        public CardHolder(View itemView) {
            super(itemView);
            card = itemView.findViewById(R.id.card);
            front = itemView.findViewById(R.id.card_front);
            back = itemView.findViewById(R.id.card_back);
        }
    }
}

