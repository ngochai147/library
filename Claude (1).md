# Smart Library Navigator

## 1. Giới thiệu

Smart Library Navigator là hệ thống quản lý thư viện thông minh giúp sinh viên dễ dàng tìm kiếm, tra cứu và mượn sách. Hệ thống hỗ trợ quản lý đầu sách, vị trí lưu trữ, lịch sử mượn trả và thống kê hoạt động thư viện.

Phiên bản hiện tại tập trung vào các chức năng nghiệp vụ cốt lõi. Các tính năng AI nhận diện sách và IoT dẫn đường bằng đèn LED sẽ được phát triển ở giai đoạn mở rộng.

---

## 2. Vai trò người dùng

### Sinh viên

- Đăng ký tài khoản
- Đăng nhập
- Quên mật khẩu
- Tìm kiếm sách
- Xem danh sách sách
- Xem chi tiết sách
- Xem vị trí sách
- Gửi yêu cầu mượn sách
- Theo dõi sách đang mượn
- Xem lịch sử mượn trả
- Quản lý thông tin cá nhân

### Thủ thư

- Quản lý sách
- Quản lý vị trí sách
- Quản lý sinh viên
- Xác nhận mượn sách
- Xác nhận trả sách
- Theo dõi lịch sử mượn trả
- Xem báo cáo thống kê

### Admin

- Quản lý tài khoản
- Quản lý phân quyền
- Quản lý hệ thống
- Quản lý thư viện
- Xem dashboard tổng quan

---

## 3. Luồng tổng thể hệ thống

```text
Người dùng mở hệ thống
        │
        ▼
Đăng nhập / Đăng ký / Quên mật khẩu
        │
        ▼
Hệ thống xác định vai trò
        │
        ├── Sinh viên
        │       ├── Tìm kiếm sách
        │       ├── Xem danh sách sách
        │       ├── Xem chi tiết sách
        │       ├── Xem vị trí sách
        │       ├── Đăng ký mượn sách
        │       ├── Theo dõi sách đang mượn
        │       ├── Xem lịch sử mượn trả
        │       └── Quản lý thông tin cá nhân
        │
        ├── Thủ thư
        │       ├── Quản lý sách
        │       ├── Quản lý vị trí sách
        │       ├── Quản lý sinh viên
        │       ├── Xác nhận mượn sách
        │       ├── Xác nhận trả sách
        │       └── Xem báo cáo thống kê
        │
        └── Admin
                ├── Quản lý tài khoản
                ├── Quản lý phân quyền
                ├── Quản lý hệ thống
                ├── Quản lý thư viện
                └── Dashboard tổng quan
```

---

## 4. Module xác thực người dùng

### Đăng ký

- Người dùng nhập thông tin cá nhân.
- Hệ thống kiểm tra dữ liệu hợp lệ.
- Hệ thống kiểm tra tài khoản/email/mã sinh viên đã tồn tại chưa.
- Nếu hợp lệ, hệ thống tạo tài khoản mới.
- Người dùng được chuyển về màn hình đăng nhập.

### Đăng nhập

- Người dùng nhập tài khoản và mật khẩu.
- Hệ thống xác thực thông tin.
- Hệ thống kiểm tra trạng thái tài khoản.
- Hệ thống xác định vai trò.
- Người dùng được điều hướng đến màn hình phù hợp.

### Quên mật khẩu

- Người dùng chọn chức năng quên mật khẩu.
- Người dùng nhập email hoặc mã sinh viên.
- Hệ thống xác minh tài khoản.
- Người dùng nhận mã xác nhận hoặc liên kết đặt lại mật khẩu.
- Người dùng nhập mật khẩu mới.
- Hệ thống cập nhật mật khẩu mới.

---

## 5. Module tìm kiếm sách

```text
Tìm kiếm sách
    │
    ├── Tìm theo tên sách
    ├── Tìm theo tác giả
    ├── Tìm theo thể loại
    ├── Tìm theo nhà xuất bản
    ├── Tìm theo mã sách
    ├── Xem sách mới
    ├── Xem sách nổi bật
    ├── Xem sách còn sẵn
    └── Xem chi tiết sách
```

Mục tiêu:

- Giúp người dùng tra cứu sách nhanh chóng.
- Hỗ trợ tìm kiếm bằng từ khóa.
- Hiển thị tình trạng và vị trí sách.
- Cho phép sinh viên xem sách còn hay hết trước khi đăng ký mượn.

---

## 6. Module chi tiết sách

```text
Chi tiết sách
    │
    ├── Tên sách
    ├── Ảnh bìa
    ├── Tác giả
    ├── Nhà xuất bản
    ├── Thể loại
    ├── Mô tả
    ├── Số lượng còn lại
    ├── Tình trạng sách
    ├── Vị trí lưu trữ
    └── Đăng ký mượn
```

---

## 7. Module quản lý vị trí sách

```text
Quản lý vị trí sách
    │
    ├── Khu vực
    ├── Kệ sách
    ├── Tầng kệ
    ├── Ô chứa sách
    ├── Gán vị trí cho sách
    └── Tra cứu vị trí
```

Ví dụ:

```text
Đắc Nhân Tâm

Khu A
 └── Kệ 2
      └── Tầng 3
            └── Ô 5
```

---

## 8. Module mượn sách

```text
Mượn sách
    │
    ├── Tạo yêu cầu mượn
    ├── Kiểm tra điều kiện mượn
    ├── Chờ xác nhận
    ├── Thủ thư duyệt yêu cầu
    ├── Tạo phiếu mượn
    └── Cập nhật trạng thái sách
```

Luồng hoạt động:

```text
Sinh viên chọn sách
        │
        ▼
Gửi yêu cầu mượn
        │
        ▼
Hệ thống kiểm tra điều kiện
        │
        ▼
Thủ thư xác nhận
        │
        ▼
Tạo phiếu mượn
        │
        ▼
Sinh viên nhận sách
```

Điều kiện mượn có thể gồm:

- Sách còn số lượng khả dụng.
- Sinh viên không bị khóa tài khoản.
- Sinh viên không mượn quá số lượng cho phép.
- Sinh viên không có sách quá hạn chưa xử lý.

---

## 9. Module trả sách

```text
Trả sách
    │
    ├── Tra cứu phiếu mượn
    ├── Kiểm tra hạn trả
    ├── Xác nhận trả sách
    ├── Cập nhật trạng thái phiếu
    ├── Cập nhật số lượng sách
    └── Lưu lịch sử trả sách
```

Luồng hoạt động:

