
package edu.qc.seclass.gim;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import android.os.Handler;
import android.os.Looper;

public class CartItemAdapter extends RecyclerView.Adapter<CartItemAdapter.CartItemViewHolder> {

    private List<CartItem> cartItemList;
    private Context context; // Add context for layout inflation
    private static final ExecutorService databaseExecutor = Executors.newSingleThreadExecutor();
    private final Handler mainThreadHandler = new Handler(Looper.getMainLooper());
    private AppDatabase appDatabase;

    public CartItemAdapter(Context context, List<CartItem> cartItemList) {
        this.context = context;
        this.cartItemList = cartItemList;
        this.appDatabase = MainActivity.appDatabase;

    }

    public void setCartItemList(List<CartItem> cartItemList) {
        this.cartItemList = cartItemList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CartItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Use the context for layout inflation
        View itemView = LayoutInflater.from(context).inflate(R.layout.item_cart_item, parent, false);
        return new CartItemViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull CartItemViewHolder holder, int position) {

        CartItem currentItem = cartItemList.get(position);
        holder.quantityTextView.setText("Quantity: " + currentItem.getQuantity());

        //  Get the game name from the gameId.  This is now done asynchronously.
        databaseExecutor.execute(() -> {
            CartItem game = appDatabase.cartItemDao().getCartItemByGameId(currentItem.getGameId());
            String gameName = "Unknown Game";  // Default
            double itemPrice = 0.0; // Initialize price

            if (game != null) {
                //get video from game id
                Video video = appDatabase.videoDao().getVideoGameById(game.getGameId());
                if(video != null){
                    gameName = video.getName();
                    itemPrice = video.getPrice(); // Get the price from the Video object
                }

            }

            final String finalGameName = gameName; // effectively final for use in Runnable

            final double finalItemPrice = itemPrice; // effectively final for use in Runnable

            // Calculate item total
            double calculatedItemTotal = currentItem.getQuantity() * finalItemPrice;


            mainThreadHandler.post(() -> {
                holder.gameNameTextView.setText(finalGameName);
                // Set the item total text, formatted to two decimal places
                holder.itemTotalTextView.setText(String.format("Item Total: $%.2f", calculatedItemTotal));
            });


        });



        // Set click listener for the delete button
//        holder.deleteButton.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Log.d("CartItemClick", "Delete button clicked for Game ID: " + currentItem.getGameId());
//                // Remove the item from the database and the list
//                databaseExecutor.execute(() -> {
//                    appDatabase.cartItemDao().deleteCartItemsByGameId(String.valueOf(currentItem.getGameId())); //changed to string
//                    mainThreadHandler.post(() -> {
//                        cartItemList.remove(position);
//                        notifyItemRemoved(position);
//                        notifyItemRangeChanged(position, cartItemList.size());
//                    });
//                });
//            }
//        });




        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.d("CartItemClick", "Cart Item clicked: Game ID: " + currentItem.getGameId() + ", Quantity: " + currentItem.getQuantity());

            }
        });
    }

    @Override
    public int getItemCount() {
        return cartItemList.size();
    }

    public static class CartItemViewHolder extends RecyclerView.ViewHolder {
        TextView gameNameTextView;
        TextView quantityTextView;

        Button deleteButton; // Add Delete Button

        TextView itemTotalTextView;

        public CartItemViewHolder(@NonNull View itemView) {
            super(itemView);
            gameNameTextView = itemView.findViewById(R.id.gameNameTextView);
            quantityTextView = itemView.findViewById(R.id.quantityTextView);
            //deleteButton = itemView.findViewById(R.id.deleteButton); // Initialize Delete Button
            itemTotalTextView = itemView.findViewById(R.id.itemTotalTextView);

        }
    }
}
