package refactoring.domain;

import java.util.Objects;

public final class Patient {
    private final String id;
    private final String name;
    private final String phone;
    private final boolean active;

    public Patient(String id, String name, String phone, boolean active) {
        this.id = Objects.requireNonNull(id, "Patient ID cannot be null");
        this.name = Objects.requireNonNull(name, "Patient name cannot be null");
        this.phone = Objects.requireNonNull(phone, "Patient phone cannot be null");
        this.active = active;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public boolean isActive() {
        return active;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Patient patient = (Patient) o;
        return Objects.equals(id, patient.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Patient{id='" + id + "', name='" + name + "', phone='" + phone + "', active=" + active + "}";
    }
}
