package com.utku.FirstProblem;

import java.util.Scanner;

public class FirstSolve {

    //Açıklama : While döngülerinden break ile çıkabilirdim ama true-false ile gitmek döngüler içinde daha kontrollü hissettirdi.
    public void textCounter(){
        Scanner scan = new Scanner(System.in);

        int maxCharacter = 0;
        boolean limitControl = true;

        //İlk kısım : Kullanıcıdan maksimum karakter girmesini istedim.Olası harf hatasını try-catch ile yakaladım.

        while(limitControl) {
            System.out.println("Maksimum karakter sayısı belirleyin:");
            String inputCharacter= scan.nextLine();


            try {
                maxCharacter = Integer.parseInt(inputCharacter);

                if (maxCharacter > 0) {
                    limitControl = false; // Geçerli bir sayı girildiğinde döngüden çık
                    System.out.println("Geçerli maksimum karakter sayısı: " + maxCharacter);
                } else if(maxCharacter<=0) {
                    System.out.println("Lütfen 0'dan büyük bir sayı giriniz.");
                }

            }catch(NumberFormatException e){
                System.out.println("Harfler geçersizdir! Lütfen geçerli bir sayı giriniz.");
            }

        }

        //İkinci kısım : Kullanıcıdan bir cümle input'u aldık.
        String sentence = "";
        boolean sentenceControl = true;

        while (sentenceControl) {
            System.out.println("Lütfen bir cümle girin (Maksimum " + maxCharacter + " karakter):");
            sentence = scan.nextLine();

            if (sentence.length() > maxCharacter) {
                System.out.println("Hata: Cümle limitini aştınız! (Girilen: " + sentence.length() + ")");
            } else if (sentence.isEmpty()) {
                System.out.println("Geçerli bir karakter giriniz.");
            }else {
                sentenceControl = false;
            }
        }

        // Üçüncü kısım: Büyük küçük harf duyarlılık tercihi
        boolean isCaseSensitive = false;
        boolean caseControl = true;

        while (caseControl) {
            System.out.println("Büyük/küçük harf duyarlılığı aktif olsun mu? (Evet/Hayır):");
            String choice = scan.nextLine().trim();

            if (choice.equalsIgnoreCase("Evet")) {
                isCaseSensitive = true;
                caseControl = false;
            } else if (choice.equalsIgnoreCase("Hayır")) {
                caseControl = false;
            } else {
                System.out.println("Lütfen geçerli bir cevap giriniz. (Evet/Hayır)");
            }
        }


        //Dördüncü kısım: Analiz edilecek harfi alma
        char targetChar = ' ';
        boolean charControl = true;

        while (charControl) {
            System.out.println("Analiz etmek için bir harf girin:");
            String charInput = scan.nextLine().trim();

            if (charInput.isEmpty()) {
                System.out.println("Geçerli bir karakter giriniz.");
            }
            else if (charInput.length() == 1) {
                targetChar = charInput.charAt(0);
                charControl = false;
            }
            else {
                System.out.println("Lütfen tek karakter giriniz.");
            }
        }

        //Beşinci kısım: Hesaplama Mantığı
        int count = 0;
        for (int i = 0; i < sentence.length(); i++) {
            char currentChar = sentence.charAt(i);

            if (isCaseSensitive) {
                // isCaseSensitive Yukarıda evet seçildiyse true olmuştu.
                    if (currentChar == targetChar)
                        count++;
            }
            else {
                    if (Character.toLowerCase(currentChar) == Character.toLowerCase(targetChar)) {
                        count++;
                 }
            }
        }

        System.out.println("Girilen cümlede '" + targetChar + "' harfi toplamda " + count + " defa geçmektedir.");


    }
}