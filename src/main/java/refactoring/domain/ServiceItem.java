package refactoring.domain;

import java.util.Objects;

public final class ServiceItem {
    private final String code;
    private final String description;
    private final double fee;

    public ServiceItem(String code, String description, double fee) {
        this.code = Objects.requireNonNull(code, "Service code cannot be null");
        this.description = Objects.requireNonNull(description, "Service description cannot be null");
        if (fee < 0) {
            throw new IllegalArgumentException("Service fee cannot be negative");
        }
        this.fee = fee;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public double getFee() {
        return fee;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ServiceItem that = (ServiceItem) o;
        return Objects.equals(code, that.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code);
    }

    @Override
    public String toString() {
        return "ServiceItem{code='" + code + "', description='" + description + "', fee=" + fee + "}";
    }
}
