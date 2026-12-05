package semester1.practice14;

import semester1.practice14.task16.MutableKey;
import semester1.practice14.task17.Repository;
import semester1.practice14.task21.FrequencyCounter;
import semester1.practice14.task34.SimpleLruCache;
import semester1.practice14.task35.Department;
import semester1.practice14.task37.ProductRegistry;
import semester1.practice14.task39.*;
import semester1.practice14.task9.OrderStatus;

import java.time.DayOfWeek;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BinaryOperator;
import java.util.function.Predicate;

public class Practice14 {
    public static void main(String[] args) {
        System.out.println();
        String[] cities = {"Київ", "Львів", "Одеса", "Дніпро", "Харків", "Вінниця"};
        int[] populations = {2950, 720, 1010, 980, 1420, 370};
        Map<String, Integer> hashMap = new HashMap<>();
        Map<String, Integer> linkedHashMap = new LinkedHashMap<>();
        Map<String, Integer> treeMap = new TreeMap<>();
        for (int i = 0; i < cities.length; i++) {
            hashMap.put(cities[i], populations[i]);
            linkedHashMap.put(cities[i], populations[i]);
            treeMap.put(cities[i], populations[i]);
        }
        System.out.println("HashMap: порядок залежить від хеш-кодів і розміру таблиці (може виглядати хаотично)");
        System.out.println("HashMap:       " + hashMap);
        System.out.println("LinkedHashMap: зберігає точний порядок додавання записів");
        System.out.println("LinkedHashMap: " + linkedHashMap);
        System.out.println("TreeMap: автоматично сортує ключі за природним порядком (для String — за алфавітом)");
        System.out.println("TreeMap:       " + treeMap);

        System.out.println("\n\nЗавдання 2: Map не є Collection — три представлення (keySet, values, entrySet)");
        Map<String, Double> prices = new LinkedHashMap<>();
        prices.put("Клавіатура", 1450.0);
        prices.put("Миша", 890.0);
        prices.put("Монітор", 7800.0);
        prices.put("Навушники", 2100.0);
        prices.put("Килимок", 420.0);
        System.out.print("Назви товарів (keySet): ");
        for (String product : prices.keySet()) {
            System.out.print(product + " | ");
        }
        System.out.println();
        double totalSum = 0.0;
        for (Double price : prices.values()) {
            totalSum += price;
        }
        System.out.println("Сумарна вартість (values): " + totalSum + " грн");
        Map.Entry<String, Double> mostExpensive = null;
        for (Map.Entry<String, Double> entry : prices.entrySet()) {
            if (mostExpensive == null || entry.getValue() > mostExpensive.getValue()) {
                mostExpensive = entry;
            }
        }
        if (mostExpensive != null) {
            System.out.println("Найдорожчий товар (entrySet): " + mostExpensive.getKey()
                    + " (" + mostExpensive.getValue() + " грн)");
        }
        System.out.println("prices instanceof Map: " + (prices instanceof Map));
        System.out.println("prices instanceof Iterable: " + (prices instanceof Iterable));

        System.out.println("\n\nЗавдання 3: LinkedHashMap у режимі accessOrder = true (спостереження за порядком доступу)");

        Map<String, String> accessMap = new LinkedHashMap<>(16, 0.75f, true);

        accessMap.put("home", "Головна");
        accessMap.put("catalog", "Каталог");
        accessMap.put("cart", "Кошик");
        accessMap.put("profile", "Профіль");
        System.out.println("Початковий порядок ключів: " + accessMap.keySet());
        String homePage = accessMap.get("home");
        String catalogPage = accessMap.get("catalog");
        System.out.println("Прочитано сторінки: " + homePage + ", " + catalogPage);
        System.out.println("Порядок після get(\"home\") і get(\"catalog\"): " + accessMap.keySet());

        System.out.println("\n\nЗавдання 4: Мінімальний LRU-кеш із перевизначенням removeEldestEntry");
        Map<Integer, String> lruCache = new LinkedHashMap<>(4, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<Integer, String> eldest) {
                return size() > 3;
            }
        };
        lruCache.put(1, "One");
        lruCache.put(2, "Two");
        lruCache.put(3, "Three");
        lruCache.get(1);
        lruCache.put(4, "Four");
        System.out.println("Стан LRU-кешу після додавання ключа 4: " + lruCache);
        System.out.println("Чи містить ключ 2: " + lruCache.containsKey(2));

        System.out.println("\n\nЗавдання 5: Навігаційні методи TreeMap (firstKey, lastKey, subMap, ceilingKey, floorKey)");
        NavigableMap<Integer, String> timeline = new TreeMap<>();
        timeline.put(1995, "Java 1.0");
        timeline.put(2004, "Java 5 (Generics)");
        timeline.put(2014, "Java 8 (Lambdas)");
        timeline.put(2018, "Java 11 LTS");
        timeline.put(2021, "Java 17 LTS");
        timeline.put(2023, "Java 21 LTS");
        int firstYear = timeline.firstKey();
        int lastYear = timeline.lastKey();
        Integer floor2015 = timeline.floorKey(2015);
        Integer ceiling2015 = timeline.ceilingKey(2015);
        NavigableMap<Integer, String> slice = timeline.subMap(2004, true, 2021, true);
        System.out.println("Перший ключ: " + firstYear + " (" + timeline.get(firstYear) + ")");
        System.out.println("Останній ключ: " + lastYear + " (" + timeline.get(lastYear) + ")");
        System.out.println("floorKey(2015): " + floor2015 + " (" + timeline.get(floor2015) + ")");
        System.out.println("ceilingKey(2015): " + ceiling2015 + " (" + timeline.get(ceiling2015) + ")");
        System.out.println("Зріз [2004..2021]: " + slice);

