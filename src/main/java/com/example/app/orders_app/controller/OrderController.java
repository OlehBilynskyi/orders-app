package com.example.app.orders_app.controller;

// Імпортуємо клас Order — наша сутність замовлення
import com.example.app.orders_app.model.Order;

// Імпортуємо OrderRepository — інтерфейс для роботи з базою даних (CRUD операції)
import com.example.app.orders_app.repository.OrderRepository;

// Імпортуємо анотації для створення REST-контролера
import org.springframework.web.bind.annotation.*;

// Імпортуємо List та Optional для роботи з колекціями та результатами пошуку
import java.util.List;
import java.util.Optional;

// Позначаємо цей клас як REST-контролер, щоб Spring знав,
// що він обробляє HTTP-запити та повертає JSON
@RestController

// Вказуємо базовий URL для всіх методів цього контролера
// Тобто всі запити будуть починатися з http://localhost:8080/orders
@RequestMapping("/orders")
public class OrderController {

    // Створюємо поле для роботи з репозиторієм
    private final OrderRepository orderRepository;

    // Конструктор з ін'єкцією залежності через Spring
    // Spring автоматично підставить OrderRepository
    public OrderController(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    // Метод для отримання конкретного замовлення за його id
    // @GetMapping("/{id}") — відповідає за GET-запит на URL /orders/{id}
    // @PathVariable дозволяє отримати значення id з URL
    @GetMapping("/{id}")
    public Optional<Order> getOrderById(@PathVariable Long id) {
        // Повертаємо результат пошуку замовлення через репозиторій
        // Optional означає, що замовлення може бути відсутнє
        return orderRepository.findById(id);
    }

    // Метод для отримання всіх замовлень
    // GET-запит на URL /orders без додаткових параметрів
    @GetMapping
    public List<Order> getAllOrders() {
        // Повертаємо список усіх замовлень з бази даних
        return orderRepository.findAll();
    }

    // Метод для створення нового замовлення
    // POST-запит на URL /orders
    // @RequestBody автоматично перетворює JSON з запиту на об'єкт Order
    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        // Зберігаємо нове замовлення в базі та повертаємо його
        return orderRepository.save(order);
    }

    // Метод для видалення замовлення за id
    // DELETE-запит на URL /orders/{id}
    @DeleteMapping("/{id}")
    public void deleteOrder(@PathVariable Long id) {
        // Виконуємо видалення замовлення через репозиторій
        orderRepository.deleteById(id);
    }

    // Метод для оновлення замовлення
    // PUT-запит на URL /orders/{id}
    // @RequestBody перетворює JSON на об'єкт Order
    @PutMapping("/{id}")
    public Order updateOrder(@PathVariable Long id, @RequestBody Order updatedOrder) {
        // Шукаємо замовлення за id
        return orderRepository.findById(id)
                .map(order -> {
                    // Якщо замовлення знайдено, оновлюємо необхідні поля
                    order.setTotalCost(updatedOrder.getTotalCost()); // оновлюємо суму
                    order.setProducts(updatedOrder.getProducts());   // оновлюємо список продуктів
                    order.setCreatedAt(updatedOrder.getCreatedAt()); // оновлюємо дату створення (можна залишити стару)
                    // Зберігаємо оновлене замовлення в базі
                    return orderRepository.save(order);
                })
                // Якщо замовлення не знайдено, створюємо нове з заданим id
                .orElseGet(() -> {
                    updatedOrder.setId(id); // задаємо id новому замовленню
                    return orderRepository.save(updatedOrder); // зберігаємо нове замовлення
                });
    }
}
