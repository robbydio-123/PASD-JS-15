import java.util.Stack;

public class StackDemo {
    public static void main(String[] args) {

        System.out.println("=== LANGKAH 2-3: Push buku ke Stack ===");
        Book book1 = new Book("1234", "Dasar Pemrograman");
        Book book2 = new Book("7145", "Hafalah Shalat Delisa");
        Book book3 = new Book("3562", "Muhammad Al-Fatih");

        Stack<Book> books = new Stack<>();
        books.push(book1);
        books.push(book2);
        books.push(book3);

        System.out.println("\n=== LANGKAH 4: peek() - melihat elemen paling atas ===");
        Book temp = books.peek();

        if (temp != null) {
            System.out.println(temp.toString());
        }

        System.out.println("\n=== LANGKAH 4: pop() - mengambil & menghapus elemen teratas ===");
        Book temp2 = books.pop();

        if (temp2 != null) {
            System.out.println(temp2.toString());
        }

        // Jawaban langkah 5:
        // Pengecekan (temp != null) diperlukan karena jika stack kosong,
        // peek() dan pop() akan melempar EmptyStackException, bukan mengembalikan null.
        // Namun untuk keamanan logika program, pengecekan ini sebagai guard condition.

        System.out.println("\n=== LANGKAH 6: Looping cetak data buku pada stack ===");
        for (Book book : books) {
            System.out.println(book.toString());
        }

        System.out.println("\n=== LANGKAH 7: Print langsung (debugging) ===");
        System.out.println(books);

        System.out.println("\n=== LANGKAH 8: search() ===");
        // search() mengembalikan posisi dari TOP stack (berbasis 1), bukan index dari bawah.
        // Jika tidak ditemukan, mengembalikan -1.
        int pos = books.search(book1);
        System.out.println("Posisi book1 dari top: " + pos);
    }
}