        System.out.println("\n\nЗавдання 6: TreeMap із власним Comparator (сортування за спаданням і за довжиною ключа)");
        TreeMap<Integer, String> leaders = new TreeMap<>(Collections.reverseOrder());
        leaders.put(1200, "Олег");
        leaders.put(2450, "Марія");
        leaders.put(1850, "Іван");
        leaders.put(1500, "Софія");
        leaders.put(900, "Артем");
        System.out.println("Таблиця лідерів (за спаданням): " + leaders);
        System.out.println("Діапазон [2000..1500]: " + leaders.subMap(2000, true, 1500, true));
        Comparator<String> byLengthThenAlpha = Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder());
        TreeMap<String, Integer> wordRanks = new TreeMap<>(byLengthThenAlpha);
        wordRanks.put("map", 10);
        wordRanks.put("java", 25);
        wordRanks.put("api", 15);
        wordRanks.put("code", 30);
        wordRanks.put("tree", 20);
        System.out.println("Сортування за довжиною та алфавітом: " + wordRanks);

        System.out.println("\n\nЗавдання 7: Сучасні методи Map (getOrDefault, putIfAbsent, computeIfAbsent, replaceAll)");
        Map<String, Integer> scores = new HashMap<>();
        scores.put("Олена", 85);
        scores.put("Максим", 92);
        scores.put("Ірина", 78);
        scores.put("Дмитро", 88);
        System.out.println("Бал Максима: " + scores.getOrDefault("Максим", 0));
        System.out.println("Бал Назара (відсутній): " + scores.getOrDefault("Назар", 0));
        scores.putIfAbsent("Назар", 75);
        scores.putIfAbsent("Олена", 10);
        Map<String, List<Integer>> gradeBook = new HashMap<>();
        gradeBook.computeIfAbsent("Олена", k -> new ArrayList<>()).add(85);
        gradeBook.computeIfAbsent("Олена", k -> new ArrayList<>()).add(90);
        gradeBook.computeIfAbsent("Максим", k -> new ArrayList<>()).add(92);
        System.out.println("Журнал оцінок (computeIfAbsent): " + gradeBook);
        scores.replaceAll((student, grade) -> Math.min(100, grade + 5));
        System.out.println("Бали після бонусу +5 (replaceAll): " + scores);

        System.out.println("\n\nЗавдання 8: Зрізи headMap, tailMap та зворотне представлення descendingMap у TreeMap");
        NavigableMap<Double, String> tariffs = new TreeMap<>();
        tariffs.put(99.0, "Start");
        tariffs.put(149.0, "Basic");
        tariffs.put(249.0, "Lite");
        tariffs.put(399.0, "Standard");
        tariffs.put(599.0, "Pro");
        tariffs.put(899.0, "Business");
        NavigableMap<Double, String> budgetTariffs = tariffs.headMap(300.0, false);
        NavigableMap<Double, String> premiumTariffs = tariffs.tailMap(399.0, true);
        System.out.println("Бюджетні тарифи (< 300.0): " + budgetTariffs);
        System.out.println("Преміум-тарифи (>= 399.0): " + premiumTariffs);
        NavigableMap<Double, String> reversedTariffs = tariffs.descendingMap();
        System.out.println("Зворотний порядок (descendingMap): " + reversedTariffs);
        reversedTariffs.put(1299.0, "Enterprise");
        System.out.println("Після додавання через descendingMap -> tariffs: " + tariffs);
        System.out.println("Після додавання через descendingMap -> reversedTariffs: " + reversedTariffs);

        System.out.println("\n\nблок 2\nЗавдання 9: EnumMap для обліку статусів замовлень");
        EnumMap<OrderStatus, Integer> statusStats = new EnumMap<>(OrderStatus.class);
        for (OrderStatus status : OrderStatus.values()) {
            statusStats.put(status, 0);
        }
        OrderStatus[] orders = {OrderStatus.NEW, OrderStatus.PROCESSING, OrderStatus.NEW, OrderStatus.SHIPPED, OrderStatus.DELIVERED, OrderStatus.NEW,
                OrderStatus.CANCELLED, OrderStatus.PROCESSING, OrderStatus.DELIVERED, OrderStatus.NEW};
        updateStatusStats(statusStats, orders);
        System.out.println("Статистика замовлень: " + statusStats);

        System.out.println("\n\nЗавдання 10: EnumMap<DayOfWeek, List<String>> — розклад занять");
        EnumMap<DayOfWeek, ArrayList<String>> schedule = new EnumMap<>(DayOfWeek.class);
        schedule.computeIfAbsent(DayOfWeek.WEDNESDAY, d -> new ArrayList<>()).add("Бази даних");
        schedule.computeIfAbsent(DayOfWeek.WEDNESDAY, d -> new ArrayList<>()).add("Англійська мова");
        schedule.computeIfAbsent(DayOfWeek.MONDAY, d -> new ArrayList<>()).add("Прикладне програмування (Java)");
        schedule.computeIfAbsent(DayOfWeek.MONDAY, d -> new ArrayList<>()).add("Алгоритми та структури даних");
        schedule.computeIfAbsent(DayOfWeek.FRIDAY, d -> new ArrayList<>()).add("Комп'ютерні мережі");
        System.out.println("Розклад занять:");
        for (Map.Entry<DayOfWeek, ArrayList<String>> entry : schedule.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        System.out.println("\n\nЗавдання 11: Правила щодо null — експериментальна перевірка 4 реалізацій Map");
        testNullSupport();

        System.out.println("\n\nЗавдання 12: ConcurrentHashMap — атомарні методи putIfAbsent, compute, merge");
        ConcurrentHashMap<String, Integer> wordFreq = new ConcurrentHashMap<>();
        String[] tags = {"java", "map", "generics", "java", "big-o", "map", "java"};
        wordFreq.putIfAbsent("kotlin", 1);
        wordFreq.putIfAbsent("kotlin", 99);
        System.out.println("Після putIfAbsent для kotlin: " + wordFreq);
        for (String tag : tags) {
            wordFreq.merge(tag, 1, Integer::sum);
        }
        System.out.println("Частоти слів після merge: " + wordFreq);
        wordFreq.compute("java", (k, v) -> v == null ? 0 : v * 10);
        System.out.println("Після compute для java (*10): " + wordFreq);

        System.out.println("\n\nЗавдання 13: Знайомство з Properties, IdentityHashMap та WeakHashMap");
        Properties props = new Properties();
        props.setProperty("db.host", "localhost");
        props.setProperty("db.port", "5432");
        props.setProperty("app.mode", "dev");
        System.out.println("db.host: " + props.getProperty("db.host", "127.0.0.1"));
        System.out.println("db.ssl (відсутня): " + props.getProperty("db.ssl", "false"));
        Map<String, Integer> hashMap1 = new HashMap<>();
        Map<String, Integer> identityMap = new IdentityHashMap<>();
        String k1 = new String("KEY");
        String k2 = new String("KEY");
        hashMap1.put(k1, 1);
        hashMap1.put(k2, 2);
        identityMap.put(k1, 1);
        identityMap.put(k2, 2);
        System.out.println("Розмір HashMap: " + hashMap1.size());
        System.out.println("Розмір IdentityHashMap: " + identityMap.size());
        Map<Object, String> weakMap = new WeakHashMap<>();
        Object dynamicKey = new Object();
        String pooledKey = "temp";
        weakMap.put(dynamicKey, "Динамічний об'єкт");
        weakMap.put(pooledKey, "Пул рядків");
        dynamicKey = null;
        System.gc();
        System.out.println("Після обнулення dynamicKey і виклику GC: " + weakMap);

        System.out.println("\n\nЗавдання 14: Порівняння застарілого Hashtable та сучасного ConcurrentHashMap");
        Map<String, Integer> hashtable = new Hashtable<>();
        Map<String, Integer> concurrentMap = new ConcurrentHashMap<>();
        try {
            hashtable.put(null, 1);
        } catch (NullPointerException e) {
            System.out.println("Hashtable не приймає null-ключ (NPE)");
        }
        try {
            hashtable.put("a", null);
        } catch (NullPointerException e) {
            System.out.println("Hashtable не приймає null-значення (NPE)");
        }
        try {
            concurrentMap.put(null, 1);
        } catch (NullPointerException e) {
            System.out.println("ConcurrentHashMap не приймає null-ключ (NPE)");
        }
        try {
            concurrentMap.put("a", null);
        } catch (NullPointerException e) {
            System.out.println("ConcurrentHashMap не приймає null-значення (NPE)");
        }
        int iterations = 100_000;
        long startHt = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            hashtable.put("key" + i, i);
            hashtable.get("key" + i);
        }
        long timeHtMs = (System.nanoTime() - startHt) / 1_000_000;
        long startChm = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            concurrentMap.put("key" + i, i);
            concurrentMap.get("key" + i);
        }
        long timeChmMs = (System.nanoTime() - startChm) / 1_000_000;
        System.out.println("Hashtable (100k put+get): " + timeHtMs + " мс");
        System.out.println("ConcurrentHashMap (100k put+get): " + timeChmMs + " мс");

        System.out.println("\n\nЗавдання 15: Багатопотоковий підрахунок подій у ConcurrentHashMap");
        ConcurrentHashMap<String, Integer> endpointHits = new ConcurrentHashMap<>();
        Thread[] threads = new Thread[4];
        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 10_000; j++) {
                    endpointHits.merge("/api/orders", 1, Integer::sum);
                }
            });
            threads[i].start();
        }
        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println("Очікувано звернень: 40000");
        System.out.println("Фактично в ConcurrentHashMap: " + endpointHits.get("/api/orders"));

        System.out.println("\n\nЗавдання 16: Пастка змінного (mutable) ключа в HashMap та незмінні ключі");
        Map<MutableKey, String> brokenMap = new HashMap<>();
        MutableKey key = new MutableKey("A1");
        brokenMap.put(key, "Секретні дані");
        System.out.println("До зміни ключа: " + brokenMap.get(key));
        key.setCode("B2");
        System.out.println("Після зміни ключа (get): " + brokenMap.get(key));
        System.out.println("Але запис усе ще в мапі: " + brokenMap);
        record ImmutableKey(String code) {
        }
        Map<ImmutableKey, String> safeMap = new HashMap<>();
        ImmutableKey safeKey = new ImmutableKey("A1");
        safeMap.put(safeKey, "Надійні дані");
        System.out.println("Пошук за незмінним ключем: " + safeMap.get(new ImmutableKey("A1")));

        System.out.println("\n\nблок 3\nЗавдання 17: Узагальнений клас Repository<K, V> на базі LinkedHashMap");
        Repository<Integer, String> studentRepo = new Repository<>();
        studentRepo.save(101, "Олена Коваленко");
        studentRepo.save(102, "Артем Бондаренко");
        studentRepo.save(103, "Софія Мельник");
        System.out.println("Студент #102: " + studentRepo.findById(102));
        studentRepo.deleteById(101);
        Map<Integer, String> studentsSnapshot = studentRepo.findAllSnapshot();
        studentsSnapshot.clear();
        System.out.println("Сховище студентів (оригінал не постраждав): " + studentRepo.findAllSnapshot());
        Repository<String, Double> currencyRepo = new Repository<>();
        currencyRepo.save("USD", 41.25);
        currencyRepo.save("EUR", 44.80);
        currencyRepo.save("PLN", 10.35);
        System.out.println("Курс EUR: " + currencyRepo.findById("EUR"));
        System.out.println("Усі курси валют: " + currencyRepo.findAllSnapshot());

        System.out.println("\n\nЗавдання 18: Узагальнений метод інвертування мапи <K, V> Map<V, List<K>> invertMap(Map<K, V> source)");
        Map<String, String> studentToGroup = new LinkedHashMap<>();
        studentToGroup.put("Анна", "ІПЗ-11");
        studentToGroup.put("Богдан", "ІПЗ-12");
        studentToGroup.put("Віра", "ІПЗ-11");
        studentToGroup.put("Денис", "ІПЗ-12");
        Map<String, List<String>> groupToStudents = invertMap(studentToGroup);
        System.out.println("Початкова мапа (студент -> група): " + studentToGroup);
        System.out.println("Інвертована мапа (група -> студенти): " + groupToStudents);

        System.out.println("\n\nЗавдання 19: Обмежений параметр типу <K extends Comparable<K>> — автосортування будь-якої Map");
        Map<String, Integer> fruits = new HashMap<>();
        fruits.put("pear", 12);
        fruits.put("apple", 25);
        fruits.put("banana", 18);
        TreeMap<String, Integer> sortedFruits = sortByKey(fruits);
        String maxFruitKey = findMaxKey(fruits);
        System.out.println("Відсортовані фрукти (String): " + sortedFruits);
        System.out.println("Найбільший ключ (String, за алфавітом): " + maxFruitKey);
        Map<Integer, String> levels = new HashMap<>();
        levels.put(50, "Gold");
        levels.put(10, "Bronze");
        levels.put(100, "Platinum");
        levels.put(25, "Silver");
        TreeMap<Integer, String> sortedLevels = sortByKey(levels);
        Integer maxLevelKey = findMaxKey(levels);
        System.out.println("Відсортовані рівні (Integer): " + sortedLevels);
        System.out.println("Найбільший ключ (Integer): " + maxLevelKey);

        System.out.println("\n\nЗавдання 20: Обмежений параметр типу <V extends Number> — універсальний калькулятор сум у Map");
        Map<String, Integer> salesUnits = new LinkedHashMap<>();
        salesUnits.put("Клавіатура", 15);
        salesUnits.put("Мишка", 28);
        salesUnits.put("Монітор", 9);
        System.out.println("Загальна кількість проданих одиниць: " + sumValues(salesUnits));
        System.out.println("Товар із найбільшими продажами (шт.): " + findKeyWithMaxValue(salesUnits));
        Map<Integer, Double> transactions = new LinkedHashMap<>();
        transactions.put(1001, 1250.50);
        transactions.put(1002, 4890.00);
        transactions.put(1003, 3120.75);

        System.out.println("Загальна сума транзакцій (грн): " + sumValues(transactions));
        System.out.println("ID транзакції з найбільшою сумою: " + findKeyWithMaxValue(transactions));

        System.out.println("\n\nЗавдання 21: Узагальнений контейнер FrequencyCounter<T> на основі HashMap<T, Integer>");
        FrequencyCounter<String> wordCounter = new FrequencyCounter<>();
        String[] words = {"java", "map", "java", "list", "map", "java"};
        for (String w : words) {
            wordCounter.record(w);
        }
        System.out.println("Скільки разів зустрілося 'java': " + wordCounter.getCount("java"));
        System.out.println("Найчастіше слово: " + wordCounter.getMostFrequent());
        System.out.println("Відсортовані за ключем слова (TreeMap): " + FrequencyCounter.toSortedTreeMap(wordCounter));
        FrequencyCounter<Character> charCounter = new FrequencyCounter<>();
        String sentence = "banana";
        for (int i = 0; i < sentence.length(); i++) {
            char ch = sentence.charAt(i);
            if (!Character.isWhitespace(ch)) {
                charCounter.record(ch);
            }
        }
        System.out.println("Скільки разів зустрілася літера 'a': " + charCounter.getCount('a'));
        System.out.println("Найчастіший символ у '" + sentence + "': " + charCounter.getMostFrequent());
        System.out.println("Відсортовані за ключем символи (TreeMap): " + FrequencyCounter.toSortedTreeMap(charCounter));

        System.out.println("\n\nЗавдання 22: Wildcards (? extends / ? super) у методах із Map");
        Map<String, Integer> intMap = new LinkedHashMap<>();
        intMap.put("a", 10);
        intMap.put("b", 20);
        Map<Integer, Double> doubleMap = new LinkedHashMap<>();
        doubleMap.put(1, 12.5);
        doubleMap.put(2, 7.25);
        Map<DayOfWeek, Long> dayMap = new EnumMap<>(DayOfWeek.class);
        dayMap.put(DayOfWeek.MONDAY, 100L);
        dayMap.put(DayOfWeek.FRIDAY, 250L);
        System.out.println("Друк Map<String, Integer>:");
        printNumericMap(intMap);
        System.out.println("Друк Map<Integer, Double>:");
        printNumericMap(doubleMap);
        System.out.println("Друк Map<DayOfWeek, Long>:");
        printNumericMap(dayMap);
        Map<Object, Number> targetMap = new LinkedHashMap<>();
        copyEntries(intMap, targetMap);
        System.out.println("Після copyEntries(intMap -> targetMap): " + targetMap);

        System.out.println("\n\nЗавдання 23: Узагальнений метод злиття двох мап із розв'язанням конфліктів (BinaryOperator<V>)");
        Map<String, Integer> janSales = new LinkedHashMap<>();
        janSales.put("Ноутбук", 5);
        janSales.put("Мишка", 20);
        Map<String, Integer> febSales = new LinkedHashMap<>();
        febSales.put("Мишка", 15);
        febSales.put("Клавіатура", 10);
        Map<String, Integer> totalSales = mergeMaps(janSales, febSales, Integer::sum);
        System.out.println("Загальні продажі (Integer::sum): " + totalSales);
        Map<String, String> teamA = new LinkedHashMap<>();
        teamA.put("Backend", "Олег");
        teamA.put("QA", "Ірина");
        Map<String, String> teamB = new LinkedHashMap<>();
        teamB.put("Backend", "Максим");
        teamB.put("Design", "Софія");
        Map<String, String> mergedTeams = mergeMaps(teamA, teamB, (a, b) -> a + ", " + b);
        System.out.println("Об'єднані команди: " + mergedTeams);

        System.out.println("\n\nЗавдання 24: Узагальнена фільтрація Map<K, V> за умовою (Predicate<Map.Entry<K, V>>)");
        Map<String, Double> products = new LinkedHashMap<>();
        products.put("Навушники", 1200.0);
        products.put("Килимок для миші", 250.0);
        products.put("Монітор", 7500.0);
        products.put("Кабель USB-C", 320.0);
        Map<String, Double> expensiveProducts = filterMap(products, entry -> entry.getValue() > 500.0);
        System.out.println("Товари > 500.0 грн: " + expensiveProducts);
        System.out.println("Вихідна мапа товарів не змінилася: " + products);
        Map<Integer, String> users = new LinkedHashMap<>();
        users.put(1, "Олег");
        users.put(2, "Марія");
        users.put(3, "Іван");
        users.put(4, "Софія");
        Map<Integer, String> evenKeyUsers = filterMap(users, entry -> entry.getKey() % 2 == 0);
        System.out.println("Парні ключі: " + evenKeyUsers);
        System.out.println("Вихідна мапа користувачів не змінилася: " + users);

        System.out.println("\n\nблок 5\nЗавдання 25: Класична задача Two Sum — оптимізація з $O(n^2)$ до $O(n)$ через HashMap");
        int size = 5_000;
        int[] nums = new int[size];
        for (int i = 0; i < size; i++) {
            nums[i] = i;
        }
        int target = nums[size - 2] + nums[size - 1];
        int[] resNaive = twoSumNaive(nums, target);
        int[] resFast = twoSumFast(nums, target);
        System.out.println("Індекси (Naive): " + Arrays.toString(resNaive));
        System.out.println("Індекси (Fast):  " + Arrays.toString(resFast));

        System.out.println("\n\nЗавдання 26: Бенчмарк пошуку — ArrayList.contains() ($O(n)$) проти HashMap.containsKey() ($O(1)$)");
        int dataSize = 50_000;
        List<Integer> list = new ArrayList<>(dataSize);
        Map<Integer, Boolean> map = new HashMap<>(dataSize);
        for (int i = 0; i < dataSize; i++) {
            list.add(i);
            map.put(i, Boolean.TRUE);
        }
        int queriesCount = 10_000;
        int[] queries = new int[queriesCount];
        for (int i = 0; i < queriesCount; i++) {
            if (i % 2 == 0) {
                queries[i] = 25_000 + (i % 25_000);
            } else {
                queries[i] = dataSize + i;
            }
        }
        long startList = System.nanoTime();
        int foundInList = 0;
        for (int target1 : queries) {
            if (list.contains(target)) {
                foundInList++;
            }
        }
        long listTimeNs = System.nanoTime() - startList;
        long startMap = System.nanoTime();
        int foundInMap = 0;
        for (int target2 : queries) {
            if (map.containsKey(target)) {
                foundInMap++;
            }
        }
        long mapTimeNs = System.nanoTime() - startMap;
        double listMs = listTimeNs / 1_000_000.0;
        double mapMs = mapTimeNs / 1_000_000.0;
        double speedup = (mapTimeNs > 0) ? (double) listTimeNs / mapTimeNs : 0.0;
        System.out.println("Знайдено збігів (List / Map): " + foundInList + " / " + foundInMap);
        System.out.printf("ArrayList.contains()   [O(m*n)]: %.3f мс%n", listMs);
        System.out.printf("HashMap.containsKey()  [O(m)]:   %.3f мс%n", mapMs);
        System.out.printf("Прискорення HashMap приблизно у %.1f разів%n", speedup);

        System.out.println("\n\nЗавдання 27: Пошук перетину двох масивів без вкладених циклів ($O(n^2) \\to O(n + m)$)");
        int n = 20_000;
        int m = 20_000;
        int[] idsA = new int[n];
        int[] idsB = new int[m];
        for (int i = 0; i < n; i++) {
            idsA[i] = i * 2;
        }
        for (int j = 0; j < m; j++) {
            idsB[j] = j * 3;
        }
        Set<Integer> commonNaive = new HashSet<>();
        for (int a : idsA) {
            for (int b : idsB) {
                if (a == b) {
                    commonNaive.add(a);
                }
            }
        }
        Set<Integer> setB = new HashSet<>(m);
        for (int b : idsB) {
            setB.add(b);
        }
        Set<Integer> commonFast = new HashSet<>();
        for (int a : idsA) {
            if (setB.contains(a)) {
                commonFast.add(a);
            }
        }
        long startNaive = System.nanoTime();
        Set<Integer> naiveResult = new HashSet<>();
        for (int a : idsA) {
            for (int b : idsB) {
                if (a == b) {
                    naiveResult.add(a);
                }
            }
        }
        long naiveMs = (System.nanoTime() - startNaive) / 1_000_000;
        long startFast = System.nanoTime();
        Map<Integer, Boolean> indexB = new HashMap<>(m);
        for (int b : idsB) {
            indexB.put(b, Boolean.TRUE);
        }
        Set<Integer> fastResult = new HashSet<>();
        for (int a : idsA) {
            if (indexB.containsKey(a)) {
                fastResult.add(a);
            }
        }
        long fastMs = (System.nanoTime() - startFast) / 1_000_000;
        System.out.println("Кількість спільних ID (Naive / Fast): " + naiveResult.size() + " / " + fastResult.size());
        System.out.println("Вкладений цикл [O(n*m)]: " + naiveMs + " мс");
        System.out.println("HashMap/HashSet [O(n+m)]: " + fastMs + " мс");

        System.out.println("\n\nЗавдання 28: Порівняння $O(1)$ (HashMap) проти $O(\\log n)$ (TreeMap) на великих обсягах");
        int count = 100_000;
        Map<Integer, Integer> hashMap2 = new HashMap<>(count);
        long startHmPut = System.nanoTime();
        for (int i = 0; i < count; i++) {
            hashMap2.put(i, i * 10);
        }
        long hmPutMs = (System.nanoTime() - startHmPut) / 1_000_000;
        long startHmGet = System.nanoTime();
        long hmSum = 0;
        for (int i = 0; i < count; i++) {
            Integer val = hashMap2.get(i);
            if (val != null) {
                hmSum += val;
            }
        }
        long hmGetMs = (System.nanoTime() - startHmGet) / 1_000_000;
        Map<Integer, Integer> treeMap1 = new TreeMap<>();
        long startTmPut = System.nanoTime();
        for (int i = 0; i < count; i++) {
            treeMap1.put(i, i * 10);
        }
        long tmPutMs = (System.nanoTime() - startTmPut) / 1_000_000;
        long startTmGet = System.nanoTime();
        long tmSum = 0;
        for (int i = 0; i < count; i++) {
            Integer val = treeMap1.get(i);
            if (val != null) {
                tmSum += val;
            }
        }
        long tmGetMs = (System.nanoTime() - startTmGet) / 1_000_000;
        System.out.println("Контрольна сума (HashMap / TreeMap): " + hmSum + " / " + tmSum);
        System.out.println("HashMap [O(1)]:   put = " + hmPutMs + " мс, get = " + hmGetMs + " мс");
        System.out.println("TreeMap [O(log n)]: put = " + tmPutMs + " мс, get = " + tmGetMs + " мс");
        System.out.println("Висновок: HashMap швидший для точкового пошуку/вставки [O(1)], "
                + "але TreeMap зручніший для відсортованих діапазонів (subMap) без повного сортування O(n log n).");

        System.out.println("\n\nЗавдання 29: Перевірка анаграм за лінійний час $O(n)$ через HashMap<Character, Integer>");
        System.out.println("'listen' та 'silent' " + areAnagrams("listen", "silent"));
        System.out.println("'літо' та 'тіло' " + areAnagrams("літо", "тіло"));
        System.out.println("'java' та 'lava' " + areAnagrams("java", "lava"));
        System.out.println("'абетка' та 'бета' " + areAnagrams("абетка", "бета"));

        System.out.println("\n\nЗавдання 30: Демонстрація вибухового зростання $O(2^n)$ vs мемоїзація в HashMap ($O(n)$)");
        int n1 = 35;
        naiveCalls = 0;
        long startNaive1 = System.nanoTime();
        long resNaive1 = fibNaive(n1);
        double naiveMs1 = (System.nanoTime() - startNaive1) / 1_000_000.0;
        memoCalls = 0;
        Map<Integer, Long> memoCache = new HashMap<>();
        long startMemo = System.nanoTime();
        long resMemo = fibMemo(n1, memoCache);
        double memoMs = (System.nanoTime() - startMemo) / 1_000_000.0;
        System.out.println("Число Фібоначчі F(" + n1 + ") = " + resNaive1 + " (перевірка memo: " + resMemo + ")");
        System.out.printf("fibNaive [O(2^n)]: викликів = %d, час = %.3f мс%n", naiveCalls, naiveMs1);
        System.out.printf("fibMemo  [O(n)]:   викликів = %d, час = %.3f мс%n", memoCalls, memoMs);

        System.out.println("\n\nЗавдання 31: Перший неповторюваний символ у рядку за $O(n)$ через LinkedHashMap");
        System.out.println("'abacabad'-> " + findFirstUniqueChar("abacabad"));
        System.out.println("'swiss'   -> " + findFirstUniqueChar("swiss"));
        System.out.println("'aabbcc'  -> " + findFirstUniqueChar("aabbcc"));

        System.out.println("\n\nЗавдання 32: Прихований $O(n)$ у HashMap.containsValue() та порівняння $O(\\log n)$ бінарного пошуку проти $O(n)$");
        int mapSize = 50_000;
        Map<Integer, String> map1 = new HashMap<>(mapSize);
        for (int i = 0; i < mapSize; i++) {
            map1.put(i, "VAL-" + i);
        }
        int checks = 1_000;
        long startKey = System.nanoTime();
        for (int i = 0; i < checks; i++) {
            int targetKey = mapSize - 1 - (i % 100);
            map1.containsKey(targetKey);
        }
        double keyMs = (System.nanoTime() - startKey) / 1_000_000.0;
        long startVal = System.nanoTime();
        for (int i = 0; i < checks; i++) {
            String targetVal = "VAL-" + (mapSize - 1 - (i % 100));
            map1.containsValue(targetVal);
        }
        double valMs = (System.nanoTime() - startVal) / 1_000_000.0;
        System.out.printf("1000 викликів containsKey()   [O(1)]: %.3f мс%n", keyMs);
        System.out.printf("1000 викликів containsValue() [O(n)]: %.3f мс%n", valMs);
        int arrSize = 1_000_000;
        int[] sorted = new int[arrSize];
        for (int i = 0; i < arrSize; i++) {
            sorted[i] = i * 2;
        }
        int target1 = sorted[arrSize - 3];

        long linearSteps = 0;
        int linearIndex = -1;
        for (int i = 0; i < sorted.length; i++) {
            linearSteps++;
            if (sorted[i] == target1) {
                linearIndex = i;
                break;
            }
        }
        int[] binarySteps = new int[1];
        int binaryIndex = binarySearchWithSteps(sorted, target1, binarySteps);
        int stdIndex = Arrays.binarySearch(sorted, target1);
        System.out.println("Індекс знайденого елемента (лінійний / бінарний / Arrays.binarySearch): "
                + linearIndex + " / " + binaryIndex + " / " + stdIndex);
        System.out.println("Кроків лінійного пошуку [O(n)]:   " + linearSteps);
        System.out.println("Кроків бінарного пошуку [O(log n)]: " + binarySteps[0]);

        System.out.println("\n\nблок 5\nЗавдання 33: Зворотний індекс текстових документів (HashMap<String, Set<Integer>>)");
        Map<Integer, String> documents = new LinkedHashMap<>();
        documents.put(1, "Java collections provide HashMap and TreeMap");
        documents.put(2, "HashMap gives fast lookup while TreeMap keeps sorted keys");
        documents.put(3, "Generics and Map work together in modern Java");
        documents.put(4, "Big-O complexity helps analyze algorithms and data structures");
        Map<String, Set<Integer>> index = new HashMap<>();
        for (Map.Entry<Integer, String> entry : documents.entrySet()) {
            int docId = entry.getKey();
            String text = entry.getValue().toLowerCase();
            String[] tokens = text.split("[^a-zа-яіїєґ0-9-]+");
            for (String token : tokens) {
                if (!token.isEmpty()) {
                    index.computeIfAbsent(token, k -> new TreeSet<>()).add(docId);
                }
            }
        }
        System.out.println("Де зустрічається 'hashmap': " + searchWord(index, "hashmap"));
        System.out.println("Де зустрічається 'treemap': " + searchWord(index, "treemap"));
        System.out.println("Де зустрічається 'java':    " + searchWord(index, "java"));
        System.out.println("Де зустрічається 'python':  " + searchWord(index, "python"));

        System.out.println("\n\nЗавдання 34: Узагальнений SimpleLruCache<K, V> із лічильниками влучань (hits) та промахів (misses)");
        SimpleLruCache<String, String> cache = new SimpleLruCache<>(3);
        cache.put("k1", "Дані-1");
        cache.put("k2", "Дані-2");
        cache.put("k3", "Дані-3");
        cache.fetch("k1");
        cache.fetch("k4");
        cache.put("k4", "Дані-4");
        cache.fetch("k1");
        cache.fetch("k2");
        cache.fetch("k3");
        System.out.println("Стан кешу: " + cache);
        System.out.println("Hits: " + cache.getHits() + ", Misses: " + cache.getMisses());
        System.out.printf("Hit Rate: %.2f%% (%.2f)%n", cache.getHitRate() * 100, cache.getHitRate());

        System.out.println("\n\nЗавдання 35: Багаторівневе групування даних (EnumMap<Department, TreeMap<String, Double>>)");
        EnumMap<Department, TreeMap<String, Double>> orgChart = new EnumMap<>(Department.class);
        orgChart.computeIfAbsent(Department.ENGINEERING, d -> new TreeMap<>()).put("Коваленко", 65000.0);
        orgChart.computeIfAbsent(Department.ENGINEERING, d -> new TreeMap<>()).put("Бондаренко", 72000.0);
        orgChart.computeIfAbsent(Department.ENGINEERING, d -> new TreeMap<>()).put("Мельник", 58000.0);
        orgChart.computeIfAbsent(Department.DESIGN, d -> new TreeMap<>()).put("Ткаченко", 52000.0);
        orgChart.computeIfAbsent(Department.DESIGN, d -> new TreeMap<>()).put("Шевченко", 49000.0);
        orgChart.computeIfAbsent(Department.MARKETING, d -> new TreeMap<>()).put("Кравченко", 47000.0);
        orgChart.computeIfAbsent(Department.MARKETING, d -> new TreeMap<>()).put("Гончар", 51000.0);
        double totalCompanyBudget = 0.0;
        for (Map.Entry<Department, TreeMap<String, Double>> deptEntry : orgChart.entrySet()) {
            Department dept = deptEntry.getKey();
            TreeMap<String, Double> employees = deptEntry.getValue();
            double deptPayroll = 0.0;
            for (double salary : employees.values()) {
                deptPayroll += salary;
            }
            totalCompanyBudget += deptPayroll;
            System.out.println("Відділ " + dept + " (працівники за прізвищем): " + employees);
            System.out.printf("  Фонд оплати праці %s: %.2f грн%n", dept, deptPayroll);
        }
        System.out.printf("Загальний бюджет компанії: %.2f грн%n", totalCompanyBudget);

        System.out.println("\n\nЗавдання 36: Безпечна фільтрація та очищення Map через Iterator<Map.Entry<K, V>>");
        Map<String, Integer> activeSessions = new LinkedHashMap<>();
        activeSessions.put("sess_01", 5);
        activeSessions.put("sess_02", 42);
        activeSessions.put("sess_03", 18);
        activeSessions.put("sess_04", 31);
        activeSessions.put("sess_05", 65);
        activeSessions.put("sess_06", 12);
        try {
            for (String token : activeSessions.keySet()) {
                Integer inactive = activeSessions.get(token);
                if (inactive != null && inactive > 30) {
                    activeSessions.remove(token);
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("Очікувана помилка при remove() у for-each: " + e.getClass().getSimpleName());
        }
        Iterator<Map.Entry<String, Integer>> iterator = activeSessions.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, Integer> entry = iterator.next();
            if (entry.getValue() > 30) {
                iterator.remove();
            }
        }
        System.out.println("Активні сесії після очищення (<= 30 хв): " + activeSessions);

        System.out.println("\n\nЗавдання 37: Комбінований аналітичний реєстр (швидкий пошук $O(1)$ + рейтинг $O(\\log n)$)");
        ProductRegistry registry = new ProductRegistry();
        registry.addProduct("SKU-101", 320.0);
        registry.addProduct("SKU-102", 550.0);
        registry.addProduct("SKU-103", 750.0);
        registry.addProduct("SKU-104", 750.0);
        registry.addProduct("SKU-105", 1450.0);
        registry.addProduct("SKU-106", 3200.0);
        System.out.println("Ціна товару SKU-103 [O(1)]: " + registry.getPriceBySku("SKU-103") + " грн");
        System.out.println("Товари у діапазоні [500.0 .. 1500.0] грн [O(log n)]: " + registry.findByPriceRange(500.0, 1500.0));
        System.out.println("\n\nЗавдання 38: Групування анаграм у кошики (HashMap<String, List<String>>)");
        List<String> words1 = List.of("eat", "tea", "tan", "ate", "nat", "bat", "tab");
        Map<String, List<String>> grouped = groupAnagrams(words1);
        for (Map.Entry<String, List<String>> entry : grouped.entrySet()) {
            System.out.println("Ключ [" + entry.getKey() + "] -> " + entry.getValue());
        }
        System.out.println("Оцінка складності: O(n * k * log k), де n — кількість слів, а k — максимальна довжина слова (сортування літер кожного слова).");

        System.out.println("\n\nЗавдання 39: Мультисередовищний менеджер конфігурацій (EnumMap<Environment, ConcurrentHashMap<String, String>>)");
        ConfigHub hub = new ConfigHub();
        hub.setConfig(Environment.DEV, "db.url", "jdbc:h2:mem:devdb");
        hub.setConfig(Environment.DEV, "debug.enabled", "true");
        hub.setConfig(Environment.STAGE, "db.url", "jdbc:postgresql://stage-db:5432/app");
        hub.setConfig(Environment.STAGE, "debug.enabled", "true");
        hub.setConfig(Environment.PROD, "db.url", "jdbc:postgresql://prod-db:5432/app");
        hub.setConfig(Environment.PROD, "debug.enabled", "false");
        System.out.println("DEV db.url:  " + hub.getConfig(Environment.DEV, "db.url", "none"));
        System.out.println("PROD db.url: " + hub.getConfig(Environment.PROD, "db.url", "none"));
        System.out.println("PROD timeout (fallback): " + hub.getConfig(Environment.PROD, "request.timeout", "5000"));
        Properties prodProps = hub.exportAsProperties(Environment.PROD);
        System.out.println("Експортовані Properties для PROD: " + prodProps);
        System.out.println("Чи потрапив ключ debug=true з DEV у PROD? " + prodProps.containsKey("debug.enabled") + " -> " + prodProps.getProperty("debug.enabled"));

        System.out.println("___________________________________________________________________________________________________________________");
    }

    //завдання 9
    public static void updateStatusStats(EnumMap<OrderStatus, Integer> stats, OrderStatus[] orders) {
        for (OrderStatus status : orders) {
            stats.put(status, stats.getOrDefault(status, 0) + 1);
        }
    }

    //завдання 11
    public static void testNullSupport() {
        Map<String, String> hashMap = new HashMap<>();
        String hmNullKey = tryPut(hashMap, null, "val1");
        String hmNullVal = tryPut(hashMap, "k1", null);
        Map<String, String> treeMap = new TreeMap<>();
        String tmNullKey = tryPut(treeMap, null, "val2");
        String tmNullVal = tryPut(treeMap, "k2", null);
        Map<OrderStatus, String> enumMap = new EnumMap<>(OrderStatus.class);
        String emNullKey = tryPut(enumMap, null, "val3");
        String emNullVal = tryPut(enumMap, OrderStatus.NEW, null);
        Map<String, String> concMap = new ConcurrentHashMap<>();
        String cmNullKey = tryPut(concMap, null, "val4");
        String cmNullVal = tryPut(concMap, "k4", null);
        System.out.printf("%-20s | %-12s | %-12s%n", "Реалізація Map", "null-ключ", "null-знач.");
        System.out.println("--------------------------------------------------");
        System.out.printf("%-20s | %-12s | %-12s%n", "HashMap", hmNullKey, hmNullVal);
        System.out.printf("%-20s | %-12s | %-12s%n", "TreeMap", tmNullKey, tmNullVal);
        System.out.printf("%-20s | %-12s | %-12s%n", "EnumMap", emNullKey, emNullVal);
        System.out.printf("%-20s | %-12s | %-12s%n", "ConcurrentHashMap", cmNullKey, cmNullVal);
    }

    private static <K, V> String tryPut(Map<K, V> map, K key, V value) {
        try {
            map.put(key, value);
            return "OK";
        } catch (NullPointerException e) {
            return "NPE";
        }
    }

    //завдання 18
    public static <K, V> Map<V, List<K>> invertMap(Map<K, V> source) {
        Map<V, List<K>> inverted = new LinkedHashMap<>();
        for (Map.Entry<K, V> entry : source.entrySet()) {
            K originalKey = entry.getKey();
            V originalValue = entry.getValue();
            inverted.computeIfAbsent(originalValue, k -> new ArrayList<>()).add(originalKey);
        }
        return inverted;
    }

    //завдання 19
    public static <K extends Comparable<K>, V> TreeMap<K, V> sortByKey(Map<K, V> input) {
        return new TreeMap<>(input);
    }

    public static <K extends Comparable<K>, V> K findMaxKey(Map<K, V> map) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        K maxKey = null;
        for (K key : map.keySet()) {
            if (maxKey == null || key.compareTo(maxKey) > 0) {
                maxKey = key;
            }
        }
        return maxKey;
    }

    //завдання 20
    public static <K, V extends Number> double sumValues(Map<K, V> map) {
        if (map == null || map.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        for (V value : map.values()) {
            if (value != null) {
                sum += value.doubleValue();
            }
        }
        return sum;
    }

    public static <K, V extends Number> K findKeyWithMaxValue(Map<K, V> map) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        K bestKey = null;
        double maxVal = Double.NEGATIVE_INFINITY;
        for (Map.Entry<K, V> entry : map.entrySet()) {
            V val = entry.getValue();
            if (val != null) {
                double current = val.doubleValue();
                if (bestKey == null || current > maxVal) {
                    maxVal = current;
                    bestKey = entry.getKey();
                }
            }
        }
        return bestKey;
    }

    //завдання 22
    public static void printNumericMap(Map<?, ? extends Number> map) {
        if (map == null) {
            System.out.println("Map is null");
            return;
        }
        for (Map.Entry<?, ? extends Number> entry : map.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }
    }

    public static <K, V> void copyEntries(Map<? extends K, ? extends V> source, Map<? super K, ? super V> target) {
        if (source == null || target == null) {
            return;
        }
        target.putAll(source);
    }

    //завдання 23
    public static <K, V> Map<K, V> mergeMaps(Map<K, V> first, Map<K, V> second, BinaryOperator<V> resolver) {
        Map<K, V> result = new LinkedHashMap<>();
        if (first != null) {
            result.putAll(first);
        }
        if (second != null) {
            for (Map.Entry<K, V> entry : second.entrySet()) {
                result.merge(entry.getKey(), entry.getValue(), resolver);
            }
        }
        return result;
    }

    //завання 24
    public static <K, V> Map<K, V> filterMap(Map<K, V> source, Predicate<Map.Entry<K, V>> condition) {
        Map<K, V> result = new LinkedHashMap<>();
        if (source == null || condition == null) {
            return result;
        }
        for (Map.Entry<K, V> entry : source.entrySet()) {
            if (condition.test(entry)) {
                result.put(entry.getKey(), entry.getValue());
            }
        }
        return result;
    }

    //завдання 25
    public static int[] twoSumNaive(int[] nums, int target) {
        long operations = 0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                operations++;
                if (nums[i] + nums[j] == target) {
                    System.out.println("twoSumNaive ($O(n^2)$) виконав операцій: " + operations);
                    return new int[]{i, j};
                }
            }
        }
        System.out.println("twoSumNaive ($O(n^2)$) виконав операцій: " + operations);
        return new int[]{-1, -1};
    }

    public static int[] twoSumFast(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        long operations = 0;
        for (int i = 0; i < nums.length; i++) {
            operations++;
            int complement = target - nums[i];
            if (seen.containsKey(complement)) {
                System.out.println("twoSumFast ($O(n)$) виконав операцій: " + operations);
                return new int[]{seen.get(complement), i};
            }
            seen.put(nums[i], i);
        }
        System.out.println("twoSumFast ($O(n)$) виконав операцій: " + operations);
        return new int[]{-1, -1};
    }

    //завдання 29
    public static boolean areAnagrams(String a, String b) {
        if (a == null || b == null) {
            return false;
        }
        String cleanA = a.toLowerCase().replace(" ", "");
        String cleanB = b.toLowerCase().replace(" ", "");
        if (cleanA.length() != cleanB.length()) {
            return false;
        }
        Map<Character, Integer> freq = new HashMap<>();
        for (int i = 0; i < cleanA.length(); i++) {
            char ch = cleanA.charAt(i);
            freq.merge(ch, 1, Integer::sum);
        }
        for (int i = 0; i < cleanB.length(); i++) {
            char ch = cleanB.charAt(i);
            Integer count = freq.get(ch);
            if (count == null || count == 0) {
                return false;
            }
            freq.put(ch, count - 1);
        }
        return true;
    }

    //завдання 30
    static long naiveCalls = 0;
    public static long fibNaive(int n) {
        naiveCalls++;
        if (n <= 1) {
            return n;
        }
        return fibNaive(n - 1) + fibNaive(n - 2);
    }
    static long memoCalls = 0;

    public static long fibMemo(int n, Map<Integer, Long> cache) {
        memoCalls++;
        if (n <= 1) {
            return n;
        }
        if (cache.containsKey(n)) {
            return cache.get(n);
        }
        long result = fibMemo(n - 1, cache) + fibMemo(n - 2, cache);
        cache.put(n, result);
        return result;
    }

    //завдання 31
    public static Character findFirstUniqueChar(String text) {
        if (text == null || text.isEmpty()) {
            return null;
        }
        Map<Character, Integer> counts = new LinkedHashMap<>();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            counts.merge(ch, 1, Integer::sum);
        }
        for (Map.Entry<Character, Integer> entry : counts.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }
        return null;
    }

    //завдання 32
    public static int binarySearchWithSteps(int[] sortedArr, int target, int[] stepsOut) {
        int left = 0;
        int right = sortedArr.length - 1;
        int steps = 0;

        while (left <= right) {
            steps++;
            int mid = left + (right - left) / 2;
            if (sortedArr[mid] == target) {
                stepsOut[0] = steps;
                return mid;
            } else if (sortedArr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        stepsOut[0] = steps;
        return -1;
    }

    //завдання 33
    public static Set<Integer> searchWord(Map<String, Set<Integer>> index, String word) {
        if (index == null || word == null) {
            return Collections.emptySet();
        }
        return index.getOrDefault(word.toLowerCase().trim(), Collections.emptySet());
    }

    //завдання 38
    public static Map<String, List<String>> groupAnagrams(List<String> words) {
        Map<String, List<String>> buckets = new HashMap<>();
        if (words == null) {
            return buckets;
        }
        for (String word : words) {
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String canonicalKey = new String(chars);
            buckets.computeIfAbsent(canonicalKey, k -> new ArrayList<>()).add(word);
        }
        return buckets;
    }



}