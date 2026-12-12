# Google Play Store Yayın Kontrol Listesi

Bu proje Google Play Store gereksinimlerine göre hazırlanmıştır (`targetSdk = 35`, `minSdk = 26`, imzalı `.aab` + R8/ProGuard + AdMob).

## 1. Yayınlamadan Önce Gerçek AdMob Kimliklerini Girin
Şu an uygulamada Google'ın **resmi test kimlikleri** tanımlıdır. Yayınlamadan önce AdMob hesabınızdan alacağınız gerçek kimliklerle şu **2 dosyayı** güncelleyin:

1. `app/src/main/AndroidManifest.xml`
   - `com.google.android.gms.ads.APPLICATION_ID` değerini gerçek **AdMob App ID** (`ca-app-pub-...~...`) ile değiştirin.
2. `app/src/main/java/com/mezeatolyesi/app/ads/AdManager.kt`
   - `BANNER_AD_UNIT_ID` → Gerçek **Banner** birim kimliği
   - `INTERSTITIAL_AD_UNIT_ID` → Gerçek **Geçiş (Interstitial)** birim kimliği

> Not: Gerçek kimlikleri girdikten sonra `.\gradlew.bat bundleRelease` komutunu çalıştırıp yeni `app/build/outputs/bundle/release/app-release.aab` dosyasını Play Console'a yükleyin.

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
