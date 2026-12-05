package jkdev.test.bankflow_api.adapter.persistence.outbound.jpa;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.FetchType;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "t_customer_history")
public class CustomerHistoryJpa {
    @Id
    @Column(name = "c_id", nullable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "c_customer_id", nullable = false)
    private CustomerJpa customerJpa;

    @Column(name = "c_status", nullable = false)
    private String status;

    @Column(name = "c_created_at", nullable = false)
    private LocalDateTime createdAt;

    public CustomerHistoryJpa() {}

    public CustomerHistoryJpa(UUID id, CustomerJpa customerJpa, String status, LocalDateTime createdAt) {
        this.id = id;
        this.customerJpa = customerJpa;
        this.status = status;
        this.createdAt = createdAt;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public CustomerJpa getCustomerJpa() {
        return customerJpa;
    }

    public void setCustomerJpa(CustomerJpa customerJpa) {
        this.customerJpa = customerJpa;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        CustomerHistoryJpa that = (CustomerHistoryJpa) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
