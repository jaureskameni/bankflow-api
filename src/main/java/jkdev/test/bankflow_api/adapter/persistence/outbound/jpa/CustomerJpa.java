package jkdev.test.bankflow_api.adapter.persistence.outbound.jpa;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import jkdev.test.bankflow_api.domain.customer.PhoneNumber;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;
import org.hibernate.jdbc.Expectation;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "t_customer")
@SQLDelete(
        sql = "UPDATE t_customer SET c_delete = true, c_version = c_version + 1 WHERE c_id = ? AND c_version = ?",
        verify = Expectation.RowCount.class
)
@SQLRestriction("c_delete = false")
public class CustomerJpa {

    @Id
    @Column(name = "c_id")
    private UUID id;

    @Version
    @Column(name = "c_version", nullable = false)
    private Long version;

    @Column(name = "c_delete", nullable = false)
    private boolean deleted;

    @Column(name = "c_first_name")
    private String firstName;

    @Column(name = "c_last_name")
    private String lastName;

    @Column(name = "c_status")
    private String status;

    @Column(name = "c_email")
    private String email;

    @Convert(converter = PhoneNumberConverter.class)
    @Column(name = "c_phone_number")
    private PhoneNumber phoneNumber;

    @Column(name = "c_created_at")
    private LocalDateTime createdAt;

    @OneToMany(
            mappedBy = "customerJpa",
            cascade = {CascadeType.PERSIST, CascadeType.MERGE},
            fetch = FetchType.LAZY
    )
    private List<CustomerHistoryJpa> historyList = new ArrayList<>();

    public CustomerJpa(){}

    public CustomerJpa(UUID id, String firstName, String lastName, String email, PhoneNumber phoneNumber, LocalDateTime createdAt, List<CustomerHistoryJpa> historyList) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.createdAt = createdAt;
        this.historyList = historyList;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        CustomerJpa that = (CustomerJpa) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    public UUID getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public PhoneNumber getPhoneNumber() {
        return phoneNumber;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhoneNumber(PhoneNumber phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getStatus() {
        return status;
    }

    public Long getVersion() {
        return version;
    }

    public boolean isDeleted() {
        return deleted;
    }

    public void delete() {
        this.deleted = true;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<CustomerHistoryJpa> getHistoryList() {
        return historyList;
    }

    public void setHistoryList(List<CustomerHistoryJpa> historyList) {
        this.historyList = historyList;
    }

    public void addHistory(CustomerHistoryJpa history) {
        history.setCustomerJpa(this);
        historyList.add(history);
    }
}
