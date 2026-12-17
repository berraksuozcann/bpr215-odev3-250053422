
public class PhoneIndex {

    private static class Entry {
        private String phone;
        private Contact contact;
        private Entry next;

        public Entry(String phone, Contact contact) {
            this.phone = phone;
            this.contact = contact;
            this.next = null;
        }
    }

    private Entry[] buckets;
    private int size;

    public PhoneIndex() {
        buckets = new Entry[8];
        size = 0;
    }

    // Calculate bucket index
    private int bucketIndex(String phone) {
        return Math.floorMod(phone.hashCode(), buckets.length);
    }

    // Add or update a contact
    public void put(String phone, Contact contact) {

        int index = bucketIndex(phone);
        Entry current = buckets[index];

        while (current != null) {
            if (current.phone.equals(phone)) {
                current.contact = contact;
                return;
            }
            current = current.next;
        }

        Entry newEntry = new Entry(phone, contact);
        newEntry.next = buckets[index];
        buckets[index] = newEntry;

        size++;

        if (size > buckets.length * 0.75) {
            resize();
        }
    }

    // Find a contact by phone number
    public Contact get(String phone) {

        int index = bucketIndex(phone);
        Entry current = buckets[index];

        while (current != null) {
            if (current.phone.equals(phone)) {
                return current.contact;
            }
            current = current.next;
        }

        return null;
    }

    // Remove a contact by phone number
    public boolean remove(String phone) {

        int index = bucketIndex(phone);
        Entry current = buckets[index];
        Entry previous = null;

        while (current != null) {

            if (current.phone.equals(phone)) {

                if (previous == null) {
                    buckets[index] = current.next;
                } else {
                    previous.next = current.next;
                }

                size--;
                return true;
            }

            previous = current;
            current = current.next;
        }

        return false;
    }

    // Resize the hash table
    private void resize() {

        Entry[] oldBuckets = buckets;
        int oldCapacity = buckets.length;

        buckets = new Entry[oldCapacity * 2];

        System.out.println(
                "Hash table capacity increased: "
                + oldCapacity + " -> " + buckets.length);

        for (Entry bucket : oldBuckets) {

            Entry current = bucket;

            while (current != null) {

                Entry nextEntry = current.next;

                int newIndex = bucketIndex(current.phone);

                current.next = buckets[newIndex];
                buckets[newIndex] = current;

                current = nextEntry;
            }
        }
    }

    // Return number of contacts
    public int size() {
        return size;
    }

    // Return table capacity
    public int capacity() {
        return buckets.length;
    }

    // Print bucket information
    public void printBuckets() {

        for (int index = 0; index < buckets.length; index++) {

            int count = 0;
            Entry current = buckets[index];

            while (current != null) {
                count++;
                current = current.next;
            }

            System.out.println(
                    "Bucket " + index + ": " + count + " records");
        }
    }
}
