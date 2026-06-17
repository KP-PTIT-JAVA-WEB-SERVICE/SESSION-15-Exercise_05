# Sáng tạo: Xây dựng Auth API - Đăng ký & Đăng nhập JSON

## Phần 1 - Phân tích logic

### Vai trò của @RestController

`@RestController` dùng để xây dựng REST API.

Các giá trị trả về từ method sẽ tự động được chuyển thành JSON thay vì render HTML.

Ví dụ:

```java
@RestController
public class AuthController {
}
```

---

### Vai trò của @RequestBody

`@RequestBody` dùng để ánh xạ dữ liệu JSON từ request vào Java Object.

Ví dụ:

Request:

```json
{
  "username": "kien",
  "password": "123456"
}
```

Controller:

```java
@PostMapping("/login")
public void login(
        @RequestBody LoginRequest request
) {
}
```

Spring sẽ tự động chuyển JSON thành đối tượng `LoginRequest`.

---

### Vai trò của ResponseEntity

`ResponseEntity` cho phép tùy chỉnh:

- HTTP Status Code
- Response Body
- Header

Ví dụ:

```java
return ResponseEntity.ok(response);
```

```java
return ResponseEntity.status(201)
        .body(response);
```

Nhờ đó API có thể trả về đúng mã:

- 200 OK
- 201 Created
- 401 Unauthorized
- 409 Conflict

theo yêu cầu nghiệp vụ.

---

## Kết luận

Kết hợp:

- `@RestController`
- `@RequestBody`
- `ResponseEntity`

giúp xây dựng RESTful API chuẩn JSON, dễ tích hợp với Mobile App và SPA Frontend.