```text
Sinh viên mang sách đến
        │
        ▼
Thủ thư tìm phiếu mượn
        │
        ▼
Kiểm tra tình trạng sách
        │
        ▼
Xác nhận trả
        │
        ▼
Cập nhật kho sách
```

---

## 10. Module quản lý mượn trả

```text
Quản lý mượn trả
    │
    ├── Danh sách đang mượn
    ├── Danh sách đã trả
    ├── Danh sách quá hạn
    ├── Chi tiết phiếu mượn
    ├── Gia hạn mượn
    └── Lịch sử mượn trả
```

---

## 11. Module quản lý sách

```text
Quản lý sách
    │
    ├── Thêm sách
    ├── Cập nhật sách
    ├── Xóa sách
    ├── Quản lý số lượng
    ├── Quản lý vị trí
    ├── Quản lý thể loại
    ├── Quản lý tác giả
    └── Quản lý nhà xuất bản
```

---

## 12. Module quản lý sinh viên

```text
Quản lý sinh viên
    │
    ├── Thêm sinh viên
    ├── Cập nhật thông tin
    ├── Khóa tài khoản
    ├── Mở khóa tài khoản
    ├── Xem lịch sử mượn
    └── Theo dõi vi phạm quá hạn
```

---

## 13. Dashboard thống kê

```text
Dashboard
    │
    ├── Tổng số đầu sách
    ├── Tổng số sách
    ├── Tổng số sinh viên
    ├── Sách đang được mượn
    ├── Sách quá hạn
    ├── Top sách được mượn nhiều
    ├── Top thể loại được đọc nhiều
    ├── Sinh viên mượn nhiều nhất
    └── Thống kê theo thời gian
```

---

## 14. Kiến trúc đề xuất

Hệ thống nên áp dụng kiến trúc nhiều lớp kết hợp với hướng domain để dễ mở rộng, dễ bảo trì.

### Kiến trúc tổng quan

```text
Client / Mobile App / Web
        │
        ▼
Presentation Layer
        │
        ▼
Application Layer
        │
        ▼
Domain Layer
        │
        ▼
Infrastructure Layer
```

---

### 14.1 Presentation Layer

Đây là lớp tiếp nhận yêu cầu từ người dùng.

Nhiệm vụ:

- Nhận request từ giao diện.
- Kiểm tra dữ liệu đầu vào cơ bản.
- Gọi use case tương ứng.
- Trả kết quả về cho client.

Ví dụ chức năng:

- Đăng nhập
- Tìm kiếm sách
- Gửi yêu cầu mượn sách
- Xác nhận trả sách
- Quản lý sách

Lớp này không nên chứa logic nghiệp vụ phức tạp.

---

### 14.2 Application Layer

Đây là lớp điều phối nghiệp vụ.

Nhiệm vụ:

- Xử lý các use case chính.
- Điều phối giữa các domain.
- Quản lý transaction nghiệp vụ.
- Gọi domain service khi cần.

Ví dụ use case:

```text
BorrowBookUseCase
ReturnBookUseCase
SearchBookUseCase
CreateBookUseCase
AssignBookLocationUseCase
ResetPasswordUseCase
```

Ví dụ luồng `BorrowBookUseCase`:

```text
Nhận yêu cầu mượn
        │
        ▼
Kiểm tra sinh viên
        │
        ▼
Kiểm tra sách
        │
        ▼
Kiểm tra điều kiện mượn
        │
        ▼
Tạo phiếu mượn
        │
        ▼
Cập nhật trạng thái sách
```

---

### 14.3 Domain Layer

Đây là lớp chứa logic nghiệp vụ cốt lõi.

Nhiệm vụ:

- Định nghĩa các đối tượng nghiệp vụ.
- Chứa các quy tắc nghiệp vụ quan trọng.
- Không phụ thuộc vào giao diện, database hay framework.

Các domain chính:

```text
User
Student
Book
Category
Author
Publisher
BookLocation
BorrowRequest
BorrowRecord
ReturnRecord
LibraryPolicy
```

Ví dụ rule nghiệp vụ:

- Sinh viên chỉ được mượn tối đa một số lượng sách nhất định.
- Không được mượn sách nếu đang có sách quá hạn.
- Không được mượn sách đã hết số lượng.
- Sách sau khi trả phải cập nhật trạng thái khả dụng.
- Phiếu mượn quá hạn phải được đánh dấu.

---

### 14.4 Infrastructure Layer

Đây là lớp phụ trách các chi tiết kỹ thuật.

Nhiệm vụ:

- Lưu trữ dữ liệu.
- Gửi email.
- Xử lý file ảnh.
- Tích hợp dịch vụ ngoài.
- Tích hợp AI hoặc IoT trong tương lai.

Ví dụ:

```text
BookRepositoryImpl
UserRepositoryImpl
EmailServiceImpl
FileStorageServiceImpl
NotificationServiceImpl
AIRecognitionServiceImpl
IoTNavigatorServiceImpl
```

---

## 15. Design Pattern nên áp dụng

### 15.1 Repository Pattern

Dùng để tách logic truy xuất dữ liệu khỏi logic nghiệp vụ.

Mục tiêu:

- Domain không phụ thuộc trực tiếp vào cách lưu dữ liệu.
- Dễ thay đổi cách lưu trữ sau này.
- Dễ viết test cho nghiệp vụ.

Ví dụ:

```text
BookRepository
    ├── findById()
    ├── search()
    ├── save()
    └── update()
```

Áp dụng cho:

- UserRepository
- BookRepository
- BorrowRecordRepository
- BookLocationRepository

---

### 15.2 Service Layer Pattern

Dùng để gom các logic nghiệp vụ phức tạp thành các service rõ ràng.

Ví dụ:

```text
BookService
BorrowService
ReturnService
UserService
AuthService
LocationService
```

Nên dùng service cho các nghiệp vụ:

- Mượn sách
- Trả sách
- Kiểm tra điều kiện mượn
- Tìm kiếm sách
- Quản lý vị trí sách

---

### 15.3 Use Case Pattern

Mỗi hành động chính của hệ thống nên được tách thành một use case riêng.

Ví dụ:

```text
LoginUseCase
RegisterUseCase
ForgotPasswordUseCase
SearchBookUseCase
BorrowBookUseCase
ReturnBookUseCase
UpdateBookLocationUseCase
```

Lợi ích:

- Dễ đọc.
- Dễ test.
- Dễ mở rộng.
- Tránh gom quá nhiều logic vào một service lớn.

---

### 15.4 DTO Pattern

Dùng để tách dữ liệu giao tiếp với bên ngoài khỏi dữ liệu nghiệp vụ bên trong.

