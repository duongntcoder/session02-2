# RESTful API Design

## Giới thiệu

Hệ thống quản lý **User** và **Task**.

- Một User có thể có nhiều Task.
- Một Task chỉ thuộc về một User.

---

# User APIs

## 1. Lấy danh sách người dùng

**Method**

```http
GET /api/users
```

---

## 2. Tạo người dùng

```http
POST /api/users
```

Request Body

```json
{
  "name": "Nguyen Van A",
  "role": "USER"
}
```

---

## 3. Cập nhật vai trò người dùng

```http
PUT /api/users/{id}/role
```

Request Body

```json
{
  "role": "ADMIN"
}
```

Ví dụ

```http
PUT /api/users/1/role
```

---

## 4. Xóa người dùng

```http
DELETE /api/users/{id}
```

Ví dụ

```http
DELETE /api/users/2
```

---

# Task APIs

## 1. Lấy danh sách công việc

```http
GET /api/tasks
```

---

## 2. Tạo công việc

```http
POST /api/tasks
```

Request Body

```json
{
  "title": "Complete Assignment",
  "priority": "HIGH",
  "status": "TODO"
}
```

---

## 3. Cập nhật trạng thái công việc

```http
PUT /api/tasks/{id}/status
```

Request Body

```json
{
  "status": "DONE"
}
```

Ví dụ

```http
PUT /api/tasks/5/status
```

---

## 4. Xóa công việc

```http
DELETE /api/tasks/{id}
```

Ví dụ

```http
DELETE /api/tasks/5
```

---

## 5. Tìm công việc có độ ưu tiên HIGH

```http
GET /api/tasks?priority=HIGH
```

---

## 6. Tìm công việc có độ ưu tiên HIGH và userId = 1

```http
GET /api/tasks?priority=HIGH&userId=1
```

---

## 7. Liệt kê toàn bộ công việc của một người dùng

```http
GET /api/users/{id}/tasks
```

Ví dụ

```http
GET /api/users/1/tasks
```

---

## 8. Gán công việc cho người dùng

```http
PUT /api/tasks/{taskId}/user/{userId}
```

Ví dụ

```http
PUT /api/tasks/5/user/1
```

---

# Quan hệ giữa User và Task

- Một User có nhiều Task (One-to-Many).
- Một Task thuộc về một User.
- Task lưu khóa ngoại `userId`.

Ví dụ:

```json
{
  "id": 5,
  "title": "Learn Spring Boot",
  "priority": "HIGH",
  "status": "TODO",
  "userId": 1
}
```

---

# HTTP Methods

| Method | Ý nghĩa |
|--------|---------|
| GET | Lấy dữ liệu |
| POST | Tạo mới |
| PUT | Cập nhật |
| DELETE | Xóa |

---

# Quy tắc RESTful

- Sử dụng danh từ số nhiều (`users`, `tasks`).
- Không dùng động từ trong URL.
- Dùng đúng HTTP Method.
- Biểu diễn quan hệ giữa User và Task bằng `userId` hoặc tài nguyên lồng nhau (`/users/{id}/tasks`).