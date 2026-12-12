# Google Play Store Yayın Kontrol Listesi

Bu proje Google Play Store gereksinimlerine göre hazırlanmıştır (`targetSdk = 35`, `minSdk = 26`, imzalı `.aab` + R8/ProGuard + AdMob).

## 1. AdMob Kimlikleri (Tamamlandı)
Gerçek Google AdMob kimlikleriniz uygulamaya tanımlanmıştır:
- **AdMob App ID:** `ca-app-pub-4389011073346456~2018172440` (`AndroidManifest.xml`)
- **Banner (`Meze Atolyesi Banner`):** `ca-app-pub-4389011073346456/9454130139` (`AdManager.kt`)
- **Geçiş (`Meze Atolyesi Gecis`):** `ca-app-pub-4389011073346456/1926993906` (`AdManager.kt`)

> Not: Google Play'de yayınladıktan sonra AdMob panelinden *Uygulama ayarları → Mağaza bağlantısı* üzerinden uygulamanızı Google Play mağazasına bağlamayı unutmayın. Kendi cihazınızda test ederken gerçek reklamlara tıklamayın.

## 2. Release Keystore (Çok Önemli — Kaybetmeyin!)
- İmza dosyası: `keystore/meze-release.jks`
- Ayarlar: `keystore.properties` (`.gitignore` ile GitHub'a yüklenmez, yereldedir)
- **Önemli:** Google Play'e uygulama yükledikten sonra güncellemeler için bu `.jks` dosyası ve şifresi mutlaka yedeklenmelidir.

## 3. Gizlilik Politikası URL'si
Play Console → *Uygulama İçeriği → Gizlilik Politikası* bölümüne `docs/privacy-policy.html` dosyasını kendi web sitenize veya GitHub Pages'e yükleyip URL'sini girin.

## 4. Play Console Veri Güvenliği (Data Safety) Formu
AdMob kullandığınız için Veri Güvenliği formunda şu alanları işaretlemeniz gerekir:
- **Veri topluyor musunuz?** → Evet (Üçüncü taraf reklam SDK'sı / Google AdMob aracılığıyla)
- **Toplanan veriler:**
  - *Cihaz veya diğer kimlikler* (Reklam Kimliği — Reklamcılık/Pazarlama ve Analiz amaçlı)
  - *Uygulama etkileşimleri & Tanılama* (AdMob reklam performansı/çökme verileri)
- **Veriler aktarılırken şifreleniyor mu?** → Evet
