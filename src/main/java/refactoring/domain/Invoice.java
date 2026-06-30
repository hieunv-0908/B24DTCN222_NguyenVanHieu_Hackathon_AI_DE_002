package refactoring.domain;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public final class Invoice {
    private final String invoiceNumber;
    private final Patient patient;
    private final double totalAmount;
    private final String status;
    private final LocalDateTime createdAt;

    public Invoice(Patient patient, double totalAmount, String status) {
        this.invoiceNumber = UUID.randomUUID().toString();
        this.patient = Objects.requireNonNull(patient, "Patient cannot be null");
        if (totalAmount < 0) {
            throw new IllegalArgumentException("Total amount cannot be negative");
        }
        this.totalAmount = totalAmount;
        this.status = Objects.requireNonNull(status, "Status cannot be null");
        this.createdAt = LocalDateTime.now();
    }

    public String getInvoiceNumber() {
        return invoiceNumber;
    }

    public Patient getPatient() {
        return patient;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Invoice invoice = (Invoice) o;
        return Objects.equals(invoiceNumber, invoice.invoiceNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(invoiceNumber);
    }

    @Override
    public String toString() {
        return "Invoice{invoiceNumber='" + invoiceNumber + "', patientId='" + patient.getId() + "', totalAmount=" + totalAmount + ", status='" + status + "', createdAt=" + createdAt + "}";
    }
}
