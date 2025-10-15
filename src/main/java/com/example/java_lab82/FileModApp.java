package com.example.java_lab82;

import com.example.java_lab82.modules.FileModule;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.File;
import java.util.List;

@SpringBootApplication
public class FileModApp implements CommandLineRunner {

	@Autowired(required = false)
	private List<FileModule> modules = java.util.Collections.emptyList();

	public static void main(String[] args) {
		SpringApplication.run(FileModApp.class, args);
	}

	@Override
	public void run(String... args) {
		if (args.length == 0) {
			System.out.println("Использование: java -jar app.jar <путь к файлу или каталогу>");
			return;
		}

		File file = new File(args[0]);
		if (!file.exists()) {
			System.out.println("Путь не найден: " + file.getAbsolutePath());
			return;
		}

		// 1) Фильтруем модули по supports(...)
		var supported = modules.stream()
				.filter(m -> {
					try { return m.supports(file); }
					catch (Exception e) { return false; }
				})
				.toList();

		if (supported.isEmpty()) {
			System.out.println("Для этого пути модулей не найдено: " + file.getAbsolutePath());
			return;
		}

		// 2) Если ровно 1 модуль — запускаем сразу
		if (supported.size() == 1) {
			var mod = supported.get(0);
			System.out.println("Найден модуль: " + mod.name() + " — " + mod.description());
			try {
				mod.process(file);
			} catch (Exception e) {
				System.out.println("Ошибка при выполнении модуля: " + e.getMessage());
			}
			return;
		}

		// 3) Несколько модулей — показываем список и даём выбрать
		System.out.println("Доступные модули для: " + file.getAbsolutePath());
		for (int i = 0; i < supported.size(); i++) {
			var m = supported.get(i);
			System.out.printf("%d) %s — %s%n", i + 1, m.name(), m.description());
		}

		System.out.print("Выберите номер модуля: ");
		java.util.Scanner sc = new java.util.Scanner(System.in);
		int choice = -1;
		try {
			choice = Integer.parseInt(sc.nextLine());
		} catch (NumberFormatException ignored) { }

		if (choice < 1 || choice > supported.size()) {
			System.out.println("Некорректный номер. Выход.");
			return;
		}

		var selected = supported.get(choice - 1);
		System.out.println("Запуск: " + selected.name());
		try {
			selected.process(file);
		} catch (Exception e) {
			System.out.println("Ошибка при выполнении модуля: " + e.getMessage());
		}
	}
}