Ví dụ:

```text
BookDetailResponse
BookSearchResponse
BorrowBookRequest
ReturnBookRequest
LoginRequest
RegisterRequest
```

Lợi ích:

- Không lộ cấu trúc nội bộ.
- Dễ kiểm soát dữ liệu trả về.
- Dễ thay đổi giao diện mà không ảnh hưởng domain.

---

### 15.5 Mapper Pattern

Dùng để chuyển đổi dữ liệu giữa các lớp.

Ví dụ:

```text
BookEntity → Book
Book → BookDetailResponse
BorrowRecord → BorrowHistoryResponse
```

Lợi ích:

- Code rõ ràng.
- Tránh việc controller hoặc service phải xử lý chuyển đổi quá nhiều.
- Dễ bảo trì khi dữ liệu thay đổi.

---

### 15.6 Strategy Pattern

Dùng khi có nhiều cách xử lý khác nhau cho cùng một nghiệp vụ.

Có thể áp dụng cho tìm kiếm sách:

```text
SearchStrategy
    ├── SearchByTitle
    ├── SearchByAuthor
    ├── SearchByCategory
    └── SearchByPublisher
```

Có thể áp dụng cho thông báo:

```text
NotificationStrategy
    ├── EmailNotification
    ├── InAppNotification
    └── SMSNotification
```

Có thể áp dụng cho xác thực sau này:

```text
AuthenticationStrategy
    ├── PasswordLogin
    ├── GoogleLogin
    └── StudentCodeLogin
```

---

### 15.7 State Pattern

Dùng để quản lý trạng thái của phiếu mượn hoặc sách.

Ví dụ trạng thái phiếu mượn:

```text
BorrowRecord
    ├── Pending
    ├── Approved
    ├── Borrowed
    ├── Returned
    ├── Overdue
    └── Cancelled
```

Lợi ích:

- Dễ kiểm soát trạng thái hợp lệ.
- Tránh cập nhật sai trạng thái.
- Dễ mở rộng thêm trạng thái mới.

Ví dụ:

```text
Pending → Approved → Borrowed → Returned
Pending → Cancelled
Borrowed → Overdue
Overdue → Returned
```

---

### 15.8 Factory Pattern

Dùng để tạo các đối tượng phức tạp theo quy tắc rõ ràng.

Ví dụ:

```text
BorrowRecordFactory
BookFactory
UserFactory
```

Áp dụng khi:

- Tạo phiếu mượn cần nhiều thông tin.
- Tạo tài khoản cần gán vai trò mặc định.
- Tạo sách cần gán trạng thái ban đầu.

---

### 15.9 Specification Pattern

Dùng để tách các điều kiện nghiệp vụ thành từng rule riêng.

Ví dụ điều kiện mượn sách:

```text
CanBorrowBookSpecification
    ├── StudentIsActive
    ├── BookIsAvailable
    ├── NotExceedBorrowLimit
    ├── HasNoOverdueBook
    └── BookIsBorrowable
```

Lợi ích:

- Rule rõ ràng.
- Dễ thêm/bớt điều kiện.
- Dễ test từng rule riêng biệt.

---

### 15.10 Observer Pattern

Dùng khi một hành động xảy ra và cần kích hoạt nhiều xử lý phụ.

Ví dụ khi mượn sách thành công:

```text
BorrowBookSuccessEvent
        │
        ├── Gửi thông báo cho sinh viên
        ├── Cập nhật thống kê
        ├── Ghi lịch sử hoạt động
        └── Cập nhật trạng thái sách
```

Ví dụ khi sách quá hạn:

```text
BookOverdueEvent
        │
        ├── Gửi thông báo nhắc trả sách
        ├── Đánh dấu phiếu mượn quá hạn
        └── Hiển thị cảnh báo cho thủ thư
```

---

## 16. Gợi ý cấu trúc module

```text
src
 ├── auth
 │   ├── presentation
 │   ├── application
 │   ├── domain
 │   └── infrastructure
 │
 ├── user
 │   ├── presentation
 │   ├── application
 │   ├── domain
 │   └── infrastructure
 │
 ├── book
 │   ├── presentation
 │   ├── application
 │   ├── domain
 │   └── infrastructure
 │
 ├── borrow
 │   ├── presentation
 │   ├── application
 │   ├── domain
 │   └── infrastructure
 │
 ├── location
 │   ├── presentation
 │   ├── application
 │   ├── domain
 │   └── infrastructure
 │
 ├── dashboard
 │   ├── presentation
 │   ├── application
 │   └── infrastructure
 │
 └── shared
     ├── exception
     ├── validation
     ├── response
     ├── security
     └── utils
```

---

## 17. Nguyên tắc thiết kế nên áp dụng

### 17.1 Single Responsibility Principle

Mỗi class/module chỉ nên chịu trách nhiệm cho một nhóm công việc rõ ràng.

Ví dụ:

- `BookService` chỉ xử lý nghiệp vụ sách.
- `BorrowService` chỉ xử lý nghiệp vụ mượn sách.
- `EmailService` chỉ xử lý gửi email.

Không nên để một class xử lý quá nhiều việc.

---

### 17.2 Open/Closed Principle

Hệ thống nên dễ mở rộng nhưng hạn chế sửa code cũ.

Ví dụ:

Sau này thêm tìm kiếm bằng AI thì tạo thêm:

```text
AISearchStrategy
```

Thay vì sửa toàn bộ logic tìm kiếm hiện tại.

---

### 17.3 Dependency Inversion Principle

Các lớp nghiệp vụ không nên phụ thuộc trực tiếp vào database, email, file storage hoặc IoT.

Nên phụ thuộc vào interface.

Ví dụ:

```text
BorrowService
        │
        ▼
BookRepository interface
        │
        ▼
BookRepository implementation
```

Lợi ích:

- Dễ thay đổi công nghệ.
- Dễ mock khi test.
- Dễ mở rộng sang AI/IoT sau này.

---

### 17.4 Separation of Concerns

Tách rõ:

- Xác thực
- Quản lý sách
- Mượn trả
- Vị trí sách
- Báo cáo
- Thông báo
- Tích hợp ngoài

Không nên để các phần này trộn lẫn với nhau.

---

## 18. Chuẩn đặt tên gợi ý

### Use Case

```text
CreateBookUseCase
UpdateBookUseCase
SearchBookUseCase
BorrowBookUseCase
ReturnBookUseCase
ResetPasswordUseCase
```

### Service

```text
BookService
BorrowService
ReturnService
AuthService
UserService
LocationService
```

