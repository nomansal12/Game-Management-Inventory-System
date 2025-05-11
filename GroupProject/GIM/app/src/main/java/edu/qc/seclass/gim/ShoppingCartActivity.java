//package edu.qc.seclass.gim;
//
//import androidx.appcompat.app.AppCompatActivity;
//
//import android.content.Intent;
//import android.os.Bundle;
//import android.util.Log;
//import android.view.View;
//import android.widget.Button;
//import android.widget.TextView;
//import android.widget.Toast;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.concurrent.ExecutorService;
//import java.util.concurrent.Executors;
//
//public class ShoppingCartActivity extends AppCompatActivity {
//
//    private TextView emptyCartMessageTextView;
//
//
//
//    private Button backButton;
//
//    private static final ExecutorService databaseExecutor = Executors.newSingleThreadExecutor();
//
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_shopping_cart); // Use the XML layout you provided
//
//        //cartItems = new ArrayList<>(); // Initialize cartItems
//
//        // Initialize UI elements
//        emptyCartMessageTextView = findViewById(R.id.emptyCartMessage);
//        backButton = findViewById(R.id.backButton); // Initialize Button
//
//
//        databaseExecutor.execute(() -> {
//            List<CartItem> cartItems = MainActivity.appDatabase.cartItemDao().getAllCartItems(); //  Initialize cartItems
//
//
//
//
//
//
//            if(cartItems.size() == 0)
//            {
//                runOnUiThread(() -> {
//                    showEmptyCartMessage();
//                });
//
//            }
//            else {
//                emptyCartMessageTextView.setVisibility(View.GONE);
//
//            }
//
//        });
//
//        backButton.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Intent intent = new Intent(ShoppingCartActivity.this, SearchResultActivity.class);
//                startActivity(intent);
//
//            }
//
//        });
//
//    }
//
//
//
//
//    private void showEmptyCartMessage() {
//        emptyCartMessageTextView.setVisibility(View.VISIBLE);
//
//    }
//
//}

package edu.qc.seclass.gim;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import android.os.Handler;
import android.os.Looper;

public class ShoppingCartActivity extends AppCompatActivity {

    private TextView emptyCartMessageTextView;
    private Button backButton;
    private static final ExecutorService databaseExecutor = Executors.newSingleThreadExecutor();
    private final Handler mainThreadHandler = new Handler(Looper.getMainLooper());

    private RecyclerView cartItemsRecyclerView;
    private CartItemAdapter cartItemAdapter;
    private List<CartItem> cartItems;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shopping_cart);

        // Initialize UI elements
        emptyCartMessageTextView = findViewById(R.id.emptyCartMessage);
        backButton = findViewById(R.id.backButton);
        cartItemsRecyclerView = findViewById(R.id.cartItemsRecyclerView);
        cartItemsRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        databaseExecutor.execute(() -> {
            cartItems = MainActivity.appDatabase.cartItemDao().getAllCartItems();

            mainThreadHandler.post(() -> {
                if (cartItems == null || cartItems.isEmpty()) {
                    showEmptyCartMessage();
                    cartItemsRecyclerView.setVisibility(View.GONE);
                } else {
                    emptyCartMessageTextView.setVisibility(View.GONE);
                    cartItemAdapter = new CartItemAdapter(this, cartItems);
                    cartItemsRecyclerView.setAdapter(cartItemAdapter);
                    cartItemsRecyclerView.setVisibility(View.VISIBLE);
                }
            });
        });

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ShoppingCartActivity.this, SearchResultActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }

    private void showEmptyCartMessage() {
        emptyCartMessageTextView.setVisibility(View.VISIBLE);
    }
}
