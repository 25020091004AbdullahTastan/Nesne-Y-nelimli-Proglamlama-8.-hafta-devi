# Java Swing - Alışveriş ve Sipariş Sepeti Uygulaması

Java Swing ve NetBeans arayüz araçları kullanılarak geliştirilmiş, çok ekranlı (JFrame) masaüstü alışveriş sepeti simülasyonu.

## Temel Özellikler
* **Ekran Geçişleri:** Ana sayfa, ürün seçimi, sepet ve ödeme ekranları arasında veri kaybı olmadan geçiş.
* **Sepet Yönetimi:** Seçilen ürünlerin tabloda (JTable) dinamik olarak listelenmesi, adet/fiyat güncellemesi ve sepeti temizleme.
* **Hesaplama ve Kupon Sistemi:** Ara toplam, KDV, kargo ücreti hesaplamaları ve indirim kuponu tanımlama.
* **Ödeme ve Fatura Özeti:** Kart/adres bilgilerinin doğrulanması ve işlem sonunda sipariş özetinin gösterilmesi.

## Proje Yapısı
* `AnaSayfa.java`: Giriş ve yönlendirme ekranı.
* `Urunler.java`: Ürünlerin listelendiği ve sepete eklendiği ekran.
* `Sepet.java`: Sepet tablosu ve fiyat/indirim hesaplamalarının yapıldığı ekran.
* `OdemeEkrani.java`: Kart doğrulama ve sipariş tamamlama ekranı.
* `SepetUrunu.java`: Sepetteki ürün bilgilerini (ad, fiyat, adet) tutan model sınıfı.
