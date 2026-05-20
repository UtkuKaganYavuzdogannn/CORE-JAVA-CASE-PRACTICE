package com.utku.SecondProblem;

import java.util.ArrayList;
import java.util.List;

public class Cart {

    private List<CartItem> items = new ArrayList<>();

    public void addItem(Product product, int quantity) {
        items.add(new CartItem(product, quantity));
    }

    public boolean isEmpty(){
        return items.isEmpty();
    }

    public int getItemCount(){
        return items.size();
    }


    /*Getter-setter ama gerek olmadı.
    public List<CartItem> getItems() {
        return items;
    }

    public void setItems(List<CartItem> items) {
        this.items = items;
    }
  */


    public void displayAndCalculate() {

        double totalPrice = 0;

        System.out.println("\n Sepetiniz:");

        for (int i = 0; i < items.size(); i++) {
            CartItem currentItem = items.get(i);
            Product currentProduct = currentItem.getProduct();
            double unitPrice = currentProduct.getPrice();

            // İndirim döngüsü:
            if (i < items.size() - 1) {
                Product nextProduct = items.get(i + 1).getProduct();

                if (currentProduct.getPrice() > nextProduct.getPrice()) {
                    unitPrice = currentProduct.getPrice() - nextProduct.getPrice();
                }
            }

            // Total hesaplar:
            double itemTotal = unitPrice * currentItem.getQuantity();
            totalPrice += itemTotal;
            System.out.println(currentProduct.getName() + " - Adet: " + currentItem.getQuantity() + ", Toplam: " + itemTotal);
        }
        System.out.println("Sepet Toplamı: " + totalPrice);
    }
}
