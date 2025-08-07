// Gerekli kütüphaneler import ediliyor.
// ArrayList aslında bu örnekte kullanılmıyor ama genelde veri yapıları için dahil edilir.
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

// Sınıf tanımı (Java'da her kod bir class içinde olmalı)
public class TwoSum {

    // twoSums isimli metodumuz tanımlanıyor
    // Girdi: int[] nums → sayı dizisi, int target → hedef toplam
    // Çıktı: hedef toplamı veren iki sayının indexlerini içeren int[]
    public int[] twoSums(int[] nums, int target) {

        // HashMap oluşturuluyor:
        // Anahtar (key): sayının değeri
        // Değer (value): o sayının index'i
        // Amaç: Bir sayıyı gördüğümüzde, onun tamamlayıcısını daha önce gördük mü diye hızlıca kontrol etmek
        Map<Integer, Integer> map = new HashMap<>();

        // nums dizisinde döngüyle geziyoruz
        for (int i = 0; i < nums.length; i++) {

            // Şu anki sayı: nums[i]
            // Hedefi tamamlayacak olan sayı = target - nums[i]
            int complement = target - nums[i];

            // Eğer bu tamamlayıcı sayı daha önce HashMap'e eklenmişse,
            // çözüm bulunmuş demektir (çünkü iki sayının toplamı target'a eşit)
            if (map.containsKey(complement)) {
                // HashMap'te o tamamlayıcının index'ini al ve şu anki index ile birlikte döndür
                // Bu çözüm Java'da new int[]{a, b} şeklinde bir array döndürür
                return new int[]{map.get(complement), i};
            }

            // Eğer tamamlayıcı yoksa, şu anki sayıyı ve index'ini HashMap'e ekliyoruz
            map.put(nums[i], i);
        }

        // Eğer döngü tamamlandıysa ve çözüm bulunamadıysa exception fırlatılır.
        // Ama soru diyor ki: "Always exactly one solution exists", o yüzden burası genelde çalışmaz.
        throw new IllegalArgumentException("No two sum solution");
    }

    // Programın başlangıç noktası: main metodu
    public static void main(String[] args) {

        // TwoSum sınıfından bir nesne oluşturuyoruz
        TwoSum twoSum = new TwoSum();

        // Örnek giriş verileri
        int[] nums = {2, 7, 11, 15};
        int target = 9;

        // Metodu çağırıyoruz, iki sayının index'lerini döndürecek
        int[] result = twoSum.twoSums(nums, target);

        // Elde edilen sonucu ekrana yazdırıyoruz
        System.out.println("Sonuç: [" + result[0] + ", " + result[1] + "]");
    }
}
