# Hướng dẫn đóng góp — Smart Library Navigator

Tài liệu này là **quy ước bắt buộc** cho mọi người đóng góp (và cho AI sinh code). Tài liệu thiết kế chi tiết nằm ở `Claude (1).md` (mục 21–27); khi có mâu thuẫn, ưu tiên tài liệu đó.

> Pull Request vi phạm các quy tắc dưới đây sẽ bị từ chối.

---

## 1. Stack công nghệ

| Tầng | Công nghệ | Phiên bản |
| --- | --- | --- |
| Backend | Spring Boot + **Maven** | **Java / JDK 21** |
| Database | **MariaDB** | 10.x+ (cổng 3306) |
| Frontend Web | React + Vite | TypeScript |
| Frontend Mobile | React Native + Expo | TypeScript |

Base package backend: `iuh.fit.edu.library`. DB mặc định: `library_db` (driver `org.mariadb.jdbc.Driver`, dialect `MariaDBDialect`).

Tên module/feature dùng chung cho cả 3 project (danh từ số ít, không dấu):
`auth`, `user`, `book`, `borrow`, `location`, `student`, `dashboard`.

---

## 2. Quy tắc đặt tên (Naming convention)

### 2.1 Casing

| Đối tượng | Quy ước | Ví dụ |
| --- | --- | --- |
| Class / Interface / Enum / Component / Screen | `PascalCase` | `BookService`, `BookCard` |
| Method / function / biến | `camelCase` | `borrowBook`, `isAvailable` |
| Hằng số | `UPPER_SNAKE_CASE` | `MAX_BORROW_LIMIT` |
| Java package | `lowercase` không gạch | `iuh.fit.edu.library.book` |
| File React component | `PascalCase.tsx` | `BookCard.tsx` |
| Hook / util / api / store (FE) | `useX.ts` / `x.utils.ts` / `x.api.ts` / `x.store.ts` | `useBookSearch.ts` |
| Biến boolean | tiền tố `is/has/can/should` | `isOverdue`, `canBorrow` |
| Hàm sự kiện FE | tiền tố `handle` / prop `on` | `handleSubmit`, `onPress` |
| REST endpoint | danh từ số nhiều, kebab-case | `GET /api/books` |
| Bảng / cột DB | `snake_case` (bảng số nhiều) | `borrow_records`, `created_at` |

### 2.2 Hậu tố bắt buộc

**Backend (Java):** `*Controller`, `*UseCase`, `*Service`, `*ServiceImpl`, `*Repository`, `*RepositoryImpl`, `*Entity`, `*Request`, `*Response`, `*Mapper`, `*Exception`, `*Config`, `*Specification`, `*Factory`, `*Event`, `*Strategy`, `*Test`. Domain model **không** hậu tố (`Book`, `BorrowRecord`).

**Frontend:** Component `PascalCase.tsx`, Screen `*Screen.tsx`, Page `*Page.tsx`, Hook `use*.ts`, API `*.api.ts`, Types `*.types.ts`, Store `*.store.ts`, Util `*.utils.ts`, Constant `*.constants.ts`, Context `*Context.tsx`.

### 2.3 Cấm

- Tên mơ hồ: `Helper`, `Manager`, `Util2`, `Common`, `Process`, `Handle`, `DoSomething`.
- Viết tắt khó hiểu: `usr`, `bk`, `brw`, `tmp1`, `data2`. (Chỉ cho phép `id`, `url`, `dto`, `api`, `db`.)
- Dấu tiếng Việt trong tên file/biến/hàm/class.

---

## 3. Cấu trúc thư mục bắt buộc

> Đặt file **đúng** thư mục đã định. Không tạo thư mục mới ngoài cấu trúc nếu chưa thống nhất và cập nhật vào `Claude (1).md`.

### 3.1 Backend (Spring Boot, package-by-feature)

```text
iuh.fit.edu.library.<module>/
 ├── presentation/
 │   ├── controller/        # *Controller
 │   └── dto/{request,response}/   # *Request / *Response
 ├── application/
 │   ├── usecase/           # *UseCase
 │   ├── service/           # *Service
 │   └── mapper/            # *Mapper
 ├── domain/
 │   ├── model/             # Book, BorrowRecord (không hậu tố)
 │   ├── repository/        # *Repository (interface)
 │   ├── specification/     # *Specification
 │   └── exception/         # *Exception
 └── infrastructure/
     ├── persistence/{entity,repository}/   # *Entity / *RepositoryImpl
     └── external/          # email, file, AI, IoT
shared/ : config, exception, response, validation, security, util
```

Luồng bắt buộc: `Controller → UseCase → Service → Repository(interface)`.
- Controller **không** gọi thẳng `*RepositoryImpl`/`*Entity`.
- Domain model **không** phụ thuộc Spring/JPA. `*Entity` chỉ ở `infrastructure/persistence/entity`.
- Chuyển đổi dữ liệu qua `*Mapper`.

### 3.2 Frontend Web (React + Vite)

```text
src/
 ├── app/            # router, providers, store
 ├── features/<feature>/{components,pages,hooks,api,store,types}/   # ❗ chức năng mới ở đây
 ├── components/     # UI dùng chung
 ├── layouts/  hooks/  lib/  constants/  types/  utils/  assets/
 └── theme/colors.ts # token màu
```

