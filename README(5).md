# 19. Gazi Koşusu | Maraton sonuç analizi

**BPR215 Veri Yapıları · Ödev 2**  
[Mehmetcan Sütsatan](https://github.com/mehmetap) · 250053429 · Alanya Üniversitesi, Bilgisayar Programcılığı

Bu Java konsol uygulaması, koşucu kayıtlarında göğüs numarasıyla ve adla arama yapar. Bitiş sürelerini sıralamak için üç algoritmayı karşılaştırır. Eşit sürede bitiren koşucuların başlangıç sırasını koruyup korumadığını ayrı bir deneyle gösterir.

## Çalıştırma

Java geliştirme kiti (JDK) gereklidir. Örnek sonuçlar Java 21 ile elde edildi.

1. [Projeyi](https://github.com/mehmetap/Bpr251-250053429-19gaziko-usu) indirin veya aşağıdaki komutlarla klonlayın.

   ```bash
   git clone https://github.com/mehmetap/Bpr251-250053429-19gaziko-usu.git
   cd Bpr251-250053429-19gaziko-usu
   ```

2. **Derlemeden önce** `src/Main.java` dosyasının 8. satırındaki hatalı tırnakları düzeltin. Başlık satırı sınıfta tanımlanan iki sabiti kullanmalıdır.

   ```java
   System.out.println("BPR215 Ödev 2 | " + STUDENT_NAME + " | " + STUDENT_NUMBER);
   ```

3. Proje ana dizininde derleyip çalıştırın.

   ```bash
   javac -encoding UTF-8 -d out src/Main.java src/Runner.java src/RunnerGenerator.java src/SearchTools.java src/Sorter.java
   java -cp out Main
   ```

IntelliJ IDEA kullanıyorsanız proje için bir JDK seçin, `src` klasörünü **Sources Root** olarak işaretleyin ve `Main.main()` metodunu çalıştırın. Deneyler kullanıcı girdisi beklemeden başlar.

## Kaynak dosyaları

| Dosya | Görevi |
| --- | --- |
| [Main.java](src/Main.java) | Deneyleri yönetir ve sonuçları konsola yazdırır. |
| [Runner.java](src/Runner.java) | Göğüs numarasını, adı, şehri ve bitiş süresini tutar. `compareTo` ile süreleri karşılaştırır. |
| [RunnerGenerator.java](src/RunnerGenerator.java) | `250053429L` başlangıç değeriyle tekrarlanabilir veri üretir. Göğüs numaraları 1001’den başlar. |
| [SearchTools.java](src/SearchTools.java) | Toplam süreyi, en hızlı koşucuyu ve şehir bazında katılımcı sayısını özyinelemeyle bulur. İkili ve doğrusal aramayı uygular. |
| [Sorter.java](src/Sorter.java) | Seçmeli, eklemeli ve birleştirmeli sıralamayı uygular. Karşılaştırmaları sayar. |

## Örnek sonuçlar

Aşağıdaki değerler, başlık satırı düzeltilmiş geçici test kopyasından alınmıştır.

```text
Toplam süre (saniye): 15076022
Ortalama süre (saniye): 15076
En hızlı koşucu: #1825 Ece Aydın (İzmir) 2:30:02
Alanya'dan koşucu sayısı: 157
```

### 1.000 koşucuda arama

Göğüs numaraları artan sırada üretildiği için ikili arama doğrudan uygulanabilir. Adlar için doğrusal arama ilk eşleşmede durur. `inspectedCount` her aramadan önce sıfırlanır.

| Aranan değer | Yöntem | İndeks | İncelenen kayıt |
| --- | --- | ---: | ---: |
| 1501 | İkili | 500 | 9 |
| 9999 | İkili | -1 | 10 |
| Elif Kaya | Doğrusal | 92 | 93 |
| Ali Veli | Doğrusal | -1 | 1.000 |

İndeksler sıfırdan başlar. `-1` eşleşme bulunmadığını gösterir. Son koşucunun adı Elif Kaya olsa da aynı ad daha önce geçtiği için arama 92. indekste biter.

### Sıralama maliyeti

Her algoritma aynı dizinin ayrı bir kopyası üzerinde çalışır. Tablodaki değerler `comparisonCount` ile ölçülen karşılaştırma sayılarıdır.

| Koşucu sayısı | Seçmeli | Eklemeli | Birleştirmeli |
| ---: | ---: | ---: | ---: |
| 100 | 4.950 | 2.239 | 547 |
| 1.000 | 499.500 | 259.200 | 8.726 |
| 10.000 | 49.995.000 | 24.855.390 | 120.532 |

Dokuz denemenin tamamında bitiş süreleri `Arrays.sort` sonucuyla eşleşti. Program ayrıca `System.nanoTime()` ile geçen süreyi ölçüp milisaniye olarak yazdırır. Süreler cihaz ve çalışma koşullarına göre değişebilir.

### Kararlılık deneyi

Sekiz koşuculuk örnekte Banu, Eda ve Hakan yarışı 11.000 saniyede bitirir. Eklemeli sıralama başlangıçtaki **Banu → Eda → Hakan** sırasını korur. Seçmeli sıralamada sıra **Eda → Banu → Hakan** olur. Bu örnek, bitiş süreleri doğru sıralansa bile eşit süreli koşucuların yer değiştirebildiğini gösterir.

## Yapay zekâ kullanımı

Kod hatalarının düzeltilmesinde Codpilot kullanıldı. Rapor ve README düzenlemesinde, ayrıca başlık satırındaki hatanın incelenip geçici bir kopyada test edilmesinde ChatGPT’den yararlanıldı.
