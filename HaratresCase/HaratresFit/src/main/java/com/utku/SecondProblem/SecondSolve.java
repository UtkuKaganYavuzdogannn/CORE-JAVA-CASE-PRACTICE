package com.utku.SecondProblem;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SecondSolve {
    public void cartBuilder() {
        Scanner scan = new Scanner(System.in);
        List<Product> productList = new ArrayList<>();

        int newProductCount = 0;

        while (true) {
            System.out.println("Kaç farklı ürün gireceksiniz : ");
            try {
                String input = scan.nextLine();
                newProductCount = Integer.parseInt(input);

                if (newProductCount > 1) break;
                System.out.println("Birden fazla ürün girişi yapılmalıdır.");
            } catch (NumberFormatException e) {
                System.out.println("Lütfen geçerli bir sayı giriniz.");
            }
        }
        //Kullanıcıdan ürün bilgisini aldım
        for (int i = 1; i <= newProductCount; i++) {
            System.out.println("Ürün" + i + ":");

            // Ürün Adı (Maks 20 karakter)

            String name;
            while (true) {
                System.out.print("Ürün Adı: ");
                name = scan.nextLine();
                if (!name.trim().isEmpty() && name.length() <= 20) break;
                System.out.println("Hata: Ürün adı boş olamaz ve en fazla 20 karakter olmalıdır!");
            }

            // fiyat için while döngüsü
            double price;
            while (true) {
                System.out.print("Birim Fiyat (1-100): ");
                try {
                    price = Double.parseDouble(scan.nextLine());
                    if (price >= 1 && price <= 100) break;
                    System.out.println("Hata: Fiyat 1 ile 100 arasında olmalıdır!");
                } catch (NumberFormatException e) {
                    System.out.println("Lütfen sayısal bir değer giriniz.");
                }
            }

            // Stok belirlendi koşuluyla birlikte >1
            int stock;
            while (true) {
                System.out.print("Stok Miktarı: ");
                try {
                    stock = Integer.parseInt(scan.nextLine());
                    if (stock >= 1) break;
                    System.out.println("Hata: Stok en az 1 olmalıdır!");
                } catch (NumberFormatException e) {
                    System.out.println("Lütfen sayısal bir değer giriniz.");
                }
            }

            // Değerlendirme (0 - 5 arası)
            double rating;
            while (true) {
                System.out.print("Değerlendirme Puanı (0-5): ");
                try {
                    rating = Double.parseDouble(scan.nextLine());
                    if (rating >= 0 && rating <= 5) break;
                    System.out.println("Hata: Puan 0 ile 5 arasında olmalıdır!");
                } catch (NumberFormatException e) {
                    System.out.println("Lütfen sayısal bir değer giriniz.");
                }
            }

            productList.add(new Product(name, price, stock, rating));
        }
        System.out.println("\nÜrünler başarıyla kaydedildi.");


        // Buraya kadar ürünleri oluşturduk . Artık kriter , sıralama ve sepet oluşturma kısımları:
        // Kriter seçimi while bloğu :
        String criteria;
        while (true) {
            System.out.print("\nÜrünleri hangi kritere göre sıralamak istersiniz? (name/stock/rating): ");
            criteria = scan.nextLine().toLowerCase().trim();
            if (criteria.equals("name") || criteria.equals("stock") || criteria.equals("rating")) break;
            System.out.println("Hata: Geçerli bir kriter giriniz!");
        }

        //Kullanıcıya Sıralamanın artan veya azalan olmasını seçtiriyoruz.
        boolean isAscending;
        while (true) {
            System.out.print("Sıralama türü artan mı azalan mı olsun? (artan/azalan): ");
            String direction = scan.nextLine().toLowerCase().trim();

            if (direction.equals("artan")) {
                isAscending = true;
                break;
            } else if (direction.equals("azalan")) {
                isAscending = false;
                break;
            }
            System.out.println("Hata: Lütfen 'artan' veya 'azalan' yazınız.");
        }

        // Sıralama İşlemi
        switch (criteria) {
            case "name":
                productList.sort((p1, p2) -> p1.getName().compareToIgnoreCase(p2.getName()));
                break;
            case "stock":
                productList.sort((p1, p2) -> Integer.compare(p1.getStock(), p2.getStock()));
                break;
            case "rating":
                productList.sort((p1, p2) -> Double.compare(p1.getRating(), p2.getRating()));
                break;


        }
        // Eğer azalan ise listeye takla attırdım .
        // (Yukarıda Comparator metodları kullanabilirdim. Fakat bu case için Comparator<Product> comparator; geri döndürmeyi mantıklı bulmadım.)

        if (!isAscending) {
            java.util.Collections.reverse(productList);
        }


        // Sıralı olan listeyi yazdırma
        System.out.println("\nSıralanmış Ürünler:");

        for (Product p : productList) {
            System.out.println(p.getName() + " - Fiyat: " + p.getPrice() + ", Stok: " + p.getStock() +
                    ", Değerlendirme: " + p.getRating());
        }

        //Sepete Ekleme
        Cart myCart = new Cart();

        while (true) {
            System.out.print("\nSepete ürün eklemek ister misiniz? (Evet/Hayır): ");
            String answer = scan.nextLine().trim();

            if (answer.equalsIgnoreCase("Hayır")) {
                if (myCart.isEmpty()) {
                    System.out.println("Sepete ürün eklenmedi. Program sonlandırılıyor.");
                    return;
                } else if (myCart.getItemCount() < 2) {
                    System.out.println("Hata: En az 2 farklı ürün eklemelisiniz! (Şu anki: " + myCart.getItemCount() + ")");
                    continue;
                }
                break;
            } else if (answer.equalsIgnoreCase("Evet")) {
                System.out.print("Eklemek istediğiniz ürünün adı: ");
                String targetName = scan.nextLine().trim();

                Product foundProduct = null;
                for (Product p : productList) {
                    if (p.getName().equalsIgnoreCase(targetName)) {
                        foundProduct = p;
                        break;
                    }
                }
                if (foundProduct == null) {
                    System.out.println("Hata: Ürün bulunamadı!");
                    continue;}

                System.out.print("Adet (Stok: " + foundProduct.getStock() + "): ");
                try {
                    int qty = Integer.parseInt(scan.nextLine());

                    if (qty > 0 && qty <= foundProduct.getStock()) {

                        myCart.addItem(foundProduct, qty);

                        // Stok güncelleme yaptım iki kez aynı ürün sepete eklenirse diye

                        foundProduct.setStock(foundProduct.getStock() - qty);

                        System.out.println(foundProduct.getName() + " sepete eklendi.");
                    } else if (qty <= 0) {
                        System.out.println("Lütfen pozitif bir sayı giriniz.");

                    }else{
                        System.out.println("Hata: Yetersiz stok!");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Hata: Geçersiz sayı!");
                }
            }
        }
        myCart.displayAndCalculate();    // Sepet indirimi ve sepetin görüntülenmesini  "Cart Classı içindeki bu metoda" taşıdım.
    }
}