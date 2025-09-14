package com.example.app.orders_app;

// Імпортуємо клас Dotenv для роботи з файлом .env
// - дозволяє зчитувати змінні оточення з файлу .env
import io.github.cdimascio.dotenv.Dotenv;


// Імпортуємо Spring Boot класи для запуску додатка
import org.springframework.boot.SpringApplication;
// - @SpringBootApplication: позначає цей клас як точку входу Spring Boot додатка
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Позначаємо клас як головний клас Spring Boot додатка
@SpringBootApplication
public class OrdersAppApplication {

	public static void main(String[] args) {
		// Завантажуємо змінні оточення з файлу .env
		Dotenv dotenv = Dotenv.load();
		// Встановлюємо змінні середовища для підключення до бази даних
		System.setProperty("DB_USER", dotenv.get("DB_USER"));
		System.setProperty("DB_PASSWORD", dotenv.get("DB_PASSWORD"));
		System.setProperty("DB_NAME", dotenv.get("DB_NAME"));

		// Запускаємо Spring Boot додаток
		SpringApplication.run(OrdersAppApplication.class, args);
	}
}
