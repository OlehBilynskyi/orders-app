package com.example.app.orders_app.controller;

// Імпортуємо анотації для створення REST-контролера
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

// Позначаємо цей клас як REST-контролер
// Spring буде обробляти HTTP-запити і повертати JSON або текст
@RestController
public class PingController {

    // Вказуємо, що цей метод відповідає на GET-запит за URL /ping
    // Тобто при зверненні до http://localhost:8080/ping виконається цей метод
    @GetMapping("/ping")
    public String ping() {
        // Повертаємо простий текст "OK"
        // Це дозволяє перевірити, що додаток працює і підключення до сервера є
        return "OK";
    }
}

