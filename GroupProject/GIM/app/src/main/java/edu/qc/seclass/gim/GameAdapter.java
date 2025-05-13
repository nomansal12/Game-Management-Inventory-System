package edu.qc.seclass.gim;

import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class GameAdapter extends RecyclerView.Adapter<GameAdapter.GameViewHolder> {

    private List<Game> gameList;

    public GameAdapter(List<Game> gameList) {
        this.gameList = gameList;
    }



    public void setVideoList(List<Game> gameList) {
        this.gameList = gameList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public GameViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_video, parent, false);
        return new GameViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull GameViewHolder holder, int position) {
        Game currentGame = gameList.get(position);

        if(currentGame instanceof Video) {
            holder.gameNameTextView.setText(currentGame.getName());
            holder.platformTextView.setText("Video Game");
        }

        if(currentGame instanceof Card) {
            holder.gameNameTextView.setText(currentGame.getName());
            holder.platformTextView.setText("Card Game");
        }

        if(currentGame instanceof Board) {
            holder.gameNameTextView.setText(currentGame.getName());
            holder.platformTextView.setText("Board Game");
        }

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), GameDetailActivity.class);

            if(currentGame instanceof Video) {
                Log.d("VideoClick", "Video clicked: " + currentGame.getName() + ", ID: " + ((Video) currentGame).getVideoId());
                intent.putExtra("gameId", ((Video) currentGame).getVideoId());
                intent.putExtra("gameType", "video");
            }

            if(currentGame instanceof Card) {
                Log.d("VideoClick", "Card clicked: " + currentGame.getName() + ", ID: " + ((Card) currentGame).getCardId());
                intent.putExtra("gameId", ((Card) currentGame).getCardId());
                intent.putExtra("gameType", "card");
            }

            if(currentGame instanceof Board) {
                Log.d("VideoClick", "Board clicked: " + currentGame.getName() + ", ID: " + ((Board) currentGame).getBoardId());
                intent.putExtra("gameId", ((Board) currentGame).getBoardId());
                intent.putExtra("gameType", "board");
            }

            v.getContext().startActivity(intent);

        });
    }

    @Override
    public int getItemCount() {
        return gameList.size();
    }

    public static class GameViewHolder extends RecyclerView.ViewHolder {
        TextView gameNameTextView;
        TextView platformTextView;

        public GameViewHolder(@NonNull View itemView) {
            super(itemView);
            gameNameTextView = itemView.findViewById(R.id.videoNameTextView);
            platformTextView = itemView.findViewById(R.id.platformTextView);
        }
    }
}