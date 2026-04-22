# Bài tập: Chức năng sửa món ăn

## Luồng xử lý

### 1. User click "Edit" tại View A (dish-list)

Gửi request: `/bai3/edit/{id}`

---

### 2. Controller nhận request

```java
@GetMapping("/bai3/edit/{id}")
public String editDish(@PathVariable("id") Long id, Model model) {
    Dish dish = dishService.getDishById(id);
    
    if (dish != null) {
        model.addAttribute("dish", dish);
        return "edit-dish"; // View B
    } else {
        model.addAttribute("error", "Không tìm thấy món ăn yêu cầu!");
        return "redirect:/bai2/dishes";
    }
}
```

**Giải thích:**
- `@GetMapping("/bai3/edit/{id}")`: Map GET request với path variable `id`
- `dishService.getDishById(id)`: Truy vấn món ăn theo ID từ database
- Nếu tìm thấy → đưa object `dish` vào model, trả về View B (`edit-dish`)
- Nếu không tìm thấy → redirect về danh sách kèm thông báo lỗi

---

### 3. View B (edit-dish.html) hiển thị form

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <title>Sửa món ăn</title>
</head>
<body>
    <h2>Sửa thông tin món ăn</h2>

    <form th:action="@{/bai3/update}" th:object="${dish}" method="post">
        <input type="hidden" th:field="*{id}" />

        <label>Tên món ăn:</label>
        <input type="text" th:field="*{name}" required />

        <label>Mô tả:</label>
        <textarea th:field="*{description}"></textarea>

        <label>Giá:</label>
        <input type="number" th:field="*{price}" required />

        <label>Danh mục:</label>
        <input type="text" th:field="*{category}" />

        <button type="submit">Cập nhật</button>
        <a th:href="@{/bai2/dishes}">Hủy</a>
    </form>
</body>
</html>
```

**Giải thích:**
- `th:object="${dish}"`: Bind form với object `dish` từ model
- `th:field="*{id}"`: Hidden field giữ lại ID để xác định bản ghi cần update
- `th:field="*{name}"`, `*{price}`,... : Tự động điền sẵn giá trị hiện tại vào form

---

### 4. User chỉnh sửa và submit form

Gửi POST request: `/bai3/update`

---

### 5. Controller xử lý cập nhật

```java
@PostMapping("/bai3/update")
public String updateDish(@ModelAttribute("dish") Dish dish, Model model) {
    boolean updated = dishService.updateDish(dish);

    if (updated) {
        return "redirect:/bai2/dishes"; // Quay về danh sách
    } else {
        model.addAttribute("error", "Cập nhật thất bại, vui lòng thử lại!");
        return "edit-dish"; // Ở lại form, hiển thị lỗi
    }
}
```

**Giải thích:**
- `@ModelAttribute("dish")`: Nhận dữ liệu từ form và bind vào object `Dish`
- `dishService.updateDish(dish)`: Gọi service để lưu thay đổi vào database
- Thành công → redirect về trang danh sách
- Thất bại → ở lại trang edit, hiển thị thông báo lỗi

---

### 6. Service Layer

```java
@Service
public class DishService {

    @Autowired
    private DishRepository dishRepository;

    public Dish getDishById(Long id) {
        return dishRepository.findById(id).orElse(null);
    }

    public boolean updateDish(Dish dish) {
        try {
            dishRepository.save(dish);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
```

---

## Sơ đồ luồng xử lý

```
[View A - dish-list]
        |
        | GET /bai3/edit/{id}
        ↓
[Controller - editDish()]
        |
        | dishService.getDishById(id)
        ↓
   [Tìm thấy?]
    /         \
  Có           Không
  |              |
  ↓              ↓
[View B        redirect
edit-dish]    /bai2/dishes
  |
  | POST /bai3/update
  ↓
[Controller - updateDish()]
        |
        | dishService.updateDish(dish)
        ↓
   [Thành công?]
    /           \
  Có             Không
  |                |
  ↓                ↓
redirect         View B
/bai2/dishes   (hiện lỗi)
```

---

## Cấu trúc project liên quan

```
src/
├── main/
│   ├── java/
│   │   └── com/example/
│   │       ├── controller/
│   │       │   └── DishController.java
│   │       ├── service/
│   │       │   └── DishService.java
│   │       ├── repository/
│   │       │   └── DishRepository.java
│   │       └── model/
│   │           └── Dish.java
│   └── resources/
│       └── templates/
│           ├── dish-list.html     ← View A
│           └── edit-dish.html     ← View B
```

---

## Lưu ý quan trọng

| Điểm cần chú ý | Chi tiết |
|---|---|
| Hidden field `id` | Bắt buộc có trong form để xác định bản ghi cần update |
| Validation | Nên thêm `@Valid` và `BindingResult` để kiểm tra dữ liệu đầu vào |
| Redirect sau POST | Áp dụng **PRG pattern** (Post/Redirect/Get) tránh submit trùng |
| Xử lý lỗi | Luôn kiểm tra `null` khi `getDishById()` để tránh NullPointerException |