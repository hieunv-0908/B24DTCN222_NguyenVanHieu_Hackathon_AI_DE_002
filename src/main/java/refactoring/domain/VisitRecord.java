package refactoring.domain;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class VisitRecord {
    private final String visitId;
    private final double baseFee;
    private final List<ServiceItem> extraServices;

    public VisitRecord(String visitId, double baseFee, List<ServiceItem> extraServices) {
        this.visitId = Objects.requireNonNull(visitId, "Visit ID cannot be null");
        if (baseFee < 0) {
            throw new IllegalArgumentException("Base fee cannot be negative");
        }
        this.baseFee = baseFee;
        this.extraServices = List.copyOf(Objects.requireNonNull(extraServices, "Extra services cannot be null"));
    }

    public String getVisitId() {
        return visitId;
    }

    public double getBaseFee() {
        return baseFee;
    }

    public List<ServiceItem> getExtraServices() {
        return Collections.unmodifiableList(extraServices);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        VisitRecord that = (VisitRecord) o;
        return Objects.equals(visitId, that.visitId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(visitId);
    }

    @Override
    public String toString() {
        return "VisitRecord{visitId='" + visitId + "', baseFee=" + baseFee + ", extraServices=" + extraServices.size() + " items}";
    }
}
