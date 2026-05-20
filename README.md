# Core Java Case Studies

Bu depo, Java'nın temel yapı taşlarını ve veri manipülasyon yeteneklerini gerçek hayat senaryoları üzerinden simüle eden konsol uygulamalarını içermektedir. Projeler, harici framework mimarilerine girmeden, dilin temel mantığına ve temiz kod yazımına odaklanmaktadır.

## 🛠️ Odaklanılan Konseptler & Pratikler

* **Koleksiyon Yönetimi:** `ArrayList` kullanımı ve verilerin dinamik olarak yönetilmesi.
* **Modern Java (Java 8+):** Sıralama süreçlerinde dinamik kurallar tanımlamak için **Lambda İfadeleri** (`->`) ve `Comparator` mantığı.
* **Modüler Sınıf İlişkileri (Composition):** Verileri tek bir yerde toplamak yerine, birbiriyle ilişkili nesne modelleri halinde tasarlama (`Cart` -> `CartItem` -> `Product`).
* **Akış ve Hata Yönetimi:** Kontrollü sonsuz döngü yönetimi (`break`, `continue`, `return`) ve kullanıcı girişlerinin `try-catch` (`NumberFormatException`) ile güvenli hale getirilmesi.

## 📂 Case İçerikleri

### 🔹 Case 1: Karakter Frekans Analizi
Bir metin bloğu içindeki harf ve kelimeleri, kullanıcının büyük/küçük harf hassasiyeti tercihlerine göre tarayan algoritma pratiği.

### 🔹 Case 2: Dinamik Sepet ve İndirim Yönetimi
Ürünlerin stok, puan veya isme göre sıralanabildiği; sepet süreçlerinde katalog verisi ile sepet adet verisinin ayrıştırıldığı ve sepet içi ardışık kurallara göre fiyat hesaplayan modül.
