# SStep 11: Search & filtering & filtering

[← 이전: Step 11](step_11.md) | [목차](00.overview.md) | [다음: Step 13 →](step_13.md)

---

**사전 지식**:
- ArrayList 순회
- enum 사용

**학습 목표**:
- 다중 조건 검색 구현 (제목, 중요도, 마감일, 완료여부)
- 구분(Category)별 필터링 조회
- Stream API 기초 활용 (심화)
- 람다 표현식과 메서드 레퍼런스 이해 (심화)
- 인터페이스 개념과 함수형 인터페이스 이해 (심화)

**핵심 내용**:
- `String.contains()`: 제목 검색
- enum 비교: `todo.getCategory() == Category.WORK`
- 날짜 범위 검색: `isBefore()`, `isAfter()`
- for문 기반 필터링
- **Stream API** (심화): `stream()`, `filter()`, `map()`, `collect()`, `count()`, `sum()`
- **람다 표현식** (심화): `todo -> todo.isDone()`, 메서드 레퍼런스 `Todo::isDone`
- **인터페이스** (심화): `interface`, `implements`, `default` 메서드, `@FunctionalInterface`

**실습 과제**:
1. 제목 키워드 검색
2. 구분(Category)별 필터링
3. 중요도(Priority)별 필터링
4. 마감일 범위 검색 (오늘, 이번주, 이번달)
5. 완료/미완료 필터링
6. 다중 조건 검색 (선택)

**산출물**:
- [ ] searchByTitle(String keyword) 메서드
- [ ] filterByCategory(Category category) 메서드
- [ ] filterByPriority(Priority priority) 메서드
- [ ] filterByDueDate(LocalDate from, LocalDate to) 메서드
- [ ] filterByDone(boolean done) 메서드
- [ ] 검색 결과 출력

**참고 자료**:

