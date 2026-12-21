# KRD GLORY

KRD Esport için Glory ve oyuncu performansı takip paneli.

## Mimari
- `web/`: Vite + React + TypeScript web paneli.
- `android/`: Kotlin + Jetpack Compose Android uygulaması.
- İlk sürüm yerel demo verisiyle çalışır. Resmî Garena API erişimi bulunmadığından oyun hesabına giriş yapmaz, otomatik maç/oyun oynatmaz ve Glory değerini uydurmaz.
- Gerçek eşitleme için sonraki aşamada güvenli bir backend ve doğrulanmış veri kaynağı gerekir.

## Web
```bash
cd web
npm install
npm run dev
```

## Android
`android/` klasörünü Android Studio ile açın. Gradle Sync ardından `app` yapılandırmasını çalıştırın.
Minimum SDK 26, Kotlin ve Jetpack Compose kullanır.

## Güvenlik
Parola, Garena oturum çerezi veya doğrulama kodu istemez. Demo verileri açıkça DEMO olarak işaretlidir.
