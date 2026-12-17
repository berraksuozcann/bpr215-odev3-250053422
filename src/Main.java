
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Main {

    public static void main(String[] args) {

        System.out.println("BPR215 Ödev 3 | Berrak Su Özcan | 250053422");

        Contact[] contacts = {
            new Contact("Hande Yurt", "5376397250", "Alanya"),
            new Contact("Derya Polat", "5334234785", "Antalya"),
            new Contact("Murat Er", "5366496171", "Alanya"),
            new Contact("Berk Aslan", "5463383683", "Konya"),
            new Contact("Fatma Gezer", "5550951092", "Manavgat"),
            new Contact("Kerem Bal", "5312597620", "Alanya"),
            new Contact("Okan Tekin", "5403804733", "Antalya"),
            new Contact("Ahmet Kaya", "5458085012", "Alanya"),
            new Contact("Cansu Er", "5500282669", "İzmir"),
            new Contact("Emre Tan", "5559778857", "Alanya"),
            new Contact("Gökhan Uslu", "5496843463", "Konya"),
            new Contact("Irmak Sezer", "5379343270", "Antalya"),
            new Contact("Leyla Kurt", "5342604684", "Alanya"),
            new Contact("Nazlı Koç", "5302996023", "Manavgat"),
            new Contact("Pelin Ateş", "5387180606", "Alanya")
        };

        // STEP 1: Create the binary search tree
        System.out.println("\n--- STEP 1: BINARY SEARCH TREE ---");

        ContactTree contactTree = new ContactTree();

        for (Contact contact : contacts) {
            contactTree.insert(contact);
        }

        System.out.println("\nInorder traversal:");
        contactTree.printInOrder();

        System.out.println("\nPreorder traversal:");
        contactTree.printPreOrder();

        System.out.println("\nTree size: " + contactTree.size());
        System.out.println("Tree height: " + contactTree.height());

        // STEP 2: Search and prefix operations
        System.out.println("\n--- STEP 2: SEARCH OPERATIONS ---");

        System.out.println("Searching for Pelin Ateş:");
        System.out.println(contactTree.find("Pelin Ateş"));

        System.out.println("\nSearching for Ayşe Demir:");
        System.out.println(contactTree.find("Ayşe Demir"));

        System.out.println("\nContacts starting with K:");
        contactTree.printByPrefix("K");

        System.out.println("\nContacts starting with Le:");
        contactTree.printByPrefix("Le");

        System.out.println("\nTrying to insert a duplicate name:");
        boolean duplicateResult = contactTree.insert(
                new Contact("Pelin Ateş", "5321112233", "Antalya"));

        System.out.println("Duplicate inserted: " + duplicateResult);

        // STEP 3: Delete three contacts
        System.out.println("\n--- STEP 3: DELETE OPERATIONS ---");

        System.out.println("\nDeleting Ahmet Kaya:");
        contactTree.delete("Ahmet Kaya");
        contactTree.printPreOrder();
        System.out.println("Height: " + contactTree.height());

        System.out.println("\nDeleting Berk Aslan:");
        contactTree.delete("Berk Aslan");
        contactTree.printPreOrder();
        System.out.println("Height: " + contactTree.height());

        System.out.println("\nDeleting Hande Yurt:");
        contactTree.delete("Hande Yurt");
        contactTree.printPreOrder();
        System.out.println("Height: " + contactTree.height());

        // STEP 4: Create an unbalanced tree
        System.out.println("\n--- STEP 4: UNBALANCED TREE EXPERIMENT ---");

        ContactTree unbalancedTree = new ContactTree();

        Contact[] sortedContacts = {
            contacts[7],  // Ahmet Kaya
            contacts[3],  // Berk Aslan
            contacts[8],  // Cansu Er
            contacts[1],  // Derya Polat
            contacts[9],  // Emre Tan
            contacts[4],  // Fatma Gezer
            contacts[10], // Gökhan Uslu
            contacts[0],  // Hande Yurt
            contacts[11], // Irmak Sezer
            contacts[5],  // Kerem Bal
            contacts[12], // Leyla Kurt
            contacts[2],  // Murat Er
            contacts[13], // Nazlı Koç
            contacts[6],  // Okan Tekin
            contacts[14]  // Pelin Ateş
        };

        for (Contact contact : sortedContacts) {
            unbalancedTree.insert(contact);
        }

        System.out.println("Unbalanced tree height: "
                + unbalancedTree.height());

        System.out.println("Searching for Pelin Ateş:");
        System.out.println(unbalancedTree.find("Pelin Ateş"));

        // STEP 5: Create the phone hash table
        System.out.println("\n--- STEP 5: HASH TABLE ---");

        String samplePhone = contacts[0].getPhone();

        System.out.println("Sample phone: " + samplePhone);
        System.out.println("Phone hashCode: " + samplePhone.hashCode());
        System.out.println("Bucket index at capacity 8: "
                + Math.floorMod(samplePhone.hashCode(), 8));

        PhoneIndex phoneIndex = new PhoneIndex();

        for (Contact contact : contacts) {
            phoneIndex.put(contact.getPhone(), contact);
        }

        System.out.println("\nHash table size: " + phoneIndex.size());
        System.out.println("Hash table capacity: " + phoneIndex.capacity());

        phoneIndex.printBuckets();

        System.out.println("\nSearching for existing phone:");
        System.out.println(phoneIndex.get("5376397250"));

        System.out.println("\nSearching for non-existing phone:");
        System.out.println(phoneIndex.get("5555555555"));

        System.out.println("\nRemoving phone number 5376397250:");
        System.out.println(phoneIndex.remove("5376397250"));

        System.out.println("Searching for deleted phone:");
        System.out.println(phoneIndex.get("5376397250"));

        // STEP 6: HashSet experiment
        System.out.println("\n--- STEP 6: HASHSET EXPERIMENT ---");

        Set<Contact> importedContacts = new HashSet<>();

        importedContacts.add(
                new Contact("Selin Ak", "5459990001", "Alanya"));

        importedContacts.add(
                new Contact("Tolga Yaman", "5459990002", "Konya"));

        importedContacts.add(
                new Contact("Selin Ak", "5459990001", "Alanya"));

        importedContacts.add(
                new Contact("Umut Ece", "5459990003", "Antalya"));

        importedContacts.add(
                new Contact("Veli Oral", "5459990004", "İzmir"));

        importedContacts.add(
                new Contact("Tolga Yaman", "5459990002", "Konya"));

        System.out.println("Imported contact count: "
                + importedContacts.size());

        // STEP 7: HashMap experiment
        System.out.println("\n--- STEP 7: HASHMAP CITY COUNTS ---");

        Map<String, Integer> cityCounts = new HashMap<>();

        for (Contact contact : contacts) {

            String city = contact.getCity();

            cityCounts.put(
                    city,
                    cityCounts.getOrDefault(city, 0) + 1
            );
        }

        for (Map.Entry<String, Integer> entry : cityCounts.entrySet()) {
            System.out.println(entry.getKey() + ": "
                    + entry.getValue());
        }

        System.out.println("\nProgram completed successfully.");
    }
}
