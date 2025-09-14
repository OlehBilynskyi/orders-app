package com.example.app.orders_app.model;

// Імпортуємо необхідні пакети для JPA (Java Persistence API) та Lombok
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

// Імпортуємо Lombok анотації для автоматичної генерації коду
import lombok.*;

// Позначаємо цей клас як JPA-сутність
// Hibernate буде відображати цей клас на таблицю в базі даних
@Entity

// Вказуємо назву таблиці в базі даних, яка відповідає цій сутності
@Table(name = "orders")

// Lombok генерує геттери для всіх полів
@Getter

// Lombok генерує сеттери для всіх полів
@Setter

// Lombok генерує конструктор без аргументів
@NoArgsConstructor

// Lombok генерує конструктор з усіма полями
@AllArgsConstructor
public class Order {

    // Позначаємо поле як первинний ключ таблиці
    @Id

    // Стратегія автоматичного збільшення значення id (auto-increment)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Колонка не може бути null
    @Column(nullable = false)
    private BigDecimal totalCost; // Загальна вартість замовлення

    // CascadeType.ALL означає, що операції над замовленням застосовуються і до продуктів
    @ManyToMany(cascade = CascadeType.ALL)

    // Створюємо проміжну таблицю для зберігання зв'язків замовлення ↔ продукти
    @JoinTable(
            name = "order_products", // назва таблиці зв'язків
            joinColumns = @JoinColumn(name = "order_id"), // зовнішній ключ на таблицю orders
            inverseJoinColumns = @JoinColumn(name = "product_id") // зовнішній ключ на таблицю products
    )
    private List<Product> products; // Список продуктів у замовленні

    // Колонка не може бути null і не змінюється після створення (updatable = false)
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt; // Дата та час створення замовлення

    // Метод, який автоматично викликається перед вставкою нового запису в базу
    @PrePersist
    protected void onCreate() {
        // Встановлюємо createdAt на поточний час при створенні замовлення
        this.createdAt = LocalDateTime.now();
    }
}
