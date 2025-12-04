# Ürün Yönetim Sistemi - Veri Yapıları Projesi

Bu proje, Java'da temel veri yapılarını (Yığın, Kuyruk, Bağlı Liste) kullanarak ürün yönetimi yapan bir JavaFX uygulamasıdır.

## 📋 Özellikler

- **Veri Yapıları**: Kendi implementasyonlarımızla Stack, Queue ve LinkedList
- **Kullanıcı Yönetimi**: Kayıt olma, giriş yapma, kullanıcı ekleme/silme
- **Kategori Yönetimi**: Kategoriler oluşturma ve veri yapısı tipi seçme
- **Ürün Yönetimi**: Kategorilere ürün ekleme/silme
- **Görselleştirme**: Veri yapılarının görsel gösterimi
- **Dosya Tabanlı**: Tüm veriler TXT dosyalarında saklanır

## 📁 Proje Yapısı

```
src/
├── datastructures/          # Veri yapıları
│   ├── Node.java           # Düğüm sınıfı
│   ├── CustomStack.java    # Yığın (Stack)
│   ├── CustomQueue.java    # Kuyruk (Queue)
│   ├── CustomLinkedList.java # Bağlı Liste
│   └── DataStructureType.java # Enum
├── models/                  # Model sınıfları
│   ├── User.java           # Kullanıcı
│   ├── Category.java       # Kategori
│   └── Product.java        # Ürün
├── services/               # Servis sınıfları
│   ├── FileService.java    # Dosya işlemleri
│   └── ProductDataStructureService.java # Veri yapısı işlemleri
└── ui/                     # JavaFX arayüz
    ├── MainApp.java        # Ana uygulama
    ├── LoginScreen.java    # Giriş ekranı
    └── MainScreen.java     # Ana ekran

data/                       # Veri dosyaları (otomatik oluşur)
├── users.txt              # Kullanıcılar
├── categories.txt         # Kategoriler
└── products.txt           # Ürünler
```

## 🚀 Çalıştırma

### Gereksinimler
- Java 11 veya üzeri
- JavaFX SDK (Java 11+ için ayrı indirmeniz gerekir)

### Windows'ta Çalıştırma

1. JavaFX SDK'yı indirin: https://openjfx.io/
2. Çıkartın ve yolunu not edin (örn: `C:\javafx-sdk-21`)
3. `run.bat` dosyasındaki `JAVAFX_PATH` değişkenini güncelleyin
4. `run.bat` dosyasını çalıştırın

### Manuel Derleme ve Çalıştırma

```bash
# Derleme
javac --module-path "JAVAFX_PATH\lib" --add-modules javafx.controls,javafx.fxml -d out src/**/*.java

# Çalıştırma
java --module-path "JAVAFX_PATH\lib" --add-modules javafx.controls,javafx.fxml -cp out ui.MainApp
```

## 📊 Veri Yapıları Açıklamaları

### Yığın (Stack) - LIFO
- Son giren ilk çıkar
- `ekle()`: Üste eleman ekler
- `cikar()`: Üstten eleman çıkarır
- Kullanım: Geri alma işlemleri, parantez eşleştirme

### Kuyruk (Queue) - FIFO
- İlk giren ilk çıkar
- `ekle()`: Sona eleman ekler
- `cikar()`: Baştan eleman çıkarır
- Kullanım: Sıra bekleme sistemleri, yazıcı kuyruğu

### Bağlı Liste (Linked List)
- Her eleman bir sonrakine işaret eder
- `ekle()`: Sona ekler
- `basaEkle()`: Başa ekler
- `bastanCikar()`: Baştan çıkarır
- `sondanCikar()`: Sondan çıkarır
- Kullanım: Dinamik veri depolama

## 🎨 Ekran Görüntüleri

### Giriş Ekranı
- Kullanıcı adı ve şifre ile giriş
- Yeni kullanıcı kaydı

### Ana Ekran
- Sol: Kategori listesi
- Orta: Ürün listesi
- Sağ: Veri yapısı görselleştirmesi

## 📝 Kullanım

1. İlk açılışta "Kayıt Ol" sekmesinden yeni kullanıcı oluşturun
2. Giriş yapın
3. "Ekle" butonu ile yeni kategori oluşturun ve veri yapısı tipini seçin
4. Kategoriyi seçin ve "Ürün Ekle" ile ürün ekleyin
5. Sağ panelden veri yapısı görselleştirmesini inceleyin
6. İşlem seçerek veri yapısı davranışlarını test edin

## 👨‍💻 Geliştirici Notları

- Push/Pop gibi İngilizce terimler yerine `ekle()`, `cikar()` gibi Türkçe metodlar kullanılmıştır
- Veriler TXT dosyalarında noktalı virgül (;) ile ayrılmış formatta saklanır
- Her model sınıfında `toFileString()` ve `fromFileString()` metodları bulunur
