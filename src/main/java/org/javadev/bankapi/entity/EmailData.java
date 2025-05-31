package org.javadev.bankapi.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Objects;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "email_data", schema = "bank")
@Entity
public class EmailData {

    @Id
    @SequenceGenerator(name = "email_seq", sequenceName = "email_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "email_seq")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true, foreignKey = @ForeignKey(name = "fk_email_user"))
    private User user;

    @Column(nullable = false, unique = true, length = 200)
    private String email;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        EmailData emailData = (EmailData) o;
        return Objects.equals(id, emailData.id);
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }

    @Override
    public String toString() {
        return "EmailData{" +
            "id=" + id +
            ", userId=" + user.getId() +
            ", email='" + email + '\'' +
            '}';
    }
}
