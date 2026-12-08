# Meze Atölyesi

Anadolu, Ege ve Akdeniz mutfağından **11 kategoride 120 özgün meze, ara sıcak, salata, kek, hamur işi ve sos tarifi** sunan, internet gerektirmeden çalışan native Android uygulaması.

## İndir (Android APK)
En güncel APK dosyasını doğrudan indirip telefonunuza kurabilirsiniz:
👉 [Meze Atölyesi APK İndir](https://github.com/mgkmgk/MezeAtolyesi/releases/latest)

## Özellikler
- **11 Kategori / 120 Tarif:** Yoğurtlu Mezeler, Acılı & Baharatlı, Zeytinyağlılar, Ezmeler & Baklagiller, Peynir & Ege Otları, Deniz Ürünleri, Ara Sıcaklar & Börekler, Salatalar, Kekler, Poğaça & Hamur İşleri, Soslar.
- **Kişi Sayısına Göre Ölçekleme:** `2K / 4K / 6K / 8K` seçimiyle tüm malzeme gramajlarını anlık hesaplar.
- **Elimdekilerle Seç (Dolabım):** Evdeki malzemeleri işaretleyerek yapabileceğiniz tarifleri eşleşme sayısına göre sıralar.
- **Atölye Modu:** Ekranın kapanmasını önleyen (`FLAG_KEEP_SCREEN_ON`) adım adım görsel anlatım ve süreli adımlar için dahili geri sayım sayacı.
- **Hibrit Veri Mimarisi:** Gömülü `assets/recipes.json` ile %100 offline çalışır; `MezeRepository` üzerinden uzak JSON sunucusu (ör. Oracle Free Tier) ile güncellenebilir.

## Teknolojiler
- Kotlin & Jetpack Compose (Material 3)
- Coil (görsel yükleme & önbellekleme)
- Kotlinx Serialization & OkHttp
- `Playfair Display` + `Plus Jakarta Sans` tipografisi

---
Tasarım ve Geliştirme: **Murat Göksun KIRLI** — [www.muratgoksun.com.tr](https://www.muratgoksun.com.tr)