### Repository

```text
BookRepository
UserRepository
BorrowRecordRepository
BookLocationRepository
```

### DTO

```text
BookDetailResponse
BookSearchResponse
BorrowBookRequest
ReturnBookRequest
LoginRequest
RegisterRequest
```

---

## 19. Định hướng mở rộng

### AI

- Nhận diện bìa sách bằng camera.
- OCR đọc tiêu đề sách.
- Tự động xác nhận mượn/trả.
- Gợi ý sách dựa trên lịch sử mượn.

Cách tích hợp:

```text
AIRecognitionService interface
        │
        ├── OCRBookRecognitionService
        └── ImageMatchingBookRecognitionService
```

---

### IoT

- Đèn LED dẫn đường đến vị trí sách.
- Hiển thị vị trí sách trực quan trên kệ.
- Hỗ trợ tìm sách nhanh trong thư viện.

Cách tích hợp:

```text
BookNavigatorService interface
        │
        ├── ManualLocationNavigator
        └── IoTLEDNavigator
```

---

### Nhiều chi nhánh / nhiều kho

Nếu mở rộng theo mô hình chuỗi thư viện hoặc nhà sách:

```text
Branch
    │
    └── Warehouse
            │
            └── Inventory
```

Các module có thể bổ sung:

- Quản lý chi nhánh
- Quản lý kho
- Quản lý tồn kho
- Nhập kho
- Xuất kho
- Chuyển kho
- Kiểm kê kho

---

## 20. Phạm vi MVP

Các module bắt buộc:

1. Xác thực người dùng
2. Quản lý sách
3. Tìm kiếm sách
4. Quản lý vị trí sách
5. Mượn sách
6. Trả sách
7. Quản lý sinh viên
8. Dashboard thống kê

Các module mở rộng:

1. AI nhận diện sách
2. IoT dẫn đường bằng LED
3. Quản lý nhiều chi nhánh
4. Quản lý nhiều kho
5. Gợi ý sách thông minh

---

## 21. Stack công nghệ chính thức

| Tầng | Công nghệ | Ngôn ngữ / Phiên bản |
| --- | --- | --- |
| Backend | Spring Boot (Maven) | Java / JDK 21 |
| Database | MariaDB | 10.x+ |
| Frontend Web | React + Vite | TypeScript |
| Frontend Mobile | React Native + Expo | TypeScript |

Mỗi source có file cấu hình môi trường riêng (`.env`), **không commit `.env` thật** — chỉ commit `.env.example` làm mẫu (xem mục 28).

> Mọi quy tắc đặt tên và cấu trúc thư mục bên dưới là **bắt buộc**. Khi thêm chức năng mới, **không được tự ý tạo cấu trúc khác** — phải đặt file đúng vào cây thư mục đã định sẵn của từng project.

---

## 22. QUY TẮC BẮT BUỘC (Naming Convention & Cấu trúc)

Đây là các rule **bắt buộc tuân thủ** cho cả người và AI khi sinh code/thêm tính năng. Pull request vi phạm các rule này phải bị từ chối.

### 22.1 Rule chung (áp dụng mọi project)

- **R-G1 — Đặt file đúng cây thư mục:** Mỗi loại file chỉ được nằm trong thư mục đã quy định ở mục 23/24/25. Không tạo thư mục mới ngoài cấu trúc nếu chưa được thống nhất và cập nhật vào tài liệu này.
- **R-G2 — Tổ chức theo feature/module:** Một chức năng mới = một module/feature hoàn chỉnh, không rải logic sang nhiều nơi không liên quan. Tên module dùng **danh từ số ít, không dấu**: `auth`, `book`, `borrow`, `location`, `student`, `dashboard`.
- **R-G3 — Không viết tắt mơ hồ:** Đặt tên đầy đủ, có ý nghĩa. Cho phép viết tắt phổ biến: `id`, `url`, `dto`, `api`, `db`. Cấm: `usr`, `bk`, `brw`, `tmp1`, `data2`.
- **R-G4 — Tên phản ánh đúng vai trò:** Tên class/hàm/file phải nói rõ nó làm gì. Cấm tên chung chung: `Helper`, `Manager`, `Util2`, `Common`, `Process`, `Handle`, `DoSomething`.
- **R-G5 — Một file một trách nhiệm:** Mỗi file export/đặt một thành phần chính. Không gộp nhiều class/component không liên quan vào một file.
- **R-G6 — Hằng số (constant):** Viết `UPPER_SNAKE_CASE` ở cả Java và TS. Ví dụ: `MAX_BORROW_LIMIT`, `DEFAULT_PAGE_SIZE`.
- **R-G7 — Không bỏ dấu tiếng Việt vào code:** Tên file, biến, hàm, class luôn bằng tiếng Anh không dấu.
- **R-G8 — Khi thêm tính năng:** đi đủ chuỗi tầng của project đó (xem mục 23/24/25). Thiếu một tầng phải có lý do ghi rõ trong PR.

### 22.2 Hậu tố (suffix) bắt buộc theo loại thành phần

Mỗi thành phần phải kết thúc bằng đúng hậu tố để biết ngay vai trò:

```text
Backend (Java)            Hậu tố bắt buộc        Ví dụ
─────────────────────────────────────────────────────────────
REST Controller           *Controller            BookController
Use Case                  *UseCase               BorrowBookUseCase
Service (domain/app)      *Service               BorrowService
Service implementation    *ServiceImpl           EmailServiceImpl
Repository interface       *Repository            BookRepository
Repository implementation  *RepositoryImpl        BookRepositoryImpl
JPA Entity                *Entity                BookEntity
Domain model              (không hậu tố)         Book, BorrowRecord
DTO request               *Request               BorrowBookRequest
DTO response              *Response              BookDetailResponse
Mapper                    *Mapper                BookMapper
Exception                 *Exception             BookNotFoundException
Configuration             *Config                SecurityConfig
Specification             *Specification         CanBorrowBookSpecification
Factory                   *Factory               BorrowRecordFactory
Event                     *Event                 BorrowBookSuccessEvent
Strategy                  *Strategy              SearchByTitleStrategy
Enum (status/state)        (danh từ)              BorrowStatus
```

```text
Frontend (Web & Mobile)   Hậu tố/quy ước         Ví dụ
─────────────────────────────────────────────────────────────
Component (web)           PascalCase .tsx        BookCard.tsx
Screen (mobile)           *Screen.tsx            BookDetailScreen.tsx
Page (web route)          *Page.tsx              BookListPage.tsx
Custom hook               use*.ts                useBookSearch.ts
API service               *.api.ts               book.api.ts
Type/Interface file       *.types.ts             book.types.ts
Zustand/store             *.store.ts             auth.store.ts
Util thuần                *.utils.ts             format.utils.ts
Constant                  *.constants.ts         api.constants.ts
Context                   *Context.tsx           AuthContext.tsx
```

