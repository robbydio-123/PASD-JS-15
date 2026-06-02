import java.util.TreeSet;

public class TreeSetDemo {
    public static void main(String[] args) {

        System.out.println("=== LANGKAH 2-3: Tambah data ke TreeSet ===");
        TreeSet<String> fruits = new TreeSet<>();

        fruits.add("Mangga");
        fruits.add("Apel");
        fruits.add("Jeruk");
        fruits.add("Jambu");

        for (String temp : fruits) {
            System.out.println(temp);
        }

        // Jawaban langkah 4:
        // Urutan yang ditampilkan berbeda karena TreeSet secara otomatis
        // mengurutkan elemen berdasarkan urutan natural (natural ordering),
        // yaitu secara alfabetis/leksikografis untuk tipe String.
        // TreeSet menggunakan struktur Binary Search Tree (BST) yang selalu
        // menjaga elemen dalam keadaan terurut.

        System.out.println("\n=== LANGKAH 5: first(), last(), remove(), pollFirst(), pollLast() ===");
        System.out.println("First: " + fruits.first());
        System.out.println("Last: " + fruits.last());

        fruits.remove("Jeruk");
        System.out.println("Setelah remove " + fruits);

        fruits.pollFirst();
        System.out.println("Setelah poll first " + fruits);

        fruits.pollLast();
        System.out.println("Setelah poll last " + fruits);

        // Jawaban langkah 6:
        // first()     : mengembalikan elemen pertama (terkecil/awal alfabet) dalam TreeSet
        // last()      : mengembalikan elemen terakhir (terbesar/akhir alfabet) dalam TreeSet
        // remove()    : menghapus elemen tertentu berdasarkan nilai yang diberikan
        // pollFirst() : mengambil DAN menghapus elemen pertama (terkecil) dari TreeSet
        // pollLast()  : mengambil DAN menghapus elemen terakhir (terbesar) dari TreeSet
    }
}
