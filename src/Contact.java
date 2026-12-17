
public class Contact {

    private String name;
    private String phone;
    private String city;

    public Contact(String name, String phone, String city) {

        if (name == null || name.trim().isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }

        if (phone == null || phone.length() != 10 || phone.charAt(0) != '5') {
            throw new IllegalArgumentException("Phone must be 10 digits and start with 5.");
        }

        for (int index = 0; index < phone.length(); index++) {
            if (!Character.isDigit(phone.charAt(index))) {
                throw new IllegalArgumentException("Phone must contain only digits.");
            }
        }

        this.name = name.trim();
        this.phone = phone;
        this.city = city;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getCity() {
        return city;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }

        if (!(object instanceof Contact)) {
            return false;
        }

        Contact other = (Contact) object;
        return phone.equals(other.phone);
    }

    @Override
    public int hashCode() {
        return phone.hashCode();
    }

    @Override
    public String toString() {
        return name + " - " + phone + " (" + city + ")";
    }
}
