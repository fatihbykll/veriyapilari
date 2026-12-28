[Türkçe](#tr) · [English](#english)

<a id="tr"></a>

# Java ile sözlük yapısı

Mart–Nisan 2025 · Veri Yapıları dersi

Bu veri yapıları çalışması, bir anahtarı tablo konumuna dönüştürmeyi ve aynı konuma düşen anahtarları ayrı tutmayı gösterir. Harici bağımlılığı yoktur.

## Çalıştırma

JDK 17 veya üzeriyle depo kökünde çalıştırın.

```sh
javac -d out Main.java SimpleHashMap.java SimpleHashMapTest.java
java -cp out Main
java -cp out SimpleHashMapTest
```

Örnek program ikinci işletim sisteminin adını yazdırır. Test programı yedi kontrolün sonucunu bildirir.

## Tasarım

[SimpleHashMap](SimpleHashMap.java) 15 bölmeden oluşur. Örneğin 1 ve 16 aynı bölmeye düşer. Her bölme ayrı bir liste tuttuğundan ikinci kayıt ilkini silmez. Aynı anahtara tekrar yazmak değeri günceller. Bulunamayan anahtar için `get` metodu `null` döndürür.

[Kontroller](SimpleHashMapTest.java) boş tabloyu, çakışan anahtarları, güncellemeyi, en küçük tam sayıyı ve boş anahtarı kapsar. Tablo otomatik büyümediği için tek bölmede çok sayıda kayıt biriktiğinde arama süresi doğrusal artar.

---

<a id="english"></a>

## A hash table in Java

March–April 2025 · Data Structures coursework

[SimpleHashMap](SimpleHashMap.java) uses 15 buckets and separate chaining. Keys 1 and 16 share a bucket but retain their own values. Inserting the same key again updates the value. A missing key returns `null`.

### Run with JDK 17 or later

```sh
javac -d out Main.java SimpleHashMap.java SimpleHashMapTest.java
java -cp out Main
java -cp out SimpleHashMapTest
```

The example prints the second operating system. The [seven checks](SimpleHashMapTest.java) include collisions, updates, missing keys and the minimum integer. This exercise uses a fixed capacity and has no external dependencies.

[↑ Türkçe](#tr)