### 3.3 Frontend Mobile (React Native + Expo)

```text
src/
 ├── navigation/     # RootNavigator, AuthNavigator, AppNavigator
 ├── features/<feature>/{components,screens,hooks,api,store,types}/  # ❗ dùng screens/
 ├── components/  hooks/  lib/  constants/  theme/  types/  utils/  assets/
 └── theme/colors.ts
```

Frontend (web & mobile): gọi API qua `*.api.ts` + hook `use*`. **Cấm** gọi `axios`/`fetch` trực tiếp trong component/screen. Không import chéo logic giữa các feature.

---

## 4. Màu sắc — Màu chủ đạo XANH DA TRỜI

Token khai báo tại `src/theme/colors.ts` (đồng bộ web & mobile). **Cấm** hard-code hex trong component/screen.

| Token | Hex | Dùng cho |
| --- | --- | --- |
| `primary` | `#0EA5E9` | Màu chủ đạo — nút chính, link, header |
| `primaryDark` | `#0284C7` | Hover/nhấn nút primary |
| `primaryLight` | `#7DD3FC` | Nền nhạt, viền focus |
| `primarySurface` | `#E0F2FE` | Nền nhấn nhẹ, chip |
| `success / warning / danger / info` | `#22C55E` / `#F59E0B` / `#EF4444` / `#0EA5E9` | Trạng thái |
| `textPrimary / textSecondary` | `#0F172A` / `#64748B` | Chữ |
| `border / background / surface` | `#E2E8F0` / `#F8FAFC` / `#FFFFFF` | Nền & viền |

- Nút hành động chính dùng `primary`, hover dùng `primaryDark`. Chữ trên nền primary dùng `#FFFFFF` (đạt WCAG AA).
- Trạng thái phiếu mượn: Pending→`warning`, Approved/Borrowed→`primary`, Returned→`success`, Overdue→`danger`, Cancelled→`textSecondary`.

---

## 5. Biến môi trường (.env)

Mỗi source có `.env` riêng ở thư mục gốc. **Không commit `.env` thật** — chỉ commit `.env.example` (đã cấu hình trong `.gitignore`). Không hard-code URL/secret/DB credential trong code.

| Source | File | Tiền tố | Cách đọc |
| --- | --- | --- | --- |
| Backend | `backend/.env` | (không) | `application.yml` dùng `${DB_HOST}`, `${JWT_SECRET}`... |
| Web | `frontend-web/.env` | `VITE_` | `import.meta.env.VITE_API_URL` |
| Mobile | `frontend-mobile/.env` | `EXPO_PUBLIC_` | `process.env.EXPO_PUBLIC_API_URL` |

Biến chính của backend: `SERVER_PORT`, `DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USERNAME`, `DB_PASSWORD`, `JWT_SECRET`, `JWT_EXPIRATION`, `MAIL_*`.
Khi thêm biến mới, **luôn cập nhật `.env.example`** tương ứng. Tên biến viết `UPPER_SNAKE_CASE`.

Cấu hình datasource MariaDB (`application.yml`):

```yaml
spring:
  datasource:
    url: jdbc:mariadb://${DB_HOST}:${DB_PORT}/${DB_NAME}
    username: ${DB_USERNAME}
    password: ${DB_PASSWORD}
    driver-class-name: org.mariadb.jdbc.Driver
  jpa:
    properties:
      hibernate:
        dialect: org.hibernate.dialect.MariaDBDialect
```

---

## 6. Quy trình & Checklist trước khi mở PR

1. Nhánh: `feature/<module>-<mô-tả-ngắn>` hoặc `fix/<mô-tả>` (kebab-case).
2. Commit ngắn gọn, thì hiện tại: `add borrow book use case`, `fix overdue status mapping`.
3. Trước khi mở PR, đảm bảo:

- [ ] File đặt đúng cây thư mục (mục 3), không tạo thư mục lạ.
- [ ] Tên đúng casing (2.1) và hậu tố (2.2); không có tên mơ hồ/viết tắt khó hiểu.
- [ ] Backend đi đủ chuỗi `Controller → UseCase → Service → Repository`; không gọi tắt Entity/Impl.
- [ ] Frontend gọi API qua `*.api.ts` + `use*`, không `axios/fetch` thẳng trong component/screen.
- [ ] Tên feature đồng bộ backend / web / mobile.
- [ ] Endpoint, bảng DB, cột DB đúng quy ước.
- [ ] UI dùng token màu ở mục 4, không hard-code hex.
- [ ] Logic dùng chung đặt ở `shared/` (BE) hoặc `components/ · hooks/ · lib/ · utils/` (FE).

---

## 7. Lệnh thường dùng

```bash
# Database (MariaDB) — tạo DB lần đầu
mysql -u root -p -e "CREATE DATABASE IF NOT EXISTS library_db CHARACTER SET utf8mb4;"

# Backend (Maven, JDK 21)
mvn clean install          # build
mvn spring-boot:run        # chạy
mvn test                   # test

# Frontend Web (Vite)
npm install
npm run dev
npm run build

# Frontend Mobile (Expo)
npm install
npx expo start
```
