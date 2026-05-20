package com.utku;

import com.utku.FirstProblem.FirstSolve;
import com.utku.SecondProblem.SecondSolve;
import com.utku.SecondProblemAlternative.SecondSolveAlternative;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean status = true;

        while (status) {
            System.out.println("\n______ Hoş Geldiniz ______");
            System.out.println("1 - Karakter Sayacı (Problem 1)");
            System.out.println("2 - E-Ticaret Sistemi (Problem 2)");
            System.out.println("3 - Çıkış");
            System.out.print("Lütfen yapmak istediğiniz işlemi seçin: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    new FirstSolve().textCounter();
                    break;
                case "2":
                    new SecondSolve().cartBuilder();
                    break;
                case "3":
                    System.out.println("Programdan çıkılıyor...");
                    status = false;
                    break;
                default:
                    System.out.println("Hata! Geçersiz bir seçim yaptınız! Lütfen 1, 2 veya 3 değerlerinden birini giriniz.");
                    break;
            }
        }
        scanner.close();



    }
}