import java.util.ArrayList;
import java.util.Collections;

public class DemoArrayList {
    public static void main(String[] args) {

        System.out.println("=== LANGKAH 2-3: Tambah customer1 & customer2 ===");
        ArrayList<Customer> customers = new ArrayList<>(2);

        Customer customer1 = new Customer(1, "Zakia");
        Customer customer2 = new Customer(5, "Budi");

        customers.add(customer1);
        customers.add(customer2);

        for (Customer cust : customers) {
            System.out.println(cust.toString());
        }

        System.out.println("\n=== LANGKAH 4-5: Tambah customer baru melebihi kapasitas ===");
        customers.add(new Customer(4, "Cica"));

        for (Customer cust : customers) {
            System.out.println(cust.toString());
        }
        // Jawaban: Ya, object tetap dapat ditambahkan meskipun melebihi kapasitas awal (2).
        // Object baru ditambahkan di AKHIR collection.

        System.out.println("\n=== LANGKAH 6-7: Tambah pada index tertentu ===");
        customers.add(2, new Customer(100, "Rosa"));

        for (Customer cust : customers) {
            System.out.println(cust.toString());
        }
        // Jawaban: Index pada ArrayList dimulai dari 0.
        // Rosa masuk di index 2 (posisi ketiga), menggeser Cica ke index 3.

        System.out.println("\n=== LANGKAH 8: indexOf() ===");
        System.out.println(customers.indexOf(customer2));

        for (Customer cust : customers) {
            System.out.println(cust.toString());
        }

        System.out.println("\n=== LANGKAH 9: get() ===");
        Customer customer = customers.get(1);
        System.out.println(customer.name);
        customer.name = "Budi Utomo";

        for (Customer cust : customers) {
            System.out.println(cust.toString());
        }

        System.out.println("\n=== LANGKAH 10: Instansiasi tanpa size ===");
        ArrayList<Customer> customers2 = new ArrayList<>();
        customers2.add(new Customer(10, "Andi"));
        customers2.add(new Customer(11, "Sari"));
        for (Customer cust : customers2) {
            System.out.println(cust.toString());
        }
        // Jawaban: Ya, ArrayList dapat diinstansiasi tanpa menentukan size di awal.

        System.out.println("\n=== LANGKAH 11: addAll() ===");
        ArrayList<Customer> newCustomers = new ArrayList<>();
        newCustomers.add(new Customer(201, "Della"));
        newCustomers.add(new Customer(202, "Victor"));
        newCustomers.add(new Customer(203, "Sarah"));

        customers.addAll(newCustomers);

        for (Customer cust : customers) {
            System.out.println(cust.toString());
        }

        System.out.println("\n=== LANGKAH 12: Print langsung (debugging) ===");
        System.out.println(customers);

        System.out.println("\n=== LANGKAH SORTING: Urutkan berdasarkan name ===");
        customers.sort((c1, c2) -> c1.name.compareTo(c2.name));
        System.out.println(customers);
    }
}