### 22.3 Quy ước viết hoa/thường (casing)

| Đối tượng | Quy ước | Ví dụ |
| --- | --- | --- |
| Class / Interface / Enum / Component / Screen (Java & TS) | `PascalCase` | `BookService`, `BookCard` |
| Method / function / biến (Java & TS) | `camelCase` | `borrowBook`, `isAvailable` |
| Hằng số | `UPPER_SNAKE_CASE` | `MAX_BORROW_LIMIT` |
| Java package | `lowercase`, không gạch | `iuh.fit.edu.library.book` |
| File React component | `PascalCase.tsx` | `BookCard.tsx` |
| File hook/util/api/store | `camelCase` hoặc `kebab.feature.ts` | `useBookSearch.ts`, `book.api.ts` |
| Thư mục frontend | `kebab-case` hoặc `camelCase` (nhất quán trong project) | `book-detail/` |
| Biến boolean | tiền tố `is/has/can/should` | `isOverdue`, `canBorrow` |
| Hàm xử lý sự kiện (FE) | tiền tố `handle` / prop `on` | `handleSubmit`, `onPress` |
| REST endpoint | danh từ số nhiều, `kebab-case` | `GET /api/books`, `POST /api/borrow-requests` |
| Bảng DB | `snake_case` số nhiều | `books`, `borrow_records` |
| Cột DB | `snake_case` | `created_at`, `student_id` |

---

## 23. Cây thư mục BACKEND (Spring Boot — bắt buộc)

Tổ chức **package-by-feature** (theo module nghiệp vụ ở mục 16), mỗi module có đủ 4 tầng. Base package: `iuh.fit.edu.library`.

```text
backend/
 ├── pom.xml
 ├── src/
 │   ├── main/
 │   │   ├── java/iuh/fit/edu/library/
 │   │   │   ├── LibraryApplication.java
 │   │   │   │
 │   │   │   ├── auth/                      # module ví dụ — các module khác COPY cấu trúc này
 │   │   │   │   ├── presentation/
 │   │   │   │   │   ├── controller/        # *Controller.java
 │   │   │   │   │   └── dto/
 │   │   │   │   │       ├── request/       # *Request.java
 │   │   │   │   │       └── response/      # *Response.java
 │   │   │   │   ├── application/
 │   │   │   │   │   ├── usecase/           # *UseCase.java
 │   │   │   │   │   ├── service/           # *Service.java
 │   │   │   │   │   └── mapper/            # *Mapper.java
 │   │   │   │   ├── domain/
 │   │   │   │   │   ├── model/             # Book, User (không hậu tố)
 │   │   │   │   │   ├── repository/        # *Repository.java (interface)
 │   │   │   │   │   ├── specification/     # *Specification.java
 │   │   │   │   │   └── exception/         # *Exception.java
 │   │   │   │   └── infrastructure/
 │   │   │   │       ├── persistence/
 │   │   │   │       │   ├── entity/        # *Entity.java
 │   │   │   │       │   └── repository/    # *RepositoryImpl.java
 │   │   │   │       └── external/          # email, file, AI, IoT impl
 │   │   │   │
 │   │   │   ├── user/                      # cùng cấu trúc 4 tầng như auth/
 │   │   │   ├── book/
 │   │   │   ├── borrow/
 │   │   │   ├── location/
 │   │   │   ├── student/
 │   │   │   ├── dashboard/
 │   │   │   │
 │   │   │   └── shared/                    # dùng chung mọi module
 │   │   │       ├── config/                # *Config.java
 │   │   │       ├── exception/             # GlobalExceptionHandler, base exception
 │   │   │       ├── response/              # ApiResponse, PageResponse
 │   │   │       ├── validation/
 │   │   │       ├── security/
 │   │   │       └── util/
 │   │   └── resources/
 │   │       ├── application.yml
 │   │       └── db/migration/              # Flyway: V1__init.sql
 │   └── test/
 │       └── java/iuh/fit/edu/library/      # gương cấu trúc main, *Test.java
```

**Rule thêm module/chức năng backend:**
1. Tạo package mới ngang hàng dưới `iuh.fit.edu.library.<module>` với đủ `presentation / application / domain / infrastructure`.
2. Controller → gọi `*UseCase` → gọi `*Service` → gọi `*Repository` (interface). **Cấm** Controller gọi thẳng `*RepositoryImpl` hay `*Entity`.
3. Domain model **không** phụ thuộc Spring/JPA. `*Entity` chỉ nằm ở `infrastructure/persistence/entity`.
4. Chuyển đổi dữ liệu qua `*Mapper`, không map thủ công trong controller/service.

---

## 24. Cây thư mục FRONTEND-WEB (React + Vite — bắt buộc)

Tổ chức **feature-based**: mỗi feature là một thư mục trong `src/features/`.

```text
frontend-web/
 ├── index.html
 ├── package.json
 ├── vite.config.ts
 ├── tsconfig.json
 ├── .env                                   # VITE_API_URL=...
 └── src/
     ├── main.tsx
     ├── App.tsx
     │
     ├── app/                               # cấu hình toàn cục
     │   ├── router.tsx                     # khai báo route
     │   ├── providers.tsx                  # QueryClient, Auth, Theme...
     │   └── store.ts
     │
     ├── features/                          # ❗ MỖI CHỨC NĂNG MỚI THÊM Ở ĐÂY
     │   ├── auth/                          # feature ví dụ — các feature khác COPY cấu trúc
     │   │   ├── components/                # BookCard.tsx (PascalCase)
     │   │   ├── pages/                     # LoginPage.tsx (*Page.tsx)
     │   │   ├── hooks/                     # useLogin.ts (use*.ts)
     │   │   ├── api/                       # auth.api.ts (*.api.ts)
     │   │   ├── store/                     # auth.store.ts (*.store.ts)
     │   │   └── types/                     # auth.types.ts (*.types.ts)
     │   ├── book/
     │   ├── borrow/
     │   ├── location/
     │   ├── student/
     │   └── dashboard/
     │
     ├── components/                        # UI dùng chung (Button, Modal, Table)
     ├── layouts/                           # MainLayout.tsx, AuthLayout.tsx
     ├── hooks/                             # hook dùng chung
     ├── lib/                               # axios instance, query client
     ├── constants/                         # *.constants.ts
     ├── types/                             # type toàn cục
     ├── utils/                             # *.utils.ts
     └── assets/                            # ảnh, icon, font
```

