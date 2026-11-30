package semester1.practice12;
import java.util.*;

import semester1.practice12.task19.Student;
import semester1.practice12.task20.Point2D;
import semester1.practice12.task21.ConfigManager;
import semester1.practice12.task22.Product;
import semester1.practice12.task22.StoreCatalog;
import semester1.practice12.task23.*;
import semester1.practice12.task24.*;
import semester1.practice12.task27.Vector2D;
import semester1.practice12.task28.Transaction;


public class Practice13 {
    public static void main(String[] args) {
        System.out.println("\n\nЗавдання 1: Перший HashMap — Телефонна книга");
        HashMap<String, String> phoneBook = new HashMap<>();
        phoneBook.put("Олег", "+380501112233");
        phoneBook.put("Анна", "+380672223344");
        phoneBook.put("Максим", "+380933334455");
        phoneBook.put("Ірина", "+380664445566");
        System.out.println(phoneBook.get("Анна"));
        System.out.println(phoneBook.get("Тарас"));
        phoneBook.put("+380501112233", "+380671112233");
        phoneBook.remove("Максим");
        System.out.println(phoneBook.size());

        System.out.println("\n\nЗавдання 2: Безпечне читання з getOrDefault() та перевірки containsKey / containsValue");
        HashMap<String, Double> currencyRates = new HashMap<>();
        currencyRates.put("USD", 41.2);
        currencyRates.put("EUR", 44.8);
        currencyRates.put("GBP", 52.1);
        double uah1 = convertToUah(currencyRates, "USD", 100.0);
        System.out.println("100 USD у гривнях: " + uah1);
        double uah2 = convertToUah(currencyRates, "JPY", 5000.0);
        System.out.println("Результат для невідомої валюти: " + uah2);
        double plnRate = currencyRates.getOrDefault("PLN", 0.0);
        System.out.println("Курс PLN (за замовчуванням): " + plnRate);
        boolean hasEurRate = currencyRates.containsValue(44.8);
        System.out.println("Чи є курс 44.8 у мапі? " + hasEurRate);

        System.out.println("\n\nЗавдання 3: put() проти putIfAbsent() і replace()");
        HashMap<String, String> settings = new HashMap<>();
        settings.put("theme", "dark");
        settings.put("lang", "uk");
        settings.putIfAbsent("theme", "light");
        settings.putIfAbsent("fontSize", "14");
        settings.replace("lang", "en");
        settings.replace("missingKey", "123");
        System.out.println(settings.replace("lang", "en"));
        System.out.println(settings.putIfAbsent("fontSize", "14"));
        System.out.println(settings);

        System.out.println("\n\nЗавдання 4: Міні-перекладач слів (регістронезалежний пошук)");
        HashMap<String, String> dict = new HashMap<>();
        dict.put("apple", "яблуко");
        dict.put("book", "книга");
        dict.put("cat", "кіт");
        System.out.println(translate(dict, "Apple"));
        System.out.println(translate(dict, "  BOOK  "));

        System.out.println("\n\nЗавдання 5: Перевірка логіна та пароля (проста авторизація)");
        HashMap<String, String> credentials = new HashMap<>();
        credentials.put("admin", "12345");
        credentials.put("olena", "qwerty");
        credentials.put("taras", "java2026");
        credentials.put("guest", "guest");
        System.out.println("Спроба 1 " + login(credentials, "taras", "java2026"));
        System.out.println("Спроба 2 " + login(credentials, "olena", "wrongpass"));
        System.out.println("Спроба 3 " + login(credentials, "unknown_user", "12345"));

        System.out.println("\n\nЗавдання 6: Оновлення балансу клієнтів у кав'ярні (бонусні бали)");
        HashMap<String, Integer> bonuses = new HashMap<>();
        addPoints(bonuses, "gogo", 99);
        System.out.println("після першого візиту gogo " + bonuses);
        addPoints(bonuses, "gogo", 67);
        boolean success1 = spendPoints(bonuses, "gogo", 60);
        System.out.println("Списання 60 балів у gogo успішне? " + success1 + " | Залишок: " + bonuses.get("gogo"));
        boolean success2 = spendPoints(bonuses, "Олена", 50);
        System.out.println("Списання ще 100 балів у gogo успішне? " + success2 + " | Залишок: " + bonuses.get("gogo"));
        boolean success3 = spendPoints(bonuses, "Невідомий", 10);
        System.out.println("Списання у невідомого клієнта: " + success3);

        System.out.println("\n\nблок 2\nЗавдання 7: Три способи обходу HashMap");
        HashMap<String, Integer> grades = new HashMap<>();
        grades.put("Java", 95);
        grades.put("Math", 84);
        grades.put("SQL", 90);
        grades.put("Git", 100);
        grades.put("English", 78);
        for (String subject : grades.keySet()) {
            System.out.println("- " + subject);
        }
        int sum = 0;
        for (int score : grades.values()) {
            sum += score;
        }
        double average = grades.isEmpty() ? 0.0 : (double) sum / grades.size();
        System.out.println("\n=== Сума та середній бал (values) ===");
        System.out.println("Сума балів: " + sum);
        System.out.printf("Середній бал: %.2f%n", average);
        System.out.println("\n=== Таблиця успішності (entrySet) ===");
        for (Map.Entry<String, Integer> entry : grades.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        System.out.println("\n\nЗавдання 8: Пошук найдорожчого та найдешевшого товару в HashMap");
        HashMap<String, Double> menu = new HashMap<>();
        menu.put("Еспресо", 45.0);
        menu.put("Капучино", 65.0);
        menu.put("Сирники", 120.0);
        menu.put("Борщ український", 145.0);
        menu.put("Салат Цезар", 165.0);
        menu.put("Чай зелений", 40.0);
        if (menu.isEmpty()) {
            System.out.println("Меню порожнє.");
            return;
        }
        Map.Entry<String, Double> firstEntry = menu.entrySet().iterator().next();
        String maxDish = firstEntry.getKey();
        double maxPrice = firstEntry.getValue();
        String minDish = firstEntry.getKey();
        double minPrice = firstEntry.getValue();
        for (Map.Entry<String, Double> entry : menu.entrySet()) {
            String dish = entry.getKey();
            double price = entry.getValue();
            sum += price;
            if (price > maxPrice) {
                maxPrice = price;
                maxDish = dish;
            }
            if (price < minPrice) {
                minPrice = price;
                minDish = dish;
            }
        }
        double averagePrice = sum / menu.size();
        System.out.println("Найдорожча страва: " + maxDish + " (" + maxPrice + " грн)");
        System.out.println("Найдешевша страва: " + minDish + " (" + minPrice + " грн)");
        System.out.printf("Середня ціна по меню: " + averagePrice + " грн");

        System.out.println("\n\nЗавдання 9: Масове оновлення цін (підвищення на відсоток)");
        HashMap<String, Double> prices = new HashMap<>();
        prices.put("Ноутбук", 30000.0);
        prices.put("Мишка", 800.0);
        prices.put("Клавіатура", 2000.0);
        prices.put("Монітор", 10000.0);
        prices.put("Навушники", 1500.0);
        System.out.println("Початкові ціни: " + prices);
        applyPercentChange(prices, 10.0);
        System.out.println("Після підвищення на 10%: " + prices);
        applyPercentChange(prices, -5.0);
        System.out.println("Після зниження на 5%: " + prices);

        System.out.println("\n\nЗавдання 10: Демонстрація ConcurrentModificationException та правильне видалення через Iterator");
        HashMap<String, Integer> stock = new HashMap<>();
        stock.put("Ноутбук", 5);
        stock.put("Мишка", 12);
        stock.put("Навушники", 0);
        stock.put("Клавіатура", 7);
        stock.put("Кабель HDMI", 0);
        stock.put("Монітор", 3);
        System.out.println("Початковий склад: " + stock);
        try {
            for (String key : stock.keySet()) {
                if (stock.get(key) <= 0) {
                    stock.remove(key);
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("Спіймано очікуваний виняток: " + e.getClass().getSimpleName()
                    + " (не можна видаляти через stock.remove() у for-each!)");
        }
        Iterator<Map.Entry<String, Integer>> it = stock.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();
            if (entry.getValue() <= 0) {
                it.remove();
            }
        }
        System.out.println("Склад після очищення нульових залишків: " + stock);

        System.out.println("\n\nЗавдання 11: Фільтрація студентів за прохідним балом (повернення нової мапи)");
        HashMap<String, Integer> results = new HashMap<>();
        results.put("Коваленко", 85);
        results.put("Бондаренко", 54);
        results.put("Ткаченко", 92);
        results.put("Кравченко", 60);
        results.put("Олійник", 48);
        results.put("Шевчук", 77);
        results.put("Мельник", 59);
        HashMap<String, Integer> passedStudents = filterPassed(results, 60);
        System.out.println("Усього студентів у вихідному списку: " + results.size());
        System.out.println("Склали іспит (" + passedStudents.size() + " осіб): " + passedStudents);

        System.out.println("\n\nЗавдання 12: Пошук усіх ключів за заданим значенням");
        HashMap<String, String> countryByCity = new HashMap<>();
        countryByCity.put("Київ", "Україна");
        countryByCity.put("Львів", "Україна");
        countryByCity.put("Варшава", "Польща");
        countryByCity.put("Краків", "Польща");
        countryByCity.put("Берлін", "Німеччина");
        ArrayList<String> ukraineCities = findCitiesByCountry(countryByCity, "Україна");
        ArrayList<String> polandCities = findCitiesByCountry(countryByCity, "Польща");
        System.out.println("Міста України: " + ukraineCities);
        System.out.println("Міста Польщі: " + polandCities);

        System.out.println("\n\nблок 3\nЗавдання 13: Підрахунок частоти слів у реченні (Word Frequency)");
        String text = "Java це мова і Java це інструмент і Java це круто";
        String[] words = text.toLowerCase().split(" ");
        HashMap<String, Integer> wordCounts = new HashMap<>();
        for (String word : words) {
            wordCounts.put(word, wordCounts.getOrDefault(word, 0) + 1);
        }
        String mostFrequentWord = "";
        int maxCount = 0;
        System.out.println("Таблиця частоти слів:");
        for (Map.Entry<String, Integer> entry : wordCounts.entrySet()) {
            String word = entry.getKey();
            int count = entry.getValue();
            System.out.println("  '" + word + "' -> " + count + " раз(и)");
            if (count > maxCount) {
                maxCount = count;
                mostFrequentWord = word;
            }
        }
        System.out.println("Найчастіше слово: '" + mostFrequentWord + "' (зустрічається " + maxCount + " разів)");

        System.out.println("\n\nЗавдання 14: Підрахунок частоти літер у слові та перевірка анаграм");
        System.out.println("Частота літер у 'listen': " + countChars("listen"));
        System.out.println("'listen' і 'silent' — анаграми? " + areAnagrams("listen", "silent"));
        System.out.println("'Java' і 'avaj' — анаграми? " + areAnagrams("Java", "avaj"));
        System.out.println("'hello' і 'world' — анаграми? " + areAnagrams("hello", "world"));

        System.out.println("\n\nЗавдання 15: Система голосування за старосту групи");
        ArrayList<String> ballots = new ArrayList<>();
        ballots.add("Олег");
        ballots.add("Анна");
        ballots.add("Олег");
        ballots.add("Максим");
        ballots.add("Анна");
        ballots.add("Олег");
        ballots.add("Ірина");
        ballots.add("Олег");
        ballots.add("Анна");
        ballots.add("Максим");
        ballots.add("Олег");
        ballots.add("Анна");
        HashMap<String, Integer> tally = new HashMap<>();
        for (String candidate : ballots) {
            tally.put(candidate, tally.getOrDefault(candidate, 0) + 1);
        }
        int totalVotes = ballots.size();
        String winner = "";
        int maxVotes = 0;
        System.out.println("Підсумки голосування (усього голосів: " + totalVotes + "):");
        for (Map.Entry<String, Integer> entry : tally.entrySet()) {
            String candidate = entry.getKey();
            int votes = entry.getValue();
            double percentage = (votes * 100.0) / totalVotes;
            System.out.printf("  %s: %d голосів (%.1f%%)%n", candidate, votes, percentage);
            if (votes > maxVotes) {
                maxVotes = votes;
                winner = candidate;
            }
        }
        System.out.println("Переможець виборів старости: " + winner + " (" + maxVotes + " голосів)");

        System.out.println("\n\nЗавдання 16: Підсумування продажів за категоріями товарів");
        String[] categories = {"Їжа", "Техніка", "Їжа", "Одяг", "Техніка", "Їжа"};
        double[] amounts = {250.0, 12000.0, 180.5, 1500.0, 4500.0, 320.0};
        HashMap<String, Double> totalByCategory = new HashMap<>();
        for (int i = 0; i < categories.length; i++) {
            String category = categories[i];
            double amount = amounts[i];
            totalByCategory.put(category, totalByCategory.getOrDefault(category, 0.0) + amount);
        }
        String topCategory = "";
        double maxAmount = 0.0;
        System.out.println("Витрати за категоріями:");
        for (Map.Entry<String, Double> entry : totalByCategory.entrySet()) {
            String category = entry.getKey();
            double total = entry.getValue();
            System.out.println(category + ": " + total + " грн");
            if (total > maxAmount) {
                maxAmount = total;
                topCategory = category;
            }
        }
        System.out.println("Найбільші витрати у категорії '" + topCategory + "': " + maxAmount + " грн");

        System.out.println("\n\nЗавдання 17: Об'єднання двох складів (mergeMaps)");
        HashMap<String, Integer> warehouseA = new HashMap<>();
        warehouseA.put("Ноутбук", 4);
        warehouseA.put("Мишка", 15);
        warehouseA.put("Клавіатура", 8);
        HashMap<String, Integer> warehouseB = new HashMap<>();
        warehouseB.put("Мишка", 10);
        warehouseB.put("Монітор", 6);
        warehouseB.put("Ноутбук", 3);
        HashMap<String, Integer> merged = mergeStocks(warehouseA, warehouseB);
        System.out.println("Склад A (незмінний): " + warehouseA);
        System.out.println("Склад B (незмінний): " + warehouseB);
        System.out.println("Об'єднаний склад:    " + merged);

        System.out.println("\n\nЗавдання 18: Перевірка наявності товарів для замовлення (кошик vs склад)");
        HashMap<String, Integer> warehouse = new HashMap<>();
        warehouse.put("Ноутбук", 5);
        warehouse.put("Мишка", 10);
        warehouse.put("Клавіатура", 4);
        warehouse.put("Монітор", 2);
        HashMap<String, Integer> order1 = new HashMap<>();
        order1.put("Ноутбук", 2);
        order1.put("Мишка", 3);
        processOrder(warehouse, order1, "Замовлення #1");
        HashMap<String, Integer> order2 = new HashMap<>();
        order2.put("Монітор", 5);
        order2.put("Вебкамера", 1);
        processOrder(warehouse, order2, "Замовлення #2");

        System.out.println("\n\nблок 4\nЗавдання 19: Довідник студентів за номером квитка (HashMap<String, Student>)");
        HashMap<String, Student> registry = new HashMap<>();
        Student s1 = new Student("ST-101", "Олена Коваль", 88.5);
        Student s2 = new Student("ST-102", "Максим Бондар", 55.0);
        Student s3 = new Student("ST-103", "Ірина Ткач", 94.0);
        Student s4 = new Student("ST-104", "Денис Мельник", 47.5);
        registry.put(s1.getId(), s1);
        registry.put(s2.getId(), s2);
        registry.put(s3.getId(), s3);
        registry.put(s4.getId(), s4);
        System.out.println("Початковий реєстр студентів:");
        printRegistry(registry);
        Student found = registry.get("ST-102");
        if (found != null) {
            found.setGpa(72.0);
            System.out.println("Оновлено GPA для ST-102: " + found);
        }
        Iterator<Map.Entry<String, Student>> it1 = registry.entrySet().iterator();
        while (it1.hasNext()) {
            Map.Entry<String, Student> entry = it1.next();
            if (entry.getValue().getGpa() < 60.0) {
                it1.remove();
            }
        }
        System.out.println("Реєстр після видалення студентів із GPA < 60.0:");
        printRegistry(registry);

        System.out.println("\n\nЗавдання 20: Власний клас як ключ у HashMap (Point2D з equals() і hashCode())");
        HashMap<Point2D, String> mapCells = new HashMap<>();
        mapCells.put(new Point2D(0, 0), "Ліс");
        mapCells.put(new Point2D(1, 2), "Річка");
        mapCells.put(new Point2D(2, 3), "Місто");
        mapCells.put(new Point2D(4, 1), "Ліс");
        Point2D queryPoint = new Point2D(2, 3);
        String terrain = mapCells.get(queryPoint);
        System.out.println("Клітинка " + queryPoint + " -> " + terrain);
        System.out.println("\nУсі клітинки на карті:");
        for (Map.Entry<Point2D, String> entry : mapCells.entrySet()) {
            System.out.println("  " + entry.getKey() + " : " + entry.getValue());
        }

        System.out.println("\n\nЗавдання 21: Інкапсуляція та захисна копія HashMap (ConfigManager)");
        ConfigManager cfg = new ConfigManager();
        cfg.setParam("theme", "dark");
        cfg.setParam("timeout", "30");
        cfg.setParam("region", "UA");
        cfg.setParam("", "ignored");
        cfg.setParam(null, "ignoredToo");
        System.out.println("Параметр 'theme': " + cfg.getParam("theme", "light"));
        System.out.println("Параметр 'retries' (за замовчуванням): " + cfg.getParam("retries", "3"));
        HashMap<String, String> copy = cfg.getAllParamsCopy();
        System.out.println("Отримана копія перед clear(): " + copy);
        copy.clear();
        System.out.println("Копія після виклику copy.clear(): " + copy);
        System.out.println("Внутрішні параметри ConfigManager після clear() копії: " + cfg.getAllParamsCopy());

        System.out.println("\n\nЗавдання 22: Композиція — Інтернет-магазин (StoreCatalog + Product)");
        StoreCatalog catalog = new StoreCatalog();
        System.out.println("Додано SKU-1? " + catalog.addProduct(new Product("SKU-1", "Мишка бездротова", 750.0)));
        System.out.println("Додано SKU-2? " + catalog.addProduct(new Product("SKU-2", "Механічна клавіатура", 2400.0)));
        System.out.println("Додано SKU-3? " + catalog.addProduct(new Product("SKU-3", "Ігровий ноутбук", 38000.0)));
        System.out.println("Додано SKU-4? " + catalog.addProduct(new Product("SKU-4", "Килимок XL", 450.0)));
        System.out.println("Повторне додавання SKU-1? " + catalog.addProduct(new Product("SKU-1", "Інша мишка", 900.0)));
        System.out.println("\nПошук SKU-2: " + catalog.findBySku("SKU-2"));
        System.out.println("Пошук SKU-999: " + catalog.findBySku("SKU-999"));
        System.out.printf("Середня ціна до видалення: %.2f грн%n", catalog.getAveragePrice());
        catalog.removeExpensive(2000.0);
        System.out.println("\nКаталог після видалення товарів дорожчих за 2000.0 грн:");
        for (Map.Entry<String, Product> entry : catalog.getProductsCopy().entrySet()) {
            System.out.println("  " + entry.getKey() + " => " + entry.getValue());
        }
        System.out.println("Середня ціна після видалення: "+catalog.getAveragePrice()+" грн");

        System.out.println("\n\nЗавдання 23: Поліморфізм — Реєстр геометричних фігур (HashMap<String, Shape>)");
        HashMap<String, Shape> canvas = new HashMap<>();
        Shape c1 = new Circle("C-1", 3.0);
        Shape c2 = new Circle("C-2", 1.5);
        Shape r1 = new Rectangle("R-1", 4.0, 5.0);
        Shape r2 = new Rectangle("R-2", 2.0, 3.0);
        canvas.put(c1.getId(), c1);
        canvas.put(c2.getId(), c2);
        canvas.put(r1.getId(), r1);
        canvas.put(r2.getId(), r2);
        System.out.println("Усі фігури на полотні:");
        for (Map.Entry<String, Shape> entry : canvas.entrySet()) {
            System.out.printf("  %s => %s (площа: %.2f)%n",
                    entry.getKey(), entry.getValue(), entry.getValue().getArea());
        }
        Shape foundCircle = canvas.get("C-1");
        if (foundCircle != null) {
            System.out.printf("%nЗнайдено фігуру C-1: %s, площа = %.2f%n",
                    foundCircle, foundCircle.getArea());
        }
        double totalArea = 0.0;
        for (Shape shape : canvas.values()) {
            totalArea += shape.getArea();
        }
        System.out.printf("Сумарна площа всіх фігур: %.2f%n", totalArea);
        Iterator<Map.Entry<String, Shape>> it3 = canvas.entrySet().iterator();
        while (it3.hasNext()) {
            Map.Entry<String, Shape> entry = it3.next();
            if (entry.getValue().getArea() < 15.0) {
                it3.remove();
            }
        }
        System.out.println("\nФігури після видалення тих, що мають площу < 15.0:");
        for (Map.Entry<String, Shape> entry : canvas.entrySet()) {
            System.out.printf("  %s => %s (площа: %.2f)%n",
                    entry.getKey(), entry.getValue(), entry.getValue().getArea());
        }

        System.out.println("\n\nЗавдання 24: Поліморфізм — Обробники команд (HashMap<String, Command>)");
        HashMap<String, Command> commands = new HashMap<>();
        commands.put("/help", new HelpCommand());
        commands.put("/status", new StatusCommand());
        commands.put("/version", new VersionCommand());
        String[] input = {"/help", "/status", "/unknown", "/version"};
        for (String name : input) {
            System.out.println("Введено команду: " + name);
            Command cmd = commands.get(name);
            if (cmd != null) {
                cmd.execute();
            } else {
                System.out.println("  Невідома команда. Введіть /help для довідки.");
            }
        }

        System.out.println("\n\nблок 5\nЗавдання 25: Групування студентів за номером групи (HashMap<String, ArrayList<String>>)");
        HashMap<String, ArrayList<String>> groups = new HashMap<>();
        addStudentToGroup(groups, "КН-11", "Олег Коваленко");
        addStudentToGroup(groups, "КН-11", "Анна Шевченко");
        addStudentToGroup(groups, "КН-12", "Максим Бондар");
        addStudentToGroup(groups, "ІПЗ-11", "Ірина Ткаченко");
        addStudentToGroup(groups, "КН-11", "Денис Кравченко");
        addStudentToGroup(groups, "ІПЗ-12", "Софія Мельник");
        System.out.println("Розподіл студентів по групах:");
        for (Map.Entry<String, ArrayList<String>> entry : groups.entrySet()) {
            String groupName = entry.getKey();
            ArrayList<String> students = entry.getValue();
            System.out.println("  Група " + groupName + " (" + students.size() + " студент(ів)): " + students);
        }

        System.out.println("\n\nЗавдання 26: Теги статей та унікальні учасники подій (HashMap<String, HashSet<String>>)");
        HashMap<String, HashSet<String>> eventVisitors = new HashMap<>();
        registerVisitor(eventVisitors, "Java Meetup", "Олег");
        registerVisitor(eventVisitors, "Java Meetup", "Анна");
        registerVisitor(eventVisitors, "Java Meetup", "Олег");
        registerVisitor(eventVisitors, "Java Meetup", "Максим");
        registerVisitor(eventVisitors, "Java Meetup", "Анна");
        registerVisitor(eventVisitors, "Hackathon", "Анна");
        registerVisitor(eventVisitors, "Hackathon", "Ірина");
        registerVisitor(eventVisitors, "Hackathon", "Максим");
        registerVisitor(eventVisitors, "Hackathon", "Ірина");
        registerVisitor(eventVisitors, "Hackathon", "Тарас");
        System.out.println("Учасники подій:");
        for (Map.Entry<String, HashSet<String>> entry : eventVisitors.entrySet()) {
            System.out.println("  " + entry.getKey() + " (" + entry.getValue().size() + "): " + entry.getValue());}
        HashSet<String> meetupSet = eventVisitors.get("Java Meetup");
        HashSet<String> hackathonSet = eventVisitors.get("Hackathon");
        HashSet<String> commonVisitors = new HashSet<>();
        if (meetupSet != null && hackathonSet != null) {
            commonVisitors.addAll(meetupSet);
            commonVisitors.retainAll(hackathonSet);}
        System.out.println("\nСпільні відвідувачі 'Java Meetup' і 'Hackathon': " + commonVisitors);

        System.out.println("\n\nЗавдання 27: Математичний аналіз — Словник довжин векторів (HashMap<String, Vector2D>)");
        HashMap<String, Vector2D> vectors = new HashMap<>();
        vectors.put("v1", new Vector2D(3.0, 4.0));
        vectors.put("v2", new Vector2D(1.0, 2.0));
        vectors.put("v3", new Vector2D(6.0, 8.0));
        vectors.put("v4", new Vector2D(-5.0, 12.0));
        vectors.put("v5", new Vector2D(0.0, 7.0));
        HashMap<String, Double> lengths = new HashMap<>();
        String maxVectorName = "";
        double maxLength = -1.0;
        for (Map.Entry<String, Vector2D> entry : vectors.entrySet()) {
            String name = entry.getKey();
            Vector2D vector = entry.getValue();
            double len = vector.length();
            lengths.put(name, len);
            if (len > maxLength) {
                maxLength = len;
                maxVectorName = name;}
        }
        System.out.println("Довжини векторів:");
        for (Map.Entry<String, Double> entry : lengths.entrySet()) {System.out.println("  "+entry.getKey()+" -> "+entry.getValue());}
        Vector2D longestVector = vectors.get(maxVectorName);
        System.out.println("Вектор із максимальною довжиною: "+maxVectorName+" "+longestVector+", довжина = "+maxLength);

        System.out.println("\n\nЗавдання 28: Аналітика банківських транзакцій по клієнтах");
        ArrayList<Transaction> transactions = new ArrayList<>();
        transactions.add(new Transaction("Олег", 1000.0));
        transactions.add(new Transaction("Анна", 2500.0));
        transactions.add(new Transaction("Олег", -350.0));
        transactions.add(new Transaction("Максим", 1800.0));
        transactions.add(new Transaction("Анна", -700.0));
        transactions.add(new Transaction("Олег", 500.0));
        transactions.add(new Transaction("Максим", -400.0));
        transactions.add(new Transaction("Анна", 1200.0));
        HashMap<String, Double> finalBalances = new HashMap<>();
        HashMap<String, Integer> txCounts = new HashMap<>();
        for (Transaction tx : transactions) {
            String client = tx.getClient();
            double amount = tx.getAmount();
            finalBalances.put(client, finalBalances.getOrDefault(client, 0.0) + amount);
            txCounts.put(client, txCounts.getOrDefault(client, 0) + 1);}
        String topClient = "";
        double maxBalance = Double.NEGATIVE_INFINITY;
        System.out.println("Звіт по клієнтах:");
        for (Map.Entry<String, Double> entry : finalBalances.entrySet()) {
            String client = entry.getKey();
            double balance = entry.getValue();
            int count = txCounts.getOrDefault(client, 0);
            System.out.printf(client+": баланс = "+balance+" грн, кількість операцій ="+count+"\n");
            if (balance > maxBalance) {
                maxBalance = balance;
                topClient = client;}
        }

        System.out.println("\n\nЗавдання 29: Ігровий інвентар та рецепти крафту (HashMap<String, Integer>)");
        HashMap<String, Integer> inventory = new HashMap<>();
        inventory.put("Wood", 5);
        inventory.put("Iron", 3);
        inventory.put("Coal", 2);
        HashMap<String, Integer> swordRecipe = new HashMap<>();
        swordRecipe.put("Iron", 2);
        swordRecipe.put("Wood", 1);
        System.out.println("Початковий інвентар: " + inventory);
        System.out.println("Рецепт меча: " + swordRecipe);
        boolean firstCraft = craftItem(inventory, swordRecipe);
        System.out.println("\nКрафт меча #1 успішний? " + firstCraft);
        System.out.println("Інвентар після першого крафту: " + inventory);
        boolean secondCraft = craftItem(inventory, swordRecipe);
        System.out.println("\nКрафт меча #2 успішний? " + secondCraft);
        System.out.println("Інвентар після невдалого другого крафту: " + inventory);

        System.out.println("______________________________________________________________________________");
    }

    //завдання 2
    public static double convertToUah(HashMap<String, Double> rates, String currency, double amount) {
        if (!rates.containsKey(currency)) {
            System.out.println("попердженя валюти " + currency + " немає в списку валют");
            return 0.0;
        }
        return amount * rates.get(currency);
    }

    //завдання 3
    public static String translate(HashMap<String, String> dict, String word) {
        if (word == null) {
            return "Невідомо";
        }
        String normalized = word.trim().toLowerCase();
        return dict.getOrDefault(normalized, "Переклад не знайдено");
    }

    //завдання 5
    public static String login(HashMap<String, String> db, String user, String pass) {
        if (!db.containsKey(user)) {
            return "Користувача не знайдено";
        }
        if (db.get(user).equals(pass)) {
            return "Вхід успішний";
        }
        return "Невірний пароль";
    }

    //завдання 6
    public static void addPoints(HashMap<String, Integer> map, String client, int points) {
        if (points <= 0) {
            return;
        }
        int updatedPoints = map.getOrDefault(client, 0) + points;
        map.put(client, updatedPoints);
    }

    public static boolean spendPoints(HashMap<String, Integer> map, String client, int cost) {
        int currentPoints = map.getOrDefault(client, 0);
        if (cost <= 0 || currentPoints < cost) {
            return false;
        }
        map.put(client, currentPoints - cost);
        return true;

    }

    //завдання 9
    public static void applyPercentChange(HashMap<String, Double> prices, double percent) {
        for (Map.Entry<String, Double> entry : prices.entrySet()) {
            double oldPrice = entry.getValue();
            double newPrice = oldPrice * (1 + percent / 100.0);
            newPrice = Math.round(newPrice * 100.0) / 100.0;
            entry.setValue(newPrice);
        }
    }

    //завдання 11
    public static HashMap<String, Integer> filterPassed(HashMap<String, Integer> all, int minScore) {
        HashMap<String, Integer> passed = new HashMap<>();
        for (Map.Entry<String, Integer> entry : all.entrySet()) {
            if (entry.getValue() >= minScore) {
                passed.put(entry.getKey(), entry.getValue());
            }
        }
        return passed;
    }

    //завдання 12
    public static ArrayList<String> findCitiesByCountry(HashMap<String, String> map, String targetCountry) {
        ArrayList<String> cities = new ArrayList<>();
        if (targetCountry == null) {
            return cities;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (targetCountry.equals(entry.getValue())) {
                cities.add(entry.getKey());
            }
        }
        return cities;
    }

    //завдання 14
    public static HashMap<Character, Integer> countChars(String text) {
        HashMap<Character, Integer> charCounts = new HashMap<>();
        if (text == null) {
            return charCounts;
        }
        for (char ch : text.toLowerCase().toCharArray()) {
            if (ch == ' ') {
                continue;
            }
            charCounts.put(ch, charCounts.getOrDefault(ch, 0) + 1);
        }
        return charCounts;
    }

    public static boolean areAnagrams(String a, String b) {
        if (a == null || b == null) {
            return false;
        }
        return countChars(a).equals(countChars(b));
    }

    //завдання 17
    public static HashMap<String, Integer> mergeStocks(HashMap<String, Integer> a, HashMap<String, Integer> b) {
        HashMap<String, Integer> merged = new HashMap<>();

        if (a != null) {
            for (Map.Entry<String, Integer> entry : a.entrySet()) {
                String item = entry.getKey();
                int qty = entry.getValue();
                merged.put(item, merged.getOrDefault(item, 0) + qty);
            }
        }

        if (b != null) {
            for (Map.Entry<String, Integer> entry : b.entrySet()) {
                String item = entry.getKey();
                int qty = entry.getValue();
                merged.put(item, merged.getOrDefault(item, 0) + qty);
            }
        }

        return merged;
    }

    //завдання 18
    public static void processOrder(HashMap<String, Integer> warehouse, HashMap<String, Integer> order, String orderTitle) {
        System.out.println("--- " + orderTitle + " ---");
        if (canFulfillOrder(warehouse, order)) {
            for (Map.Entry<String, Integer> entry : order.entrySet()) {
                String item = entry.getKey();
                int needed = entry.getValue();
                warehouse.put(item, warehouse.get(item) - needed);
            }
            System.out.println("Замовлення виконано! Залишки на складі: " + warehouse);
        } else {
            System.out.println("Замовлення неможливо виконати. Не вистачає товарів:");
            for (Map.Entry<String, Integer> entry : order.entrySet()) {
                String item = entry.getKey();
                int needed = entry.getValue();
                int available = warehouse.getOrDefault(item, 0);
                if (available < needed) {
                    System.out.println("  - " + item + ": потрібно " + needed + ", на складі " + available + " (бракує " + (needed - available) + ")");
                }
            }
            System.out.println("Склад не змінено: " + warehouse);
        }
    }

    public static boolean canFulfillOrder(HashMap<String, Integer> warehouse, HashMap<String, Integer> order) {
        if (order == null || order.isEmpty()) {
            return true;
        }
        if (warehouse == null) {
            return false;
        }
        for (Map.Entry<String, Integer> entry : order.entrySet()) {
            String item = entry.getKey();
            int needed = entry.getValue();
            int available = warehouse.getOrDefault(item, 0);
            if (available < needed) {
                return false;
            }
        }
        return true;
    }

    //завдання 19
    private static void printRegistry(HashMap<String, Student> registry) {
        for (Map.Entry<String, Student> entry : registry.entrySet()) {System.out.println("  " + entry.getKey() + " => " + entry.getValue());}
    }
    //задвання 25
    public static void addStudentToGroup(HashMap<String, ArrayList<String>> groups, String groupName, String studentName) {
        if (!groups.containsKey(groupName)) {groups.put(groupName, new ArrayList<>());}
        groups.get(groupName).add(studentName);
    }
    //завдання 26
    public static void registerVisitor(HashMap<String, HashSet<String>> map, String event, String visitor) {
        if (!map.containsKey(event)) {map.put(event, new HashSet<>());}
        map.get(event).add(visitor);
    }
    //завдання 29
    public static boolean craftItem(HashMap<String, Integer> inv, HashMap<String, Integer> recipe) {
        if (inv == null || recipe == null) {
            return false;}
        for (Map.Entry<String, Integer> entry : recipe.entrySet()) {
            String ingredient = entry.getKey();
            int needed = entry.getValue();
            int available = inv.getOrDefault(ingredient, 0);
            if (available < needed) {
                return false;}}

        for (Map.Entry<String, Integer> entry : recipe.entrySet()) {
            String ingredient = entry.getKey();
            int needed = entry.getValue();
            inv.put(ingredient, inv.get(ingredient) - needed);}
        Iterator<Map.Entry<String, Integer>> it = inv.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();
            if (entry.getValue() <= 0) {
                it.remove();}
        }
        return true;
    }


}