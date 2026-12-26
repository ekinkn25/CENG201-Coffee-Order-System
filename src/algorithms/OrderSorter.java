package algorithms;

import model.Order;

// insertion sort kullanarak sort ediyoruz
// en uzun bekleyen en başa geliyor -> en çok zaman kahve bekleyen müşteri daha fazla beklemesin diye
// elindeki kartı sakla -> küçükleri sağa kaydır -> boşluğa koy
// best case: O(n) zaten sıralıysa
// avg-worst case : O(n^2)
// ek bellek : O(1)

public class OrderSorter {
    public static void sortByWaitingTime(Order[] orders, long now) {

        for (int i = 1; i < orders.length; i++) {
            Order current = orders[i]; // sıradaki siparişi elimizde tutuyoruz -> kaydırmak istediğimizde orders[i] içine yazabilelim diye
            int j = i - 1;

            // soldaki sipariş current'dan daha az beklemişse onu bir sağa kaydıracağız
            // daha uzun ya da eşit beklemiş ise duruyoruz
            // dizinin başına ulaşınca duruyoruz
            while (j >= 0 && orders[j].getWaitingMinutes(now) < current.getWaitingMinutes(now)) {
                orders[j + 1] = orders[j];
                j--;
            }
            orders[j + 1] = current;
        }
    }
}
