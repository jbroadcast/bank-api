package org.javadev.bankapi.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.Objects;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "account", schema = "bank")
@Entity
public class Account {

    @Id
    @SequenceGenerator(name = "account_seq", sequenceName = "account_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "account_seq")
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true, foreignKey = @ForeignKey(name = "fk_account_user"))
    private User user;

    @Column(precision = 19, scale = 2, nullable = false)
    private BigDecimal balance;

    @Column(precision = 19, scale = 2, name = "initial_deposit", nullable = false)
    private BigDecimal initialDeposit;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Account account = (Account) o;
        return Objects.equals(id, account.id);
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }

    // Исправление бесконечной рекурсии в toString() приводящей к StackOverflowError, путем переопределение toString().
    // Если имеются взаимные ссылки между объектами, например, User ссылается на Account, а Account ссылается на User,
    // и оба класса имеют метод toString(), который пытается вывести информацию о другом объекте,
    // это может привести к бесконечному циклу.
    @Override
    public String toString() {
        return "Account{" +
            "id=" + id +
            ", userId=" + user.getId() +
            ", balance=" + balance +
            ", initialDeposit=" + initialDeposit +
            '}';
    }
}