> 📚 분류 기준: [Java Basic](https://kizoo.gitlab.io/archive/javabasic/)

| 분류                                                                  | 주제                   | 링크                                                                                       |
| --------------------------------------------------------------------- | ---------------------- | ------------------------------------------------------------------------------------------ |
| [Stream API](https://kizoo.gitlab.io/archive/javabasic/#stream-api)   | Stream 소개            | [Introduction to Java 8 Streams](https://www.baeldung.com/java-8-streams-introduction)     |
| [Stream API](https://kizoo.gitlab.io/archive/javabasic/#stream-api)   | Stream filter          | [Stream.filter() Guide](https://www.baeldung.com/java-stream-filter-lambda)                |
| [Stream API](https://kizoo.gitlab.io/archive/javabasic/#stream-api)   | Lambda Expressions     | [Lambda Expressions Guide](https://www.baeldung.com/java-8-lambda-expressions-tips)        |
| [Stream API](https://kizoo.gitlab.io/archive/javabasic/#stream-api)   | Method Reference       | [Method References Guide](https://www.baeldung.com/java-method-references)                 |
| [OOP](https://kizoo.gitlab.io/archive/javabasic/#oop)                 | Interface              | [Oracle: Interfaces](https://docs.oracle.com/javase/tutorial/java/IandI/createinterface.html) |
| [OOP](https://kizoo.gitlab.io/archive/javabasic/#oop)                 | Functional Interface   | [Functional Interfaces Guide](https://www.baeldung.com/java-8-functional-interfaces)       |
| [Collections](https://kizoo.gitlab.io/archive/javabasic/#collections) | Oracle Collections     | [Collections Tutorial](https://docs.oracle.com/javase/tutorial/collections/index.html)     |

---

## 학습 자료

<details>
<summary><strong>📘 기본 검색 패턴 (for문)</strong></summary>

**제목 검색**:
```java
public List<Todo> searchByTitle(String keyword) {
    List<Todo> result = new ArrayList<>();

    for (Todo todo : todoList) {
        if (todo.getTitle().contains(keyword)) {
            result.add(todo);
        }
    }

    return result;
}
```

**대소문자 구분 없이 검색**:
```java
public List<Todo> searchByTitleIgnoreCase(String keyword) {
    List<Todo> result = new ArrayList<>();
    String lowerKeyword = keyword.toLowerCase();

    for (Todo todo : todoList) {
        if (todo.getTitle().toLowerCase().contains(lowerKeyword)) {
            result.add(todo);
        }
    }

    return result;
}
```

**검색 결과 출력**:
```java
public void printSearchResult(List<Todo> results, String searchType) {
    if (results.isEmpty()) {
        log.info("검색 결과가 없습니다.");
        return;
    }

    log.info("=== {} 검색 결과: {}건 ===", searchType, results.size());
    for (int i = 0; i < results.size(); i++) {
        Todo todo = results.get(i);
        System.out.printf("%d. [%s] %s (%s)%n",
            i + 1,
            todo.isDone() ? "완료" : "미완료",
            todo.getTitle(),
            todo.getCategory().getDisplayName());
    }
}
```

</details>

<details>
<summary><strong>📘 구분(Category)별 필터링</strong></summary>

**Category 필터링**:
```java
public List<Todo> filterByCategory(Category category) {
    List<Todo> result = new ArrayList<>();

    for (Todo todo : todoList) {
        if (todo.getCategory() == category) {
            result.add(todo);
        }
    }

    return result;
}
```

**UI에서 구분 선택**:
```java
private void showFilterByCategoryMenu() {
    System.out.println("=== 구분별 조회 ===");
    Category[] categories = Category.values();

    for (int i = 0; i < categories.length; i++) {
        System.out.printf("%d. %s%n", i + 1, categories[i].getDisplayName());
    }
    System.out.print("선택 > ");

    try {
        int num = Integer.parseInt(reader.readLine());
        Category selected = Category.fromNumber(num);

        List<Todo> results = service.filterByCategory(selected);
        printSearchResult(results, selected.getDisplayName());

    } catch (Exception e) {
        log.warn("잘못된 입력입니다.");
    }
}
```

**전체 구분별 통계**:
```java
public void printCategoryStats() {
    System.out.println("=== 구분별 통계 ===");

    for (Category category : Category.values()) {
        List<Todo> filtered = filterByCategory(category);
        System.out.printf("%s: %d건%n",
            category.getDisplayName(),
            filtered.size());
    }
}
```

</details>

<details>
<summary><strong>📘 중요도(Priority)별 필터링</strong></summary>

**Priority 필터링**:
```java
public List<Todo> filterByPriority(Priority priority) {
    List<Todo> result = new ArrayList<>();

    for (Todo todo : todoList) {
        if (todo.getPriority() == priority) {
            result.add(todo);
        }
    }

    return result;
}
```

**높은 중요도만 조회**:
```java
public List<Todo> getHighPriorityTodos() {
    return filterByPriority(Priority.HIGH);
}
```

**중요도 이상 조회** (중요도 레벨 활용):
```java
public List<Todo> filterByMinPriority(Priority minPriority) {
    List<Todo> result = new ArrayList<>();

    for (Todo todo : todoList) {
        // Priority enum에 getLevel() 메서드가 있다고 가정
        if (todo.getPriority().getLevel() >= minPriority.getLevel()) {
            result.add(todo);
        }
    }

    return result;
}

// 사용 예: 보통 이상의 중요도
List<Todo> mediumOrHigher = filterByMinPriority(Priority.MEDIUM);
```

</details>

<details>
<summary><strong>📘 마감일 범위 검색</strong></summary>

**특정 날짜 범위 검색**:
```java
public List<Todo> filterByDueDateRange(LocalDate from, LocalDate to) {
    List<Todo> result = new ArrayList<>();

    for (Todo todo : todoList) {
        LocalDate dueDate = todo.getDueDate();

        // from <= dueDate <= to
        if (!dueDate.isBefore(from) && !dueDate.isAfter(to)) {
            result.add(todo);
        }
    }

    return result;
}
```

**오늘 마감**:
```java
public List<Todo> getDueToday() {
    LocalDate today = LocalDate.now();
    List<Todo> result = new ArrayList<>();

    for (Todo todo : todoList) {
        if (todo.getDueDate().isEqual(today)) {
            result.add(todo);
        }
    }

    return result;
}
```

**이번주 마감**:
```java
import java.time.DayOfWeek;
import java.time.temporal.TemporalAdjusters;

public List<Todo> getDueThisWeek() {
    LocalDate today = LocalDate.now();
    LocalDate startOfWeek = today.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
    LocalDate endOfWeek = today.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY));

    return filterByDueDateRange(startOfWeek, endOfWeek);
}
```

**이번달 마감**:
```java
public List<Todo> getDueThisMonth() {
    LocalDate today = LocalDate.now();
    LocalDate startOfMonth = today.withDayOfMonth(1);
    LocalDate endOfMonth = today.with(TemporalAdjusters.lastDayOfMonth());

    return filterByDueDateRange(startOfMonth, endOfMonth);
}
```

**마감일 지난 TODO**:
```java
public List<Todo> getOverdue() {
    LocalDate today = LocalDate.now();
    List<Todo> result = new ArrayList<>();

    for (Todo todo : todoList) {
        // 마감일이 오늘 이전이고, 아직 완료되지 않은 경우
        if (todo.getDueDate().isBefore(today) && !todo.isDone()) {
            result.add(todo);
        }
    }

    return result;
}
```

</details>

<details>
<summary><strong>📘 완료/미완료 필터링</strong></summary>

**완료 여부 필터링**:
```java
public List<Todo> filterByDone(boolean done) {
    List<Todo> result = new ArrayList<>();

    for (Todo todo : todoList) {
        if (todo.isDone() == done) {
            result.add(todo);
        }
    }

    return result;
}

// 사용 예
List<Todo> completed = filterByDone(true);    // 완료된 TODO
List<Todo> incomplete = filterByDone(false);  // 미완료 TODO
```

**완료율 계산**:
```java
public double getCompletionRate() {
    if (todoList.isEmpty()) {
        return 0.0;
    }

    int completed = filterByDone(true).size();
    return (double) completed / todoList.size() * 100;
}

// 출력
System.out.printf("완료율: %.1f%% (%d/%d)%n",
    getCompletionRate(),
    filterByDone(true).size(),
    todoList.size());
```

</details>

<details>
<summary><strong>📘 다중 조건 검색</strong></summary>

**여러 조건을 조합한 검색**:
```java
public List<Todo> search(String keyword, Category category,
                         Priority priority, Boolean done) {
    List<Todo> result = new ArrayList<>();

    for (Todo todo : todoList) {
        // 제목 검색 (keyword가 null이거나 빈 문자열이면 스킵)
        if (keyword != null && !keyword.isEmpty()) {
            if (!todo.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                continue;
            }
        }

        // 구분 필터 (category가 null이면 스킵)
        if (category != null) {
            if (todo.getCategory() != category) {
                continue;
            }
        }

        // 중요도 필터 (priority가 null이면 스킵)
        if (priority != null) {
            if (todo.getPriority() != priority) {
                continue;
            }
        }

        // 완료 여부 필터 (done이 null이면 스킵)
        if (done != null) {
            if (todo.isDone() != done) {
                continue;
            }
        }

        // 모든 조건 통과
        result.add(todo);
    }

    return result;
}
```

**검색 조건 클래스** (선택):
```java
public class SearchCriteria {
    private String keyword;
    private Category category;
    private Priority priority;
    private Boolean done;
    private LocalDate dueDateFrom;
    private LocalDate dueDateTo;

    // Builder 패턴 또는 Setter 사용
    public SearchCriteria keyword(String keyword) {
        this.keyword = keyword;
        return this;
    }

    public SearchCriteria category(Category category) {
        this.category = category;
        return this;
    }

    // ... 기타 메서드
}

// 사용 예
SearchCriteria criteria = new SearchCriteria()
    .keyword("공부")
    .category(Category.STUDY)
    .done(false);

List<Todo> results = service.search(criteria);
```

**UI에서 다중 조건 검색**:
```java
private void showAdvancedSearchMenu() {
    System.out.println("=== 상세 검색 ===");

    System.out.print("제목 (Enter: 전체): ");
    String keyword = reader.readLine().trim();
    if (keyword.isEmpty()) keyword = null;

    System.out.print("구분 (1~5, Enter: 전체): ");
    String catInput = reader.readLine().trim();
    Category category = null;
    if (!catInput.isEmpty()) {
        category = Category.fromNumber(Integer.parseInt(catInput));
    }

    System.out.print("중요도 (1~3, Enter: 전체): ");
    String priInput = reader.readLine().trim();
    Priority priority = null;
    if (!priInput.isEmpty()) {
        priority = Priority.fromLevel(Integer.parseInt(priInput));
    }

    System.out.print("완료 여부 (Y/N, Enter: 전체): ");
    String doneInput = reader.readLine().trim().toUpperCase();
    Boolean done = null;
    if (doneInput.equals("Y")) done = true;
    else if (doneInput.equals("N")) done = false;

    List<Todo> results = service.search(keyword, category, priority, done);
    printSearchResult(results, "상세 검색");
}
```

</details>

<details>
<summary><strong>📘 Stream API 기초</strong></summary>

**Stream이란?**
- Java 8에서 도입된 **데이터 처리 파이프라인**
- 컬렉션을 **선언적으로** 처리 (무엇을 할지 명시, 어떻게 할지는 내부 처리)
- `filter()`, `map()`, `collect()` 등 메서드 체이닝
- **일회용**: 한 번 사용하면 재사용 불가

**Stream의 특징**:
| 특징 | 설명 |
|------|------|
| **선언적** | "어떻게"가 아닌 "무엇을" 중심으로 작성 |
| **파이프라인** | 여러 연산을 연결하여 처리 |
| **지연 연산** | 최종 연산이 호출될 때까지 중간 연산 실행 안 함 |
| **내부 반복** | for문 대신 Stream이 알아서 반복 처리 |

**Stream 처리 흐름**:
```
데이터 소스 → 중간 연산(filter, map...) → 최종 연산(collect, count...)
   ↓              ↓                            ↓
 List<Todo>    Stream<Todo>                 List<Todo> 또는 값
```

**Stream 생성 방법**:
```java
// 1. 컬렉션에서 생성 (가장 일반적)
List<Todo> todoList = new ArrayList<>();
Stream<Todo> stream = todoList.stream();

// 2. 배열에서 생성
String[] arr = {"A", "B", "C"};
Stream<String> stream = Arrays.stream(arr);

// 3. 직접 생성
Stream<String> stream = Stream.of("A", "B", "C");
```

**중간 연산 vs 최종 연산**:
```java
List<String> titles = todoList.stream()  // Stream 생성
    .filter(todo -> !todo.isDone())       // 중간 연산 1: 필터링
    .map(Todo::getTitle)                  // 중간 연산 2: 변환
    .collect(Collectors.toList());        // 최종 연산: 결과 수집

// 중간 연산: 새로운 Stream 반환, 지연 실행
// 최종 연산: 결과값 반환, Stream 소비 (더 이상 사용 불가)
```

**주요 중간 연산**:
| 메서드 | 설명 | 예시 |
|--------|------|------|
| `filter()` | 조건에 맞는 요소만 통과 | `.filter(t -> t.isDone())` |
| `map()` | 요소를 변환 | `.map(Todo::getTitle)` |
| `mapToInt()` | int로 변환 | `.mapToInt(Todo::getHours)` |
| `sorted()` | 정렬 | `.sorted(Comparator.comparing(...))` |
| `distinct()` | 중복 제거 | `.distinct()` |
| `limit()` | 개수 제한 | `.limit(5)` |
| `skip()` | 앞에서 n개 건너뛰기 | `.skip(2)` |

**주요 최종 연산**:
| 메서드 | 설명 | 반환 타입 |
|--------|------|-----------|
| `collect()` | 결과를 컬렉션으로 수집 | List, Set, Map 등 |
| `count()` | 요소 개수 | long |
| `sum()` | 합계 (IntStream) | int |
| `average()` | 평균 (IntStream) | OptionalDouble |
| `forEach()` | 각 요소에 작업 수행 | void |
| `findFirst()` | 첫 번째 요소 | Optional<T> |
| `anyMatch()` | 하나라도 조건 만족? | boolean |
| `allMatch()` | 모두 조건 만족? | boolean |

</details>

<details>
<summary><strong>📘 Stream API 활용 예제</strong></summary>

**for문 vs Stream 비교**:
```java
// for문 방식
public List<Todo> filterByCategory_for(Category category) {
    List<Todo> result = new ArrayList<>();
    for (Todo todo : todoList) {
        if (todo.getCategory() == category) {
            result.add(todo);
        }
    }
    return result;
}

// Stream 방식
public List<Todo> filterByCategory_stream(Category category) {
    return todoList.stream()
        .filter(todo -> todo.getCategory() == category)
        .collect(Collectors.toList());
}
```

**Stream 기본 연산**:
```java
import java.util.stream.Collectors;

// 제목 검색
List<Todo> results = todoList.stream()
    .filter(todo -> todo.getTitle().contains("공부"))
    .collect(Collectors.toList());

// 미완료 + 높은 중요도
List<Todo> urgentTasks = todoList.stream()
    .filter(todo -> !todo.isDone())
    .filter(todo -> todo.getPriority() == Priority.HIGH)
    .collect(Collectors.toList());

// 마감일 지난 TODO
List<Todo> overdue = todoList.stream()
    .filter(todo -> todo.getDueDate().isBefore(LocalDate.now()))
    .filter(todo -> !todo.isDone())
    .collect(Collectors.toList());
```

**Stream으로 다중 조건 검색**:
```java
public List<Todo> searchWithStream(String keyword, Category category,
                                   Priority priority, Boolean done) {
    return todoList.stream()
        .filter(todo -> keyword == null || keyword.isEmpty() ||
                todo.getTitle().toLowerCase().contains(keyword.toLowerCase()))
        .filter(todo -> category == null ||
                todo.getCategory() == category)
        .filter(todo -> priority == null ||
                todo.getPriority() == priority)
        .filter(todo -> done == null ||
                todo.isDone() == done)
        .collect(Collectors.toList());
}
```

**Stream 통계**:
```java
// 완료된 TODO 수
long completedCount = todoList.stream()
    .filter(Todo::isDone)
    .count();

// 총 예상 시간
int totalHours = todoList.stream()
    .mapToInt(Todo::getHours)
    .sum();

// 평균 예상 시간
double avgHours = todoList.stream()
    .mapToInt(Todo::getHours)
    .average()
    .orElse(0.0);
```

**Stream 활용 패턴 모음**:
```java
// 1. 특정 조건의 첫 번째 요소 찾기
Optional<Todo> firstHighPriority = todoList.stream()
    .filter(todo -> todo.getPriority() == Priority.HIGH)
    .findFirst();

// Optional 처리
firstHighPriority.ifPresent(todo ->
    System.out.println("첫 번째 높은 중요도: " + todo.getTitle())
);

// 2. 조건에 맞는 요소가 있는지 확인
boolean hasOverdue = todoList.stream()
    .anyMatch(todo -> todo.getDueDate().isBefore(LocalDate.now()) && !todo.isDone());

// 3. 모든 요소가 조건을 만족하는지 확인
boolean allCompleted = todoList.stream()
    .allMatch(Todo::isDone);

// 4. 제목만 추출하여 리스트로
List<String> titles = todoList.stream()
    .map(Todo::getTitle)
    .collect(Collectors.toList());

// 5. 구분별로 그룹핑
Map<Category, List<Todo>> byCategory = todoList.stream()
    .collect(Collectors.groupingBy(Todo::getCategory));

// 6. 구분별 개수
Map<Category, Long> countByCategory = todoList.stream()
    .collect(Collectors.groupingBy(Todo::getCategory, Collectors.counting()));
```

</details>

<details>
<summary><strong>📘 람다 표현식과 메서드 레퍼런스</strong></summary>

**람다 표현식 (Lambda Expression)**:
- 익명 함수를 간결하게 표현하는 문법
- `(매개변수) -> { 실행문 }` 형태
- 함수형 인터페이스(메서드가 1개인 인터페이스)에서 사용

**람다 표현식 기본 문법**:
```java
// 1. 기본 형태
(Todo todo) -> { return todo.isDone(); }

// 2. 타입 생략 (컴파일러가 추론)
(todo) -> { return todo.isDone(); }

// 3. 괄호 생략 (매개변수 1개)
todo -> { return todo.isDone(); }

// 4. 중괄호, return 생략 (한 줄일 때)
todo -> todo.isDone()
```

**람다 활용 예시**:
```java
// Comparator를 람다로 표현
// 기존 방식 (익명 클래스)
todoList.sort(new Comparator<Todo>() {
    @Override
    public int compare(Todo t1, Todo t2) {
        return t1.getTitle().compareTo(t2.getTitle());
    }
});

// 람다 표현식
todoList.sort((t1, t2) -> t1.getTitle().compareTo(t2.getTitle()));

// Comparator.comparing 활용 (가장 간결)
todoList.sort(Comparator.comparing(Todo::getTitle));
```

**메서드 레퍼런스 (Method Reference)**:
- 람다 표현식을 더 간결하게 표현
- `클래스명::메서드명` 형태
- 람다가 단순히 메서드만 호출할 때 사용

**메서드 레퍼런스 종류**:
| 종류 | 문법 | 람다 표현 | 설명 |
|------|------|-----------|------|
| 정적 메서드 | `Integer::parseInt` | `s -> Integer.parseInt(s)` | 클래스의 static 메서드 |
| 인스턴스 메서드 | `Todo::getTitle` | `todo -> todo.getTitle()` | 객체의 인스턴스 메서드 |
| 특정 객체 메서드 | `System.out::println` | `x -> System.out.println(x)` | 특정 객체의 메서드 |
| 생성자 | `Todo::new` | `() -> new Todo()` | 생성자 호출 |

**람다 vs 메서드 레퍼런스 비교**:
```java
// 람다 표현식
todoList.stream()
    .filter(todo -> todo.isDone())
    .map(todo -> todo.getTitle())
    .forEach(title -> System.out.println(title));

// 메서드 레퍼런스 (더 간결)
todoList.stream()
    .filter(Todo::isDone)
    .map(Todo::getTitle)
    .forEach(System.out::println);
```

**함수형 인터페이스 주요 종류**:
| 인터페이스 | 메서드 | 설명 | 사용처 |
|------------|--------|------|--------|
| `Predicate<T>` | `boolean test(T t)` | 조건 검사 | filter() |
| `Function<T,R>` | `R apply(T t)` | 변환 | map() |
| `Consumer<T>` | `void accept(T t)` | 소비 (반환값 없음) | forEach() |
| `Supplier<T>` | `T get()` | 공급 (매개변수 없음) | orElseGet() |
| `Comparator<T>` | `int compare(T t1, T t2)` | 비교 | sorted() |

**실무 예시: 다양한 람다 활용**:
```java
// Predicate: 조건 정의
Predicate<Todo> isHighPriority = todo -> todo.getPriority() == Priority.HIGH;
Predicate<Todo> isNotDone = todo -> !todo.isDone();

// Predicate 조합
Predicate<Todo> urgentTasks = isHighPriority.and(isNotDone);

// 재사용 가능한 필터링
List<Todo> urgent = todoList.stream()
    .filter(urgentTasks)
    .collect(Collectors.toList());

// Function: 변환 정의
Function<Todo, String> toSummary = todo ->
    String.format("[%s] %s", todo.getCategory(), todo.getTitle());

List<String> summaries = todoList.stream()
    .map(toSummary)
    .collect(Collectors.toList());
```

</details>

<details>
<summary><strong>📘 인터페이스 (Interface) 기초</strong></summary>

**인터페이스란?**
- **계약(Contract)**: 클래스가 반드시 구현해야 할 메서드를 정의
- **추상화**: "무엇을 할 수 있는가"를 정의 (어떻게 하는지는 구현 클래스가 결정)
- **다형성**: 같은 인터페이스를 구현한 여러 클래스를 동일하게 다룰 수 있음

**인터페이스 vs 클래스**:
| 구분 | 클래스 | 인터페이스 |
|------|--------|------------|
| 키워드 | `class` | `interface` |
| 상속 | 단일 상속 (`extends` 1개) | 다중 구현 (`implements` 여러 개) |
| 메서드 | 구현 포함 | 추상 메서드 (Java 8+: default, static 가능) |
| 필드 | 인스턴스 변수 가능 | 상수만 가능 (`public static final`) |
| 목적 | "무엇인가" (is-a) | "무엇을 할 수 있는가" (can-do) |

**인터페이스 정의와 구현**:
```java
// 1. 인터페이스 정의
public interface Searchable {
    // 추상 메서드 (public abstract 생략 가능)
    List<Todo> search(String keyword);

    // 상수 (public static final 생략 가능)
    int MAX_RESULTS = 100;
}

// 2. 인터페이스 구현
public class TodoService implements Searchable {
    private List<Todo> todoList = new ArrayList<>();

    @Override  // 반드시 구현해야 함
    public List<Todo> search(String keyword) {
        return todoList.stream()
            .filter(todo -> todo.getTitle().contains(keyword))
            .collect(Collectors.toList());
    }
}

// 3. 인터페이스 타입으로 사용
Searchable service = new TodoService();
List<Todo> results = service.search("Java");
```

**다중 인터페이스 구현**:
```java
// 여러 인터페이스 정의
public interface Searchable {
    List<Todo> search(String keyword);
}

public interface Sortable {
    void sort(Comparator<Todo> comparator);
}

public interface Exportable {
    String export(String format);
}

// 하나의 클래스가 여러 인터페이스 구현
public class TodoService implements Searchable, Sortable, Exportable {
    private List<Todo> todoList = new ArrayList<>();

    @Override
    public List<Todo> search(String keyword) {
        return todoList.stream()
            .filter(todo -> todo.getTitle().contains(keyword))
            .collect(Collectors.toList());
    }

    @Override
    public void sort(Comparator<Todo> comparator) {
        todoList.sort(comparator);
    }

    @Override
    public String export(String format) {
        if ("csv".equals(format)) {
            return todoList.stream()
                .map(Todo::toString)
                .collect(Collectors.joining("\n"));
        }
        return "";
    }
}
```

**default 메서드 (Java 8+)**:
```java
public interface Filterable {
    List<Todo> filter(Predicate<Todo> condition);

    // default 메서드: 기본 구현 제공
    default List<Todo> filterByDone(boolean done) {
        return filter(todo -> todo.isDone() == done);
    }

    default List<Todo> filterIncomplete() {
        return filterByDone(false);
    }
}

// 구현 클래스: filter()만 구현하면 됨
public class TodoService implements Filterable {
    private List<Todo> todoList = new ArrayList<>();

    @Override
    public List<Todo> filter(Predicate<Todo> condition) {
        return todoList.stream()
            .filter(condition)
            .collect(Collectors.toList());
    }

    // filterByDone(), filterIncomplete()는 자동으로 사용 가능
}

// 사용
TodoService service = new TodoService();
List<Todo> incomplete = service.filterIncomplete();  // default 메서드 호출
```

**static 메서드 (Java 8+)**:
```java
public interface TodoValidator {
    boolean isValid(Todo todo);

    // static 메서드: 인터페이스에서 직접 호출
    static TodoValidator titleNotEmpty() {
        return todo -> todo.getTitle() != null && !todo.getTitle().isEmpty();
    }

    static TodoValidator hoursPositive() {
        return todo -> todo.getHours() > 0;
    }

    // 여러 검증기 조합
    default TodoValidator and(TodoValidator other) {
        return todo -> this.isValid(todo) && other.isValid(todo);
    }
}

// 사용
TodoValidator validator = TodoValidator.titleNotEmpty()
    .and(TodoValidator.hoursPositive());

boolean isValid = validator.isValid(todo);
```

**인터페이스 활용: 검색 전략 패턴**:
```java
// 검색 전략 인터페이스
public interface SearchStrategy {
    List<Todo> search(List<Todo> todos, String keyword);
}

// 제목 검색 전략
public class TitleSearchStrategy implements SearchStrategy {
    @Override
    public List<Todo> search(List<Todo> todos, String keyword) {
        return todos.stream()
            .filter(todo -> todo.getTitle().contains(keyword))
            .collect(Collectors.toList());
    }
}

// 전체 검색 전략 (제목 + 메모)
public class FullTextSearchStrategy implements SearchStrategy {
    @Override
    public List<Todo> search(List<Todo> todos, String keyword) {
        return todos.stream()
            .filter(todo ->
                todo.getTitle().contains(keyword) ||
                (todo.getMemo() != null && todo.getMemo().contains(keyword)))
            .collect(Collectors.toList());
    }
}

// 서비스에서 전략 사용
public class TodoService {
    private SearchStrategy searchStrategy;

    public void setSearchStrategy(SearchStrategy strategy) {
        this.searchStrategy = strategy;
    }

    public List<Todo> search(String keyword) {
        return searchStrategy.search(todoList, keyword);
    }
}

// 사용
TodoService service = new TodoService();
service.setSearchStrategy(new TitleSearchStrategy());
List<Todo> results = service.search("Java");

// 전략 변경
service.setSearchStrategy(new FullTextSearchStrategy());
List<Todo> fullResults = service.search("Java");
```

**람다로 인터페이스 구현 (함수형 인터페이스)**:
```java
// 함수형 인터페이스: 추상 메서드가 1개인 인터페이스
@FunctionalInterface
public interface SearchStrategy {
    List<Todo> search(List<Todo> todos, String keyword);
}

// 익명 클래스 방식
SearchStrategy strategy1 = new SearchStrategy() {
    @Override
    public List<Todo> search(List<Todo> todos, String keyword) {
        return todos.stream()
            .filter(todo -> todo.getTitle().contains(keyword))
            .collect(Collectors.toList());
    }
};

// 람다 방식 (더 간결)
SearchStrategy strategy2 = (todos, keyword) ->
    todos.stream()
        .filter(todo -> todo.getTitle().contains(keyword))
        .collect(Collectors.toList());
```

**Java 표준 함수형 인터페이스와 연결**:
```java
// Predicate<T>: 조건 검사 (T -> boolean)
Predicate<Todo> isHighPriority = todo -> todo.getPriority() == Priority.HIGH;

// Function<T, R>: 변환 (T -> R)
Function<Todo, String> getTitle = Todo::getTitle;

// Consumer<T>: 소비 (T -> void)
Consumer<Todo> printTodo = todo -> System.out.println(todo.getTitle());

// Supplier<T>: 공급 (() -> T)
Supplier<Todo> createDefault = () -> new Todo("새 할일", 1);

// Comparator<T>: 비교 ((T, T) -> int)
Comparator<Todo> byTitle = Comparator.comparing(Todo::getTitle);
```

</details>

---

## 연습 문제

### 연습: 제목 검색

**문제 1**: 제목에 키워드가 포함된 TODO를 검색하는 메서드를 완성하세요.

```java
public List<Todo> searchByTitle(String keyword) {
    List<Todo> result = new ArrayList<>();

    for (Todo todo : todoList) {
        // TODO: 제목에 keyword가 포함되어 있는지 확인하세요
        if (todo.getTitle().?(keyword)) {
            // TODO: 결과 리스트에 todo를 추가하세요
            result.?(todo);
        }
    }

    return result;
}
```

<details>
<summary><strong>정답 보기</strong></summary>

```java
if (todo.getTitle().contains(keyword)) {
    result.add(todo);
}
```

</details>

---

**문제 2**: 대소문자를 구분하지 않고 검색하려면 어떻게 수정해야 하나요?

```java
public List<Todo> searchByTitleIgnoreCase(String keyword) {
    List<Todo> result = new ArrayList<>();
    // TODO: keyword를 소문자로 변환하세요
    String lowerKeyword = keyword.?();

    for (Todo todo : todoList) {
        // TODO: 제목을 소문자로 변환 후 lowerKeyword 포함 여부 확인
        if (todo.getTitle().?().?(lowerKeyword)) {
            result.add(todo);
        }
    }

    return result;
}
```

<details>
<summary><strong>정답 보기</strong></summary>

```java
String lowerKeyword = keyword.toLowerCase();
if (todo.getTitle().toLowerCase().contains(lowerKeyword)) {
    result.add(todo);
}
```

</details>

---

### 연습: Category 필터링

**문제 3**: 구분(Category)별로 TODO를 필터링하는 메서드를 완성하세요.

```java
public List<Todo> filterByCategory(Category category) {
    List<Todo> result = new ArrayList<>();

    for (Todo todo : todoList) {
        // TODO: enum 비교 연산자를 사용하세요
        if (todo.getCategory() ? category) {
            result.add(todo);
        }
    }

    return result;
}
```

<details>
<summary><strong>정답 보기</strong></summary>

```java
if (todo.getCategory() == category) {
    result.add(todo);
}
```

**설명**: enum 값은 `==`로 비교합니다. `equals()`도 가능하지만 `==`가 더 효율적입니다.

</details>

---

**문제 4**: 각 구분별 TODO 개수를 출력하는 코드를 완성하세요.

```java
public void printCategoryStats() {
    System.out.println("=== 구분별 통계 ===");

    // TODO: enum의 모든 값을 가져오는 메서드를 호출하세요
    for (Category category : Category.?()) {
        List<Todo> filtered = filterByCategory(category);
        // TODO: 구분 이름과 필터링된 리스트의 개수를 출력하세요
        System.out.printf("%s: %d건%n",
            category.?(),
            filtered.?());
    }
}
```

<details>
<summary><strong>정답 보기</strong></summary>

```java
for (Category category : Category.values()) {
    List<Todo> filtered = filterByCategory(category);
    System.out.printf("%s: %d건%n",
        category.getDisplayName(),
        filtered.size());
}
```

</details>

---

### 연습: 마감일 범위 검색

**문제 5**: 오늘 마감인 TODO를 조회하는 메서드를 완성하세요.

```java
public List<Todo> getDueToday() {
    // TODO: 오늘 날짜를 가져오세요
    LocalDate today = LocalDate.?();
    List<Todo> result = new ArrayList<>();

    for (Todo todo : todoList) {
        // TODO: 마감일이 오늘과 같은지 비교하세요
        if (todo.getDueDate().?(today)) {
            result.add(todo);
        }
    }

    return result;
}
```

<details>
<summary><strong>정답 보기</strong></summary>

```java
LocalDate today = LocalDate.now();
if (todo.getDueDate().isEqual(today)) {
    result.add(todo);
}
```

</details>

---

**문제 6**: 이번주 마감인 TODO를 조회하는 메서드를 완성하세요.

```java
import java.time.DayOfWeek;
import java.time.temporal.TemporalAdjusters;

public List<Todo> getDueThisWeek() {
    LocalDate today = LocalDate.now();
    // TODO: 이번주 월요일을 구하세요 (오늘이 월요일이면 오늘)
    LocalDate startOfWeek = today.with(
        TemporalAdjusters.?(DayOfWeek.MONDAY));
    // TODO: 이번주 일요일을 구하세요 (오늘이 일요일이면 오늘)
    LocalDate endOfWeek = today.with(
        TemporalAdjusters.?(DayOfWeek.SUNDAY));

    return filterByDueDateRange(startOfWeek, endOfWeek);
}
```

<details>
<summary><strong>정답 보기</strong></summary>

```java
LocalDate startOfWeek = today.with(
    TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
LocalDate endOfWeek = today.with(
    TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY));
```

**설명**:
- `previousOrSame()`: 해당 요일이거나 이전 날짜
- `nextOrSame()`: 해당 요일이거나 다음 날짜

</details>

---

**문제 7**: 마감일 범위 검색 메서드를 완성하세요.

```java
public List<Todo> filterByDueDateRange(LocalDate from, LocalDate to) {
    List<Todo> result = new ArrayList<>();

    for (Todo todo : todoList) {
        LocalDate dueDate = todo.getDueDate();

        // from <= dueDate <= to 조건을 만족하려면?
        // TODO: dueDate가 from 이전인지, to 이후인지 확인하는 메서드를 사용하세요
        if (!dueDate.?(from) && !dueDate.?(to)) {
            result.add(todo);
        }
    }

    return result;
}
```

<details>
<summary><strong>정답 보기</strong></summary>

```java
if (!dueDate.isBefore(from) && !dueDate.isAfter(to)) {
    result.add(todo);
}
```

**설명**:
- `!isBefore(from)` = from과 같거나 이후
- `!isAfter(to)` = to와 같거나 이전
- 합치면 `from <= dueDate <= to`

</details>

---

### 연습: 완료 여부 필터링

**문제 8**: 완료/미완료 필터링 메서드를 완성하세요.

```java
public List<Todo> filterByDone(boolean done) {
    List<Todo> result = new ArrayList<>();

    for (Todo todo : todoList) {
        // TODO: todo의 완료 여부를 확인하는 메서드를 호출하세요
        if (todo.?() == done) {
            result.add(todo);
        }
    }

    return result;
}
```

<details>
<summary><strong>정답 보기</strong></summary>

```java
if (todo.isDone() == done) {
    result.add(todo);
}
```

</details>

---

**문제 9**: 완료율을 계산하는 메서드를 완성하세요.

```java
public double getCompletionRate() {
    // TODO: 리스트가 비어있는지 확인하세요
    if (todoList.?()) {
        return 0.0;
    }

    // TODO: 완료된 항목의 개수를 구하세요
    int completed = filterByDone(true).?();
    // TODO: 전체 리스트 개수로 나누어 완료율 계산
    return (double) completed / todoList.?() * 100;
}
```

<details>
<summary><strong>정답 보기</strong></summary>

```java
if (todoList.isEmpty()) {
    return 0.0;
}

int completed = filterByDone(true).size();
return (double) completed / todoList.size() * 100;
```

</details>

---

### 연습: 다중 조건 검색

**문제 10**: 다중 조건 검색 메서드에서 조건을 스킵하는 로직을 완성하세요.

```java
public List<Todo> search(String keyword, Category category, Boolean done) {
    List<Todo> result = new ArrayList<>();

    for (Todo todo : todoList) {
        // 제목 검색 (keyword가 null이거나 빈 문자열이면 스킵)
        // TODO: 문자열이 비어있는지 확인하는 메서드를 호출하세요
        if (keyword != null && !keyword.?()) {
            if (!todo.getTitle().contains(keyword)) {
                // TODO: 반복문을 다음으로 넘기는 키워드를 사용하세요
                ?;
            }
        }

        // 구분 필터 (category가 null이면 스킵)
        // TODO: null이 아닌지 비교하는 연산자를 사용하세요
        if (category ? null) {
            if (todo.getCategory() != category) {
                continue;
            }
        }

        // 완료 여부 필터
        if (done != null) {
            if (todo.isDone() != done) {
                continue;
            }
        }

        result.add(todo);
    }

    return result;
}
```

<details>
<summary><strong>정답 보기</strong></summary>

```java
if (keyword != null && !keyword.isEmpty()) {
    if (!todo.getTitle().contains(keyword)) {
        continue;
    }
}

if (category != null) {
    if (todo.getCategory() != category) {
        continue;
    }
}
```

</details>

---

### 연습: Stream API (심화)

**문제 11**: for문 방식을 Stream 방식으로 변환하세요.

```java
// for문 방식
public List<Todo> filterByCategory_for(Category category) {
    List<Todo> result = new ArrayList<>();
    for (Todo todo : todoList) {
        if (todo.getCategory() == category) {
            result.add(todo);
        }
    }
    return result;
}

// Stream 방식으로 변환
public List<Todo> filterByCategory_stream(Category category) {
    // TODO: 리스트를 스트림으로 변환하세요
    return todoList.?()
        // TODO: 조건에 맞는 요소만 필터링하세요
        .?(todo -> todo.getCategory() == category)
        // TODO: 결과를 리스트로 수집하세요
        .?(Collectors.toList());
}
```

<details>
<summary><strong>정답 보기</strong></summary>

```java
return todoList.stream()
    .filter(todo -> todo.getCategory() == category)
    .collect(Collectors.toList());
```

</details>

---

**문제 12**: Stream으로 완료된 TODO 개수를 세는 코드를 완성하세요.

```java
long completedCount = todoList.stream()
    // TODO: 완료된 항목만 필터링하세요
    .filter(todo -> todo.?())
    // TODO: 개수를 세는 메서드를 호출하세요
    .?();
```

<details>
<summary><strong>정답 보기</strong></summary>

```java
long completedCount = todoList.stream()
    .filter(todo -> todo.isDone())  // 또는 .filter(Todo::isDone)
    .count();
```

</details>

---

**문제 13**: Stream으로 총 예상 시간을 계산하는 코드를 완성하세요.

```java
int totalHours = todoList.stream()
    // TODO: 각 todo의 hours를 int로 변환하세요
    .?(Todo::getHours)
    // TODO: 합계를 계산하세요
    .?();
```

<details>
<summary><strong>정답 보기</strong></summary>

```java
int totalHours = todoList.stream()
    .mapToInt(Todo::getHours)
    .sum();
```

</details>

---

### 종합 연습

**문제 14**: 마감일이 지났고 미완료인 TODO를 조회하는 메서드를 작성하세요.

<details>
<summary><strong>정답 보기</strong></summary>

```java
// for문 방식
public List<Todo> getOverdue() {
    LocalDate today = LocalDate.now();
    List<Todo> result = new ArrayList<>();

    for (Todo todo : todoList) {
        if (todo.getDueDate().isBefore(today) && !todo.isDone()) {
            result.add(todo);
        }
    }

    return result;
}

// Stream 방식
public List<Todo> getOverdueStream() {
    LocalDate today = LocalDate.now();

    return todoList.stream()
        .filter(todo -> todo.getDueDate().isBefore(today))
        .filter(todo -> !todo.isDone())
        .collect(Collectors.toList());
}
```

</details>

---

**문제 15**: 검색 메뉴 UI를 완성하세요.

```java
private void showSearchMenu() {
    System.out.println("=== 검색 메뉴 ===");
    System.out.println("1. 제목 검색");
    System.out.println("2. 구분별 조회");
    System.out.println("3. 중요도별 조회");
    System.out.println("4. 오늘 마감");
    System.out.println("5. 이번주 마감");
    System.out.println("6. 미완료만");
    System.out.println("0. 뒤로");
    System.out.print("선택 > ");

    String choice = reader.readLine();

    switch (choice) {
        case "1":
            System.out.print("검색어: ");
            String keyword = reader.readLine();
            // TODO: 제목으로 검색하는 메서드를 호출하세요
            List<Todo> results = service.?(keyword);
            printSearchResult(results, "제목 검색");
            break;
        case "4":
            // TODO: 오늘 마감인 TODO를 조회하는 메서드를 호출하세요
            List<Todo> todayTodos = service.?();
            printSearchResult(todayTodos, "오늘 마감");
            break;
        case "6":
            // TODO: 완료 여부로 필터링하는 메서드를 호출하세요 (미완료 = false)
            List<Todo> incomplete = service.?(false);
            printSearchResult(incomplete, "미완료");
            break;
        // ...
    }
}
```

<details>
<summary><strong>정답 보기</strong></summary>

```java
case "1":
    List<Todo> results = service.searchByTitle(keyword);
    break;
case "4":
    List<Todo> todayTodos = service.getDueToday();
    break;
case "6":
    List<Todo> incomplete = service.filterByDone(false);
    break;
```

</details>

---

### 연습: 람다 표현식 (심화)

**문제 16**: 익명 클래스를 람다 표현식으로 변환하세요.

```java
import java.util.*;

public class LambdaExercise16 {
    static class Todo {
        private String title;
        private int hours;

        public Todo(String title, int hours) {
            this.title = title;
            this.hours = hours;
        }

        public String getTitle() { return title; }
        public int getHours() { return hours; }
    }

    public static void main(String[] args) {
        List<Todo> todoList = new ArrayList<>();
        todoList.add(new Todo("Java 공부", 3));
        todoList.add(new Todo("운동하기", 1));
        todoList.add(new Todo("독서", 2));

        // 익명 클래스 버전
        Comparator<Todo> comparator = new Comparator<Todo>() {
            @Override
            public int compare(Todo t1, Todo t2) {
                return t1.getTitle().compareTo(t2.getTitle());
            }
        };

        // TODO: 위 코드를 람다 표현식으로 변환하세요
        Comparator<Todo> lambdaComparator = (?, ?) -> ?.getTitle().compareTo(?.getTitle());

        // 정렬 및 출력
        todoList.sort(lambdaComparator);
        System.out.println("=== 제목순 정렬 ===");
        for (Todo todo : todoList) {
            System.out.println(todo.getTitle());
        }
    }
}
```

**예상 출력**:
```
=== 제목순 정렬 ===
Java 공부
독서
운동하기
```

<details>
<summary><strong>정답 보기</strong></summary>

```java
import java.util.*;

public class LambdaExercise16 {
    static class Todo {
        private String title;
        private int hours;

        public Todo(String title, int hours) {
            this.title = title;
            this.hours = hours;
        }

        public String getTitle() { return title; }
        public int getHours() { return hours; }
    }

    public static void main(String[] args) {
        List<Todo> todoList = new ArrayList<>();
        todoList.add(new Todo("Java 공부", 3));
        todoList.add(new Todo("운동하기", 1));
        todoList.add(new Todo("독서", 2));

        // 람다 표현식
        Comparator<Todo> lambdaComparator = (t1, t2) -> t1.getTitle().compareTo(t2.getTitle());

        // 또는 메서드 레퍼런스 사용
        // Comparator<Todo> methodRefComparator = Comparator.comparing(Todo::getTitle);

        // 정렬 및 출력
        todoList.sort(lambdaComparator);
        System.out.println("=== 제목순 정렬 ===");
        for (Todo todo : todoList) {
            System.out.println(todo.getTitle());
        }
    }
}
```

**출력**:
```
=== 제목순 정렬 ===
Java 공부
독서
운동하기
```

</details>

---

**문제 17**: 람다 표현식을 메서드 레퍼런스로 변환하세요.

```java
import java.util.*;
import java.util.stream.Collectors;

public class MethodRefExercise17 {
    static class Todo {
        private String title;
        private int hours;

        public Todo(String title, int hours) {
            this.title = title;
            this.hours = hours;
        }

        public String getTitle() { return title; }
        public int getHours() { return hours; }
    }

    public static void main(String[] args) {
        List<Todo> todoList = new ArrayList<>();
        todoList.add(new Todo("Java 공부", 3));
        todoList.add(new Todo("운동하기", 1));
        todoList.add(new Todo("독서", 2));

        // 람다 표현식 버전
        List<String> titles = todoList.stream()
            .map(todo -> todo.getTitle())
            .collect(Collectors.toList());

        // TODO: map 안의 람다를 메서드 레퍼런스로 변환하세요
        List<String> titlesRef = todoList.stream()
            .map(Todo::?)
            .collect(Collectors.toList());

        System.out.println("=== 제목 목록 ===");
        for (String title : titlesRef) {
            System.out.println(title);
        }
    }
}
```

**예상 출력**:
```
=== 제목 목록 ===
Java 공부
운동하기
독서
```

<details>
<summary><strong>정답 보기</strong></summary>

```java
import java.util.*;
import java.util.stream.Collectors;

public class MethodRefExercise17 {
    static class Todo {
        private String title;
        private int hours;

        public Todo(String title, int hours) {
            this.title = title;
            this.hours = hours;
        }

        public String getTitle() { return title; }
        public int getHours() { return hours; }
    }

    public static void main(String[] args) {
        List<Todo> todoList = new ArrayList<>();
        todoList.add(new Todo("Java 공부", 3));
        todoList.add(new Todo("운동하기", 1));
        todoList.add(new Todo("독서", 2));

        // 메서드 레퍼런스로 변환
        List<String> titlesRef = todoList.stream()
            .map(Todo::getTitle)
            .collect(Collectors.toList());

        System.out.println("=== 제목 목록 ===");
        for (String title : titlesRef) {
            System.out.println(title);
        }
    }
}
```

**출력**:
```
=== 제목 목록 ===
Java 공부
운동하기
독서
```

**설명**:
- `todo -> todo.getTitle()` → `Todo::getTitle`
- 인스턴스 메서드를 클래스 이름으로 참조

</details>

---

**문제 18**: Predicate를 조합하여 복합 조건을 만드세요.

```java
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class PredicateExercise18 {
    enum Priority { HIGH, MEDIUM, LOW }

    static class Todo {
        private String title;
        private Priority priority;
        private boolean done;

        public Todo(String title, Priority priority, boolean done) {
            this.title = title;
            this.priority = priority;
            this.done = done;
        }

        public String getTitle() { return title; }
        public Priority getPriority() { return priority; }
        public boolean isDone() { return done; }
    }

    public static void main(String[] args) {
        List<Todo> todoList = new ArrayList<>();
        todoList.add(new Todo("긴급 보고서", Priority.HIGH, false));
        todoList.add(new Todo("회의 준비", Priority.HIGH, true));
        todoList.add(new Todo("이메일 확인", Priority.LOW, false));
        todoList.add(new Todo("프로젝트 검토", Priority.HIGH, false));

        // 개별 조건 정의
        Predicate<Todo> isNotDone = todo -> !todo.isDone();
        Predicate<Todo> isHighPriority = todo -> todo.getPriority() == Priority.HIGH;

        // TODO: 두 조건을 AND로 조합하세요 (미완료 AND 높은 중요도)
        Predicate<Todo> urgentTodos = isNotDone.?(isHighPriority);

        // TODO: 조합된 Predicate로 필터링
        List<Todo> result = todoList.stream()
            .filter(?)
            .collect(Collectors.toList());

        System.out.println("=== 긴급 미완료 TODO ===");
        for (Todo todo : result) {
            System.out.println(todo.getTitle() + " [" + todo.getPriority() + "]");
        }
        System.out.println("총 " + result.size() + "건");
    }
}
```

**예상 출력**:
```
=== 긴급 미완료 TODO ===
긴급 보고서 [HIGH]
프로젝트 검토 [HIGH]
총 2건
```

<details>
<summary><strong>정답 보기</strong></summary>

```java
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class PredicateExercise18 {
    enum Priority { HIGH, MEDIUM, LOW }

    static class Todo {
        private String title;
        private Priority priority;
        private boolean done;

        public Todo(String title, Priority priority, boolean done) {
            this.title = title;
            this.priority = priority;
            this.done = done;
        }

        public String getTitle() { return title; }
        public Priority getPriority() { return priority; }
        public boolean isDone() { return done; }
    }

    public static void main(String[] args) {
        List<Todo> todoList = new ArrayList<>();
        todoList.add(new Todo("긴급 보고서", Priority.HIGH, false));
        todoList.add(new Todo("회의 준비", Priority.HIGH, true));
        todoList.add(new Todo("이메일 확인", Priority.LOW, false));
        todoList.add(new Todo("프로젝트 검토", Priority.HIGH, false));

        // 개별 조건 정의
        Predicate<Todo> isNotDone = todo -> !todo.isDone();
        Predicate<Todo> isHighPriority = todo -> todo.getPriority() == Priority.HIGH;

        // 두 조건을 AND로 조합
        Predicate<Todo> urgentTodos = isNotDone.and(isHighPriority);

        // 조합된 Predicate로 필터링
        List<Todo> result = todoList.stream()
            .filter(urgentTodos)
            .collect(Collectors.toList());

        System.out.println("=== 긴급 미완료 TODO ===");
        for (Todo todo : result) {
            System.out.println(todo.getTitle() + " [" + todo.getPriority() + "]");
        }
        System.out.println("총 " + result.size() + "건");
    }
}
```

**출력**:
```
=== 긴급 미완료 TODO ===
긴급 보고서 [HIGH]
프로젝트 검토 [HIGH]
총 2건
```

**Predicate 조합 메서드**:
- `and()`: 두 조건을 AND로 조합
- `or()`: 두 조건을 OR로 조합
- `negate()`: 조건을 반전 (NOT)

</details>

---

**문제 19**: Consumer를 사용하여 TODO 목록을 출력하세요.

```java
import java.util.*;
import java.util.function.Consumer;

public class ConsumerExercise19 {
    static class Todo {
        private String title;
        private int hours;

        public Todo(String title, int hours) {
            this.title = title;
            this.hours = hours;
        }

        public String getTitle() { return title; }
        public int getHours() { return hours; }
    }

    public static void main(String[] args) {
        List<Todo> todoList = new ArrayList<>();
        todoList.add(new Todo("Java 공부", 3));
        todoList.add(new Todo("운동하기", 1));
        todoList.add(new Todo("독서", 2));

        // TODO: 각 Todo를 출력하는 Consumer를 정의하세요
        Consumer<Todo> printTodo = todo -> System.out.println(todo.?());

        System.out.println("=== TODO 목록 ===");
        // TODO: forEach에 Consumer를 전달하세요
        todoList.forEach(?);
    }
}
```

**예상 출력**:
```
=== TODO 목록 ===
Java 공부
운동하기
독서
```

<details>
<summary><strong>정답 보기</strong></summary>

```java
import java.util.*;
import java.util.function.Consumer;

public class ConsumerExercise19 {
    static class Todo {
        private String title;
        private int hours;

        public Todo(String title, int hours) {
            this.title = title;
            this.hours = hours;
        }

        public String getTitle() { return title; }
        public int getHours() { return hours; }
    }

    public static void main(String[] args) {
        List<Todo> todoList = new ArrayList<>();
        todoList.add(new Todo("Java 공부", 3));
        todoList.add(new Todo("운동하기", 1));
        todoList.add(new Todo("독서", 2));

        // 각 Todo를 출력하는 Consumer 정의
        Consumer<Todo> printTodo = todo -> System.out.println(todo.getTitle());

        System.out.println("=== TODO 목록 ===");
        // forEach에 Consumer 전달
        todoList.forEach(printTodo);

        // 또는 직접 람다 전달
        // todoList.forEach(todo -> System.out.println(todo.getTitle()));
    }
}
```

**출력**:
```
=== TODO 목록 ===
Java 공부
운동하기
독서
```

</details>

---

### 연습: 인터페이스 (심화)

**문제 20**: 검색 전략 인터페이스를 정의하고 구현하세요.

```java
import java.util.*;
import java.util.stream.Collectors;

public class InterfaceExercise20 {
    static class Todo {
        private String title;
        private int hours;

        public Todo(String title, int hours) {
            this.title = title;
            this.hours = hours;
        }

        public String getTitle() { return title; }
        public int getHours() { return hours; }
    }

    // TODO: 함수형 인터페이스로 선언하세요
    ?
    interface SearchStrategy {
        // TODO: Todo를 받아 boolean을 반환하는 추상 메서드를 선언하세요
        boolean ?(Todo todo);
    }

    // TODO: 제목 검색 전략을 구현하세요
    static class TitleSearchStrategy implements ? {
        private String keyword;

        public TitleSearchStrategy(String keyword) {
            this.keyword = keyword;
        }

        @Override
        public boolean ?(Todo todo) {
            return todo.getTitle().contains(keyword);
        }
    }

    public static void main(String[] args) {
        List<Todo> todoList = new ArrayList<>();
        todoList.add(new Todo("Java 공부", 3));
        todoList.add(new Todo("운동하기", 1));
        todoList.add(new Todo("Java 프로젝트", 5));

        // 검색 전략 사용
        SearchStrategy strategy = new TitleSearchStrategy("Java");

        List<Todo> results = todoList.stream()
            .filter(todo -> strategy.matches(todo))
            .collect(Collectors.toList());

        System.out.println("=== 'Java' 검색 결과 ===");
        for (Todo todo : results) {
            System.out.println(todo.getTitle());
        }
        System.out.println("총 " + results.size() + "건");
    }
}
```

**예상 출력**:
```
=== 'Java' 검색 결과 ===
Java 공부
Java 프로젝트
총 2건
```

<details>
<summary><strong>정답 보기</strong></summary>

```java
import java.util.*;
import java.util.stream.Collectors;

public class InterfaceExercise20 {
    static class Todo {
        private String title;
        private int hours;

        public Todo(String title, int hours) {
            this.title = title;
            this.hours = hours;
        }

        public String getTitle() { return title; }
        public int getHours() { return hours; }
    }

    @FunctionalInterface
    interface SearchStrategy {
        boolean matches(Todo todo);
    }

    static class TitleSearchStrategy implements SearchStrategy {
        private String keyword;

        public TitleSearchStrategy(String keyword) {
            this.keyword = keyword;
        }

        @Override
        public boolean matches(Todo todo) {
            return todo.getTitle().contains(keyword);
        }
    }

    public static void main(String[] args) {
        List<Todo> todoList = new ArrayList<>();
        todoList.add(new Todo("Java 공부", 3));
        todoList.add(new Todo("운동하기", 1));
        todoList.add(new Todo("Java 프로젝트", 5));

        // 검색 전략 사용
        SearchStrategy strategy = new TitleSearchStrategy("Java");

        List<Todo> results = todoList.stream()
            .filter(todo -> strategy.matches(todo))
            .collect(Collectors.toList());

        System.out.println("=== 'Java' 검색 결과 ===");
        for (Todo todo : results) {
            System.out.println(todo.getTitle());
        }
        System.out.println("총 " + results.size() + "건");
    }
}
```

**출력**:
```
=== 'Java' 검색 결과 ===
Java 공부
Java 프로젝트
총 2건
```

</details>

---

**문제 21**: 인터페이스를 람다로 구현하여 사용하세요.

```java
import java.util.*;
import java.util.stream.Collectors;

public class LambdaInterfaceExercise21 {
    enum Priority { HIGH, MEDIUM, LOW }

    static class Todo {
        private String title;
        private Priority priority;
        private boolean done;

        public Todo(String title, Priority priority, boolean done) {
            this.title = title;
            this.priority = priority;
            this.done = done;
        }

        public String getTitle() { return title; }
        public Priority getPriority() { return priority; }
        public boolean isDone() { return done; }
    }

    // 함수형 인터페이스
    @FunctionalInterface
    interface SearchStrategy {
        boolean matches(Todo todo);
    }

    private static List<Todo> todoList = new ArrayList<>();

    // 검색 메서드
    public static List<Todo> search(SearchStrategy strategy) {
        return todoList.stream()
            .filter(todo -> strategy.matches(todo))
            .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        todoList.add(new Todo("긴급 보고서", Priority.HIGH, false));
        todoList.add(new Todo("회의 준비", Priority.MEDIUM, true));
        todoList.add(new Todo("프로젝트 검토", Priority.HIGH, true));

        // TODO: 람다로 "중요도 HIGH" 검색 전략을 구현하세요
        SearchStrategy highPriority = ? -> ?.getPriority() == Priority.HIGH;

        // TODO: search 메서드에 람다를 직접 전달하세요
        List<Todo> doneResults = search(? -> ?.isDone());

        System.out.println("=== HIGH 중요도 TODO ===");
        List<Todo> highResults = search(highPriority);
        for (Todo todo : highResults) {
            System.out.println(todo.getTitle());
        }

        System.out.println("\n=== 완료된 TODO ===");
        for (Todo todo : doneResults) {
            System.out.println(todo.getTitle());
        }
    }
}
```

**예상 출력**:
```
=== HIGH 중요도 TODO ===
긴급 보고서
프로젝트 검토

=== 완료된 TODO ===
회의 준비
프로젝트 검토
```

<details>
<summary><strong>정답 보기</strong></summary>

```java
import java.util.*;
import java.util.stream.Collectors;

public class LambdaInterfaceExercise21 {
    enum Priority { HIGH, MEDIUM, LOW }

    static class Todo {
        private String title;
        private Priority priority;
        private boolean done;

        public Todo(String title, Priority priority, boolean done) {
            this.title = title;
            this.priority = priority;
            this.done = done;
        }

        public String getTitle() { return title; }
        public Priority getPriority() { return priority; }
        public boolean isDone() { return done; }
    }

    @FunctionalInterface
    interface SearchStrategy {
        boolean matches(Todo todo);
    }

    private static List<Todo> todoList = new ArrayList<>();

    public static List<Todo> search(SearchStrategy strategy) {
        return todoList.stream()
            .filter(todo -> strategy.matches(todo))
            .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        todoList.add(new Todo("긴급 보고서", Priority.HIGH, false));
        todoList.add(new Todo("회의 준비", Priority.MEDIUM, true));
        todoList.add(new Todo("프로젝트 검토", Priority.HIGH, true));

        // 람다로 검색 전략 구현
        SearchStrategy highPriority = todo -> todo.getPriority() == Priority.HIGH;

        // 람다를 직접 전달
        List<Todo> doneResults = search(todo -> todo.isDone());
        // 또는 메서드 레퍼런스: search(Todo::isDone)

        System.out.println("=== HIGH 중요도 TODO ===");
        List<Todo> highResults = search(highPriority);
        for (Todo todo : highResults) {
            System.out.println(todo.getTitle());
        }

        System.out.println("\n=== 완료된 TODO ===");
        for (Todo todo : doneResults) {
            System.out.println(todo.getTitle());
        }
    }
}
```

**출력**:
```
=== HIGH 중요도 TODO ===
긴급 보고서
프로젝트 검토

=== 완료된 TODO ===
회의 준비
프로젝트 검토
```

</details>

---

**문제 22**: default 메서드를 활용한 인터페이스를 완성하세요.

```java
import java.util.*;

public class DefaultMethodExercise22 {
    enum Priority {
        HIGH("높음"), MEDIUM("보통"), LOW("낮음");

        private String displayName;
        Priority(String displayName) { this.displayName = displayName; }
        public String getDisplayName() { return displayName; }
    }

    interface Printable {
        String getDisplayText();

        // TODO: default 메서드를 정의하세요 (대괄호로 감싸서 출력)
        ? void printFormatted() {
            System.out.println("[" + getDisplayText() + "]");
        }
    }

    // Todo 클래스에서 구현
    static class Todo implements Printable {
        private String title;
        private Priority priority;

        public Todo(String title, Priority priority) {
            this.title = title;
            this.priority = priority;
        }

        // TODO: getDisplayText 메서드를 구현하세요
        @Override
        public String ?() {
            return title + " (" + priority.getDisplayName() + ")";
        }

        // printFormatted()는 구현하지 않아도 됨 (default 메서드)
    }

    public static void main(String[] args) {
        List<Todo> todos = new ArrayList<>();
        todos.add(new Todo("회의 준비", Priority.HIGH));
        todos.add(new Todo("이메일 확인", Priority.LOW));
        todos.add(new Todo("보고서 작성", Priority.MEDIUM));

        System.out.println("=== TODO 출력 (default 메서드 활용) ===");
        for (Todo todo : todos) {
            todo.printFormatted();
        }
    }
}
```

**예상 출력**:
```
=== TODO 출력 (default 메서드 활용) ===
[회의 준비 (높음)]
[이메일 확인 (낮음)]
[보고서 작성 (보통)]
```

<details>
<summary><strong>정답 보기</strong></summary>

```java
import java.util.*;

public class DefaultMethodExercise22 {
    enum Priority {
        HIGH("높음"), MEDIUM("보통"), LOW("낮음");

        private String displayName;
        Priority(String displayName) { this.displayName = displayName; }
        public String getDisplayName() { return displayName; }
    }

    interface Printable {
        String getDisplayText();

        default void printFormatted() {
            System.out.println("[" + getDisplayText() + "]");
        }
    }

    static class Todo implements Printable {
        private String title;
        private Priority priority;

        public Todo(String title, Priority priority) {
            this.title = title;
            this.priority = priority;
        }

        @Override
        public String getDisplayText() {
            return title + " (" + priority.getDisplayName() + ")";
        }
    }

    public static void main(String[] args) {
        List<Todo> todos = new ArrayList<>();
        todos.add(new Todo("회의 준비", Priority.HIGH));
        todos.add(new Todo("이메일 확인", Priority.LOW));
        todos.add(new Todo("보고서 작성", Priority.MEDIUM));

        System.out.println("=== TODO 출력 (default 메서드 활용) ===");
        for (Todo todo : todos) {
            todo.printFormatted();
        }
    }
}
```

**출력**:
```
=== TODO 출력 (default 메서드 활용) ===
[회의 준비 (높음)]
[이메일 확인 (낮음)]
[보고서 작성 (보통)]
```

</details>

---

**문제 23**: 여러 인터페이스를 구현하는 클래스를 완성하세요.

```java
import java.util.*;

public class MultiInterfaceExercise23 {
    interface Identifiable {
        int getId();
    }

    interface Completable {
        boolean isDone();
        void setDone(boolean done);
    }

    // TODO: Todo 클래스가 두 인터페이스를 모두 구현하도록 선언하세요
    static class Todo ? Identifiable, Completable {
        private int id;
        private String title;
        private boolean done;

        public Todo(int id, String title) {
            this.id = id;
            this.title = title;
            this.done = false;
        }

        public String getTitle() { return title; }

        // TODO: Identifiable 인터페이스 구현
        @Override
        public int ?() {
            return this.id;
        }

        // TODO: Completable 인터페이스 구현
        @Override
        public boolean ?() {
            return this.done;
        }

        @Override
        public void ?(boolean done) {
            this.done = done;
        }
    }

    public static void main(String[] args) {
        List<Todo> todos = new ArrayList<>();
        todos.add(new Todo(1, "Java 공부"));
        todos.add(new Todo(2, "운동하기"));
        todos.add(new Todo(3, "독서"));

        // 2번 TODO 완료 처리
        todos.get(1).setDone(true);

        System.out.println("=== TODO 상태 ===");
        for (Todo todo : todos) {
            String status = todo.isDone() ? "완료" : "미완료";
            System.out.printf("[%d] %s - %s%n", todo.getId(), todo.getTitle(), status);
        }
    }
}
```

**예상 출력**:
```
=== TODO 상태 ===
[1] Java 공부 - 미완료
[2] 운동하기 - 완료
[3] 독서 - 미완료
```

<details>
<summary><strong>정답 보기</strong></summary>

```java
import java.util.*;

public class MultiInterfaceExercise23 {
    interface Identifiable {
        int getId();
    }

    interface Completable {
        boolean isDone();
        void setDone(boolean done);
    }

    static class Todo implements Identifiable, Completable {
        private int id;
        private String title;
        private boolean done;

        public Todo(int id, String title) {
            this.id = id;
            this.title = title;
            this.done = false;
        }

        public String getTitle() { return title; }

        @Override
        public int getId() {
            return this.id;
        }

        @Override
        public boolean isDone() {
            return this.done;
        }

        @Override
        public void setDone(boolean done) {
            this.done = done;
        }
    }

    public static void main(String[] args) {
        List<Todo> todos = new ArrayList<>();
        todos.add(new Todo(1, "Java 공부"));
        todos.add(new Todo(2, "운동하기"));
        todos.add(new Todo(3, "독서"));

        // 2번 TODO 완료 처리
        todos.get(1).setDone(true);

        System.out.println("=== TODO 상태 ===");
        for (Todo todo : todos) {
            String status = todo.isDone() ? "완료" : "미완료";
            System.out.printf("[%d] %s - %s%n", todo.getId(), todo.getTitle(), status);
        }
    }
}
```

**출력**:
```
=== TODO 상태 ===
[1] Java 공부 - 미완료
[2] 운동하기 - 완료
[3] 독서 - 미완료
```

</details>

---

**문제 24**: 표준 함수형 인터페이스를 사용하여 검색 기능을 리팩토링하세요.

```java
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class PredicateRefactorExercise24 {
    enum Priority { HIGH, MEDIUM, LOW }

    static class Todo {
        private String title;
        private Priority priority;
        private boolean done;

        public Todo(String title, Priority priority, boolean done) {
            this.title = title;
            this.priority = priority;
            this.done = done;
        }

        public String getTitle() { return title; }
        public Priority getPriority() { return priority; }
        public boolean isDone() { return done; }
    }

    private static List<Todo> todoList = new ArrayList<>();

    // TODO: 표준 함수형 인터페이스로 변경하세요
    // Predicate<T>: T를 받아 boolean 반환
    public static List<Todo> search(?<Todo> condition) {
        return todoList.stream()
            .filter(?)
            .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        todoList.add(new Todo("긴급 보고서", Priority.HIGH, false));
        todoList.add(new Todo("회의 준비", Priority.HIGH, true));
        todoList.add(new Todo("이메일 확인", Priority.LOW, false));
        todoList.add(new Todo("프로젝트 마무리", Priority.HIGH, false));

        // TODO: Predicate를 사용하여 호출하세요
        List<Todo> highPriority = search(todo -> todo.getPriority() == ?.HIGH);

        // Predicate 조합
        Predicate<Todo> isUrgent = todo -> todo.getPriority() == Priority.HIGH;
        Predicate<Todo> isNotDone = todo -> !todo.isDone();
        List<Todo> urgentUndone = search(isUrgent.and(isNotDone));

        System.out.println("=== HIGH 중요도 ===");
        for (Todo todo : highPriority) {
            System.out.println(todo.getTitle());
        }

        System.out.println("\n=== 긴급 미완료 (조합) ===");
        for (Todo todo : urgentUndone) {
            System.out.println(todo.getTitle());
        }
    }
}
```

**예상 출력**:
```
=== HIGH 중요도 ===
긴급 보고서
회의 준비
프로젝트 마무리

=== 긴급 미완료 (조합) ===
긴급 보고서
프로젝트 마무리
```

<details>
<summary><strong>정답 보기</strong></summary>

```java
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class PredicateRefactorExercise24 {
    enum Priority { HIGH, MEDIUM, LOW }

    static class Todo {
        private String title;
        private Priority priority;
        private boolean done;

        public Todo(String title, Priority priority, boolean done) {
            this.title = title;
            this.priority = priority;
            this.done = done;
        }

        public String getTitle() { return title; }
        public Priority getPriority() { return priority; }
        public boolean isDone() { return done; }
    }

    private static List<Todo> todoList = new ArrayList<>();

    // 표준 함수형 인터페이스 Predicate 사용
    public static List<Todo> search(Predicate<Todo> condition) {
        return todoList.stream()
            .filter(condition)
            .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        todoList.add(new Todo("긴급 보고서", Priority.HIGH, false));
        todoList.add(new Todo("회의 준비", Priority.HIGH, true));
        todoList.add(new Todo("이메일 확인", Priority.LOW, false));
        todoList.add(new Todo("프로젝트 마무리", Priority.HIGH, false));

        // Predicate를 사용하여 호출
        List<Todo> highPriority = search(todo -> todo.getPriority() == Priority.HIGH);

        // Predicate 조합
        Predicate<Todo> isUrgent = todo -> todo.getPriority() == Priority.HIGH;
        Predicate<Todo> isNotDone = todo -> !todo.isDone();
        List<Todo> urgentUndone = search(isUrgent.and(isNotDone));

        System.out.println("=== HIGH 중요도 ===");
        for (Todo todo : highPriority) {
            System.out.println(todo.getTitle());
        }

        System.out.println("\n=== 긴급 미완료 (조합) ===");
        for (Todo todo : urgentUndone) {
            System.out.println(todo.getTitle());
        }
    }
}
```

**출력**:
```
=== HIGH 중요도 ===
긴급 보고서
회의 준비
프로젝트 마무리

=== 긴급 미완료 (조합) ===
긴급 보고서
프로젝트 마무리
```

**표준 함수형 인터페이스 사용의 장점**:
- 커스텀 인터페이스 정의 불필요
- `and()`, `or()`, `negate()` 같은 유틸리티 메서드 활용 가능
- 다른 라이브러리와의 호환성

</details>

---

[← 이전: Step 11](step_11.md) | [목차](00.overview.md) | [다음: Step 13 →](step_13.md)