**Rule thêm chức năng frontend-web:**
1. Tạo thư mục mới trong `src/features/<feature>/` với các thư mục con `components / pages / hooks / api / store / types` (chỉ tạo thư mục con thực sự cần).
2. Gọi API qua file `*.api.ts` + hook `use*`; **cấm** gọi `axios`/`fetch` trực tiếp trong component.
3. UI tái sử dụng nhiều feature → đưa lên `src/components/`. UI riêng feature → để trong `features/<feature>/components/`.
4. Không import chéo logic giữa các feature; phần dùng chung phải nằm ở `components/`, `hooks/`, `lib/`, `utils/`.

---

## 25. Cây thư mục FRONTEND-MOBILE (React Native + Expo — bắt buộc)

Cùng triết lý feature-based như web, nhưng dùng `screens/` thay cho `pages/`.

```text
frontend-mobile/
 ├── app.json                              # cấu hình Expo
 ├── package.json
 ├── tsconfig.json
 ├── App.tsx
 └── src/
     ├── navigation/                        # React Navigation
     │   ├── RootNavigator.tsx
     │   ├── AuthNavigator.tsx
     │   └── AppNavigator.tsx
     │
     ├── features/                          # ❗ MỖI CHỨC NĂNG MỚI THÊM Ở ĐÂY
     │   ├── auth/                          # feature ví dụ — các feature khác COPY cấu trúc
     │   │   ├── components/                # BookCard.tsx (PascalCase)
     │   │   ├── screens/                   # LoginScreen.tsx (*Screen.tsx)
     │   │   ├── hooks/                     # useLogin.ts (use*.ts)
     │   │   ├── api/                       # auth.api.ts (*.api.ts)
     │   │   ├── store/                     # auth.store.ts (*.store.ts)
     │   │   └── types/                     # auth.types.ts (*.types.ts)
     │   ├── book/
     │   ├── borrow/
     │   ├── location/
     │   ├── student/
     │   └── dashboard/
     │
     ├── components/                        # UI dùng chung (AppButton, AppText)
     ├── hooks/                             # hook dùng chung
     ├── lib/                               # axios instance, secure storage
     ├── constants/                         # colors.ts, api.constants.ts
     ├── theme/                             # spacing, typography, colors
     ├── types/                             # type toàn cục
     ├── utils/                             # *.utils.ts
     └── assets/                            # ảnh, icon, font
```

**Rule thêm chức năng frontend-mobile:**
1. Tạo thư mục `src/features/<feature>/` với cấu trúc giống web nhưng dùng `screens/` (file `*Screen.tsx`) thay cho `pages/`.
2. Mọi màn hình mới phải đăng ký route trong `src/navigation/`.
3. Gọi API qua `*.api.ts` + hook `use*`; **cấm** gọi `axios`/`fetch` trực tiếp trong screen/component.
4. Giữ tên feature **đồng bộ** với backend và web (`auth`, `book`, `borrow`, `location`, `student`, `dashboard`) để dễ đối chiếu cross-platform.

---

## 26. Checklist review khi thêm chức năng mới

Trước khi merge một tính năng mới, kiểm tra đủ các mục sau:

- [ ] File đặt **đúng** thư mục theo mục 23/24/25, không tạo thư mục lạ ngoài cấu trúc.
- [ ] Tên class/file/hàm/biến đúng **casing** (mục 22.3) và **hậu tố** (mục 22.2).
- [ ] Không có tên mơ hồ (`Helper`, `Manager`, `data2`...) và không viết tắt khó hiểu.
- [ ] Backend đi đủ chuỗi `Controller → UseCase → Service → Repository`; không gọi tắt sang Entity/Impl.
- [ ] Frontend gọi API qua `*.api.ts` + `use*`, không gọi `axios/fetch` thẳng trong component/screen.
- [ ] Tên feature **đồng bộ** giữa backend / web / mobile.
- [ ] Endpoint, bảng DB, cột DB đặt đúng quy ước (mục 22.3).
- [ ] Logic dùng chung được đặt ở `shared/` (BE) hoặc `components/ · hooks/ · lib/ · utils/` (FE), không copy-paste giữa các module/feature.
- [ ] UI dùng đúng **màu chủ đạo và token màu** ở mục 27, không hard-code mã màu rời rạc.

---

## 27. Hệ màu — Màu chủ đạo XANH DA TRỜI (bắt buộc)

Toàn bộ giao diện web và mobile dùng chung một bảng màu. **Màu chủ đạo (primary) là xanh da trời.** Không được hard-code mã hex rải rác trong component — luôn dùng token màu khai báo ở `theme/`.

### 27.1 Bảng màu chính (palette)

| Token | Hex | Dùng cho |
| --- | --- | --- |
| `primary` | `#0EA5E9` | Màu chủ đạo (xanh da trời) — nút chính, link, highlight, header |
| `primaryDark` | `#0284C7` | Trạng thái hover/nhấn của nút primary |
| `primaryLight` | `#7DD3FC` | Nền nhạt, badge, viền focus |
| `primarySurface` | `#E0F2FE` | Nền vùng nhấn nhẹ, banner, chip |
| `secondary` | `#0F172A` | Văn bản đậm, tiêu đề |
| `accent` | `#38BDF8` | Điểm nhấn phụ, icon |

### 27.2 Màu trạng thái (semantic) & trung tính (neutral)

| Token | Hex | Ý nghĩa |
| --- | --- | --- |
| `success` | `#22C55E` | Thành công (mượn/trả OK, còn sách) |
| `warning` | `#F59E0B` | Cảnh báo (sắp đến hạn) |
| `danger` | `#EF4444` | Lỗi / quá hạn / hết sách |
| `info` | `#0EA5E9` | Thông tin (trùng primary) |
| `textPrimary` | `#0F172A` | Chữ chính |
| `textSecondary` | `#64748B` | Chữ phụ, mô tả |
| `border` | `#E2E8F0` | Viền, đường kẻ |
| `background` | `#F8FAFC` | Nền trang |
| `surface` | `#FFFFFF` | Nền card/khối |

> Gợi ý map nghiệp vụ: trạng thái phiếu mượn dùng `Pending → warning`, `Approved/Borrowed → primary`, `Returned → success`, `Overdue → danger`, `Cancelled → textSecondary`.

### 27.3 Nơi khai báo trong cấu trúc

- **Frontend-web (React + Vite):** đặt token tại `src/theme/colors.ts`; nếu dùng Tailwind thì cấu hình trong `tailwind.config.ts` (`theme.extend.colors.primary = '#0EA5E9'`). Component dùng biến/`className`, không ghi hex trực tiếp.
- **Frontend-mobile (React Native + Expo):** đặt token tại `src/theme/colors.ts`, dùng qua `theme` (đã có thư mục `theme/` ở mục 25).

```ts
// src/theme/colors.ts  (dùng chung cho web & mobile, copy đồng bộ)
export const colors = {
  primary: '#0EA5E9',
  primaryDark: '#0284C7',
  primaryLight: '#7DD3FC',
  primarySurface: '#E0F2FE',
  secondary: '#0F172A',
  accent: '#38BDF8',
  success: '#22C55E',
  warning: '#F59E0B',
  danger: '#EF4444',
  info: '#0EA5E9',
  textPrimary: '#0F172A',
  textSecondary: '#64748B',
  border: '#E2E8F0',
  background: '#F8FAFC',
  surface: '#FFFFFF',
} as const;
```

### 27.4 Rule màu sắc

- **R-C1:** Mọi màu phải lấy từ token `colors` — **cấm** viết mã hex trực tiếp trong component/screen.
- **R-C2:** Nút hành động chính (Đăng nhập, Mượn sách, Lưu...) luôn dùng `primary`; hover/nhấn dùng `primaryDark`.
- **R-C3:** Giữ **một bảng màu duy nhất** cho web và mobile — sửa thì sửa đồng bộ cả hai `theme/colors.ts`.
- **R-C4:** Chữ trên nền `primary` phải đủ tương phản (dùng trắng `#FFFFFF`); đảm bảo đạt chuẩn tối thiểu WCAG AA.

---

## 28. Cấu hình môi trường (.env) & Database

Mỗi source có một file `.env` riêng đặt ở thư mục gốc của source đó. **Tuyệt đối không commit `.env` thật** (chứa secret) — chỉ commit `.env.example` làm mẫu. Tất cả `.env` đã được liệt kê trong `.gitignore`.

### 28.1 Database — MariaDB

- Hệ quản trị CSDL chính: **MariaDB** (cổng mặc định `3306`).
- Driver: `org.mariadb.jdbc:mariadb-java-client`; dialect Hibernate: `org.hibernate.dialect.MariaDBDialect`.
- Tên DB gợi ý: `library_db`. Bảng `snake_case` số nhiều, cột `snake_case` (xem mục 22.3).
- Migration đặt ở `src/main/resources/db/migration` (Flyway: `V1__init.sql`).

### 28.2 Backend — `backend/.env`

Spring Boot đọc các biến này qua `application.yml` dạng `${TÊN_BIẾN}` (dùng spring-dotenv hoặc nạp qua môi trường khi chạy).

```env
SERVER_PORT=8080
DB_HOST=localhost
DB_PORT=3306
DB_NAME=library_db
DB_USERNAME=root
DB_PASSWORD=change_me
JWT_SECRET=change_me_to_a_long_random_secret
JWT_EXPIRATION=86400000
MAIL_HOST=smtp.gmail.com
MAIL_PORT=587
MAIL_USERNAME=
MAIL_PASSWORD=
```

`application.yml` tham chiếu:

```yaml
spring:
  datasource:
    url: jdbc:mariadb://${DB_HOST}:${DB_PORT}/${DB_NAME}
    username: ${DB_USERNAME}
    password: ${DB_PASSWORD}
    driver-class-name: org.mariadb.jdbc.Driver
  jpa:
    hibernate:
      ddl-auto: validate
    properties:
      hibernate:
        dialect: org.hibernate.dialect.MariaDBDialect
server:
  port: ${SERVER_PORT}
```

### 28.3 Frontend Web — `frontend-web/.env`

Vite chỉ expose biến có tiền tố `VITE_`. Truy cập qua `import.meta.env.VITE_API_URL`.

```env
VITE_API_URL=http://localhost:8080/api
VITE_APP_NAME=Smart Library Navigator
```

### 28.4 Frontend Mobile — `frontend-mobile/.env`

Expo chỉ expose biến có tiền tố `EXPO_PUBLIC_`. Truy cập qua `process.env.EXPO_PUBLIC_API_URL`.

```env
EXPO_PUBLIC_API_URL=http://localhost:8080/api
EXPO_PUBLIC_APP_NAME=Smart Library Navigator
```

### 28.5 Rule về .env

- **R-E1:** Không commit `.env` thật; luôn cập nhật `.env.example` khi thêm biến mới.
- **R-E2:** Không hard-code URL/secret trong code — đọc từ biến môi trường.
- **R-E3:** Biến môi trường viết `UPPER_SNAKE_CASE`; frontend tuân thủ tiền tố `VITE_` (web) / `EXPO_PUBLIC_` (mobile).

---

## 29. Realtime — WebSocket (STOMP) — bắt buộc

Toàn hệ thống hoạt động theo thời gian thực: mọi thay đổi state (mượn/trả/duyệt, sách, sinh viên, thống kê...) phải tự đẩy tới client mà không cần reload.

### 29.1 Công nghệ & endpoint

- Giao thức: **STOMP over WebSocket**, fallback **SockJS**.
- Backend: `spring-boot-starter-websocket`. Endpoint: `ws://<host>/ws` (SockJS `http(s)://<host>/ws`).
- Broker đơn giản trong bộ nhớ: prefix broadcast `/topic`, prefix gửi từ client `/app`, prefix user-riêng `/user`.
- Frontend: thư viện `@stomp/stompjs` (+ `sockjs-client` cho web). Đọc URL từ `VITE_WS_URL` (web) / `EXPO_PUBLIC_WS_URL` (mobile).
- Xác thực: client gửi `Authorization: Bearer <JWT>` trong header CONNECT; backend dùng `ChannelInterceptor` xác thực JWT (tái dùng `shared/security/JwtTokenProvider`). Kết nối không hợp lệ bị từ chối.

### 29.2 Cấu trúc backend

- Hạ tầng dùng chung đặt ở `shared/realtime`:
  - `WebSocketConfig` (`@EnableWebSocketMessageBroker`) — khai báo endpoint `/ws`, broker `/topic`, `/app`, `/user`.
  - `StompAuthChannelInterceptor` — xác thực JWT khi CONNECT.
  - `RealtimeMessage<T>` — envelope chuẩn `{ type, entity, action, payload, timestamp }` (action ∈ CREATED/UPDATED/DELETED/STATUS_CHANGED).
  - `RealtimePublisher` — bọc `SimpMessagingTemplate`: `broadcast(topic, message)` và `sendToUser(userId, message)`.
- Mỗi module **không** gọi thẳng `SimpMessagingTemplate`; thay vào đó publish Spring event của module rồi một `*RealtimeListener` (`@EventListener`, trong `infrastructure/realtime` của module) gọi `RealtimePublisher`. Tái dùng các event sẵn có (`BorrowBookSuccessEvent`, `BookOverdueEvent`).

### 29.3 Quy ước topic

```text
/topic/books                      # sách thêm/sửa/xóa/đổi số lượng khả dụng
/topic/borrow-requests            # yêu cầu mượn mới / đổi trạng thái (cho thủ thư)
/topic/borrow-records             # phiếu mượn: mượn/trả/gia hạn/quá hạn
/topic/book-locations             # vị trí sách
/topic/students                   # sinh viên thêm/sửa/khóa/mở khóa
/topic/dashboard                  # số liệu thống kê thay đổi
/user/queue/notifications         # thông báo riêng cho 1 user (duyệt mượn, nhắc quá hạn)
```

### 29.4 Cấu trúc frontend (web & mobile)

- Hạ tầng dùng chung ở `lib/realtime.ts`: tạo STOMP client, tự kết nối lại, gắn JWT vào header CONNECT, hàm `subscribe(topic, handler)`.
- `RealtimeProvider` (web: trong `app/providers.tsx`; mobile: bọc ở `App.tsx`) mở 1 kết nối duy nhất cho toàn app khi đã đăng nhập, đóng khi đăng xuất.
- Mỗi feature có hook `use<Feature>Realtime()` đặt trong `features/<feature>/hooks/`: subscribe topic tương ứng và **invalidate React Query** (`queryClient.invalidateQueries`) để tự refetch — không tự ý patch cache thủ công trừ khi cần.
- Kênh `/user/queue/notifications` xử lý ở 1 nơi dùng chung (vd `features/notification` hoặc trong provider) để hiện toast/badge.

### 29.5 Rule realtime

- **R-W1:** Không poll/`setInterval` để cập nhật dữ liệu — dùng WebSocket + invalidate query.
- **R-W2:** Backend chỉ phát realtime qua `RealtimePublisher` (không inject `SimpMessagingTemplate` rải rác trong service/controller).
- **R-W3:** Mỗi mutation làm đổi state phải phát đúng topic ở mục 29.3; payload tối thiểu (id + action), client tự refetch chi tiết.
- **R-W4:** Mọi message bọc trong `RealtimeMessage`; `action` dùng enum chuẩn; không gửi entity/Entity JPA trực tiếp.
- **R-W5:** URL WS đọc từ env (`VITE_WS_URL` / `EXPO_PUBLIC_WS_URL`), không hard-code.

---

## 30. Upload ảnh — AWS S3 presigned URL — bắt buộc

Ảnh (bìa sách...) **không upload qua backend**. Client xin **presigned PUT URL** rồi tải thẳng lên S3; backend chỉ ký URL và không nhận byte ảnh.

### 30.1 Luồng

```text
Client -> POST /api/uploads/presign { fileName, contentType }
Backend -> { uploadUrl (PUT, hết hạn ngắn), fileKey, publicUrl }
Client -> PUT <uploadUrl> (body = file, header Content-Type khớp)  // gọi thẳng S3, KHÔNG qua axios baseURL
Client -> lưu publicUrl vào trường ảnh (vd Book.coverImageUrl) khi tạo/sửa
```

### 30.2 Backend

- Module `upload` (`iuh.fit.edu.library.upload`) đủ 4 tầng. Endpoint: `POST /api/uploads/presign` (yêu cầu đăng nhập; bìa sách do LIBRARIAN/ADMIN).
- Port domain `FileStoragePort` (presign), adapter `infrastructure/external/S3FileStorageAdapter` dùng AWS SDK v2 `S3Presigner`. Cấu hình `*Config` đọc env.
- Sinh key duy nhất, vd `covers/{uuid}-{fileName}`; `publicUrl` = `AWS_S3_PUBLIC_BASE_URL` (nếu có) hoặc `https://<bucket>.s3.<region>.amazonaws.com/<key>`.
- Env: `AWS_REGION`, `AWS_S3_BUCKET`, `AWS_ACCESS_KEY_ID`, `AWS_SECRET_ACCESS_KEY`, `AWS_S3_PRESIGN_EXPIRATION`, `AWS_S3_PUBLIC_BASE_URL`. Map qua `application.yml` (`app.s3.*`). KHÔNG hard-code/secret trong code.

### 30.3 Frontend

- `*.api.ts` gọi `POST /uploads/presign`. Bước PUT lên `uploadUrl` dùng `fetch`/axios **độc lập** (KHÔNG dùng instance có baseURL `/api`, vì uploadUrl là URL S3 tuyệt đối).
- Hook/util dùng chung `useImageUpload` (web) trả `publicUrl`; tích hợp vào form có ảnh (BookForm: chọn file → upload → set `coverImageUrl`).
- CORS bucket S3 phải cho phép PUT từ origin web.

### 30.4 Đọc ảnh (bucket private → presigned GET)

- Lưu **object key** (vd `covers/uuid-file.jpg`) vào `coverImageUrl` (FE upload set = `fileKey`, KHÔNG phải URL công khai).
- Khi trả response sách, backend **ký GET tạm thời** (presigned GET) cho key → `coverImageUrl` trong API là URL đọc được tạm thời. Nếu giá trị đã là URL tuyệt đối (`http/https`) thì giữ nguyên (tương thích ảnh ngoài/cũ).
- FE (web + mobile) render thẳng `coverImageUrl` → đọc ảnh từ S3, chạy cả khi bucket **private**, KHÔNG cần FE gọi thêm.
- Port `FileStoragePort.presignDownloadUrl(key)`; book mapper dùng port này (qua resolver dùng chung) để dựng cover URL cho cả list lẫn detail.

### 30.5 Rule

- **R-S1:** Ảnh upload trực tiếp lên S3 qua presigned URL; backend KHÔNG proxy byte ảnh.
- **R-S2:** Bước PUT lên S3 KHÔNG đi qua axios instance baseURL `/api`.
- **R-S3:** Cấu hình S3 đọc từ env; presigned URL hết hạn ngắn.
- **R-S4:** Đọc ảnh qua presigned GET do backend ký (lưu key, không phụ thuộc bucket public). FE chỉ render `coverImageUrl` trả về; không tự ghép URL S3.
