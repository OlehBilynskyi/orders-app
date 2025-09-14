package com.example.app.orders_app.model;

// Імпортуємо усі класи JPA для роботи з базою даних
import jakarta.persistence.*;
// Імпортуємо клас для роботи з числами з плаваючою комою високої точності
// - використовується для поля price, щоб точно зберігати ціну продукту
import java.math.BigDecimal;
// Імпортуємо Lombok анотації для автоматичної генерації коду
import lombok.*;

// Позначаємо клас як JPA сутність, що буде збережена у таблиці
@Entity
// Вказуємо назву таблиці в базі даних
@Table(name = "products")
@Getter // Генерує геттери для всіх полів
@Setter // Генерує сеттери для всіх полів
@NoArgsConstructor // Генерує конструктор без параметрів
@AllArgsConstructor // Генерує конструктор з усіма полями
public class Product {

    // Поле id – первинний ключ
    @Id
    // Автоматична генерація id за стратегією автоінкременту
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Назва продукту не може бути null
    @Column(nullable = false)
    private String name;

    // Ціна продукту не може бути null
    @Column(nullable = false)
    private BigDecimal price;
}