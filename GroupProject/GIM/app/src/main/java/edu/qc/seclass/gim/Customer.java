package edu.qc.seclass.gim;

public class Customer extends User {
    private Double wallet;
    private Product[] cart;

    public Customer(int id, String username, String password, Double wallet, Product[] cart) {
        super(id, username, password);
        this.wallet = wallet;
        this.cart = cart;
    }

    public Double getWallet() {
        return wallet;
    }

    public void setWallet(Double wallet) {
        this.wallet = wallet;
    }

    public Product[] getCart() {
        return cart;
    }

    public void setCart(Product[] cart) {
        this.cart = cart;
    }
}
