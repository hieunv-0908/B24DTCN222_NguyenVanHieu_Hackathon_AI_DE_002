# Bai1

# Báo cáo quá trình sử dụng AI để cải thiện mã nguồn `ClinicBillingService`

---

# 1. Mục tiêu

Mục tiêu của quá trình sử dụng AI là cải tiến đoạn mã `ClinicBillingService` đang vi phạm nguyên tắc **Open/Closed Principle (OCP)** và nhiều nguyên tắc trong **SOLID**, đồng thời đánh giá hiệu quả của việc:

- Cải thiện Prompt qua nhiều vòng.
- Sử dụng AI Agent trong IDE để hoàn thiện mã nguồn.
- Quan sát khả năng tự động phát hiện và sửa lỗi của AI Agent.

---

# 2. Quy trình sử dụng AI

Toàn bộ quá trình được thực hiện qua **3 giai đoạn**.

---

# Giai đoạn 1 - Sử dụng Prompt cơ bản

## Prompt ban đầu

> Đoạn mã này tính phí khám bệnh đã vi phạm nguyên tắc Open Closed Principle. Mỗi lần cần thêm phương thức thanh toán hoặc loại bảo hiểm mới đều phải sửa vào code. Lựa chọn vai trò phù hợp với 10 năm kinh nghiệm tối ưu lại mã nguồn này đảm bảo việc thêm bảo hiểm mới, phương thức thanh toán mới hoặc hình thức thông báo sẽ không cần phải chạm tay vào mã nguồn hay sửa hàm tính toán cốt lõi nữa. Hãy làm từng bước đồng thời comment bằng tiếng Việt vào code giải thích các điểm chức năng lớn, đồng thời đưa ra luồng hoạt động của code mới sau khi tối ưu.

---

## Mục tiêu của Prompt

Prompt đầu tiên tập trung vào các yêu cầu chính:

- Chỉ ra vi phạm OCP.
- Yêu cầu AI refactor mã nguồn.
- Không phải sửa mã nguồn khi mở rộng.
- Có comment tiếng Việt.
- Có giải thích luồng hoạt động.

---

## Đánh giá

### Ưu điểm

- Xác định đúng vấn đề cần giải quyết.
- Có mục tiêu rõ ràng.
- AI hiểu được hướng refactor mong muốn.

### Hạn chế

- Chưa quy định rõ vai trò AI.
- Chưa giới hạn công nghệ.
- Chưa yêu cầu kiến trúc.
- Chưa quy định cấu trúc đầu ra.
- Chưa yêu cầu Design Pattern.
- Chưa yêu cầu đầy đủ nguyên tắc SOLID.

---

# Giai đoạn 2 - Tối ưu Prompt bằng AI

Prompt ban đầu tiếp tục được đưa vào AI để tối ưu thành một Prompt chuyên nghiệp bằng tiếng Anh.

---

## Những cải tiến chính

### 1. Xác định vai trò AI

Prompt được nâng cấp từ:

```
Senior Developer
```

thành

```
Principal Java Software Architect
15+ Years Enterprise Healthcare Experience
```

Việc này giúp AI trả lời ở mức **kiến trúc hệ thống** thay vì chỉ refactor code.

---

### 2. Bổ sung đầy đủ bối cảnh

Prompt mô tả rõ:

- Vai trò của `ClinicBillingService`
- Mục tiêu của hệ thống
- Khả năng mở rộng trong tương lai
- Những khó khăn khi bảo trì

=> AI có thêm ngữ cảnh để thiết kế đúng kiến trúc.

---

### 3. Chỉ rõ các vấn đề cần xử lý

Prompt liệt kê đầy đủ:

- OCP Violation
- SRP Violation
- DIP Violation
- Hard-coded Logic
- Tight Coupling
- Maintainability
- Scalability
- Testability

AI không còn chỉ tập trung vào OCP.

---

### 4. Đưa ra Objective rõ ràng

Ví dụ:

- Core Billing Service không được sửa khi mở rộng.
- Chỉ được thêm class mới.
- Tuân thủ SOLID.
- Clean Architecture.

=> AI sinh đúng kiến trúc mong muốn.

---

### 5. Quy định công nghệ

Prompt yêu cầu sử dụng:

- Java 17
- Pure Java
- Constructor Injection
- Interface
- Composition
- Immutable Object

Đồng thời **không cho phép**:

- switch-case
- if-else dài
- static business method
- magic string
- God Object

---

### 6. Chỉ định Design Pattern

Prompt yêu cầu AI lựa chọn và giải thích lý do sử dụng các Design Pattern phù hợp:

- Strategy Pattern
- Factory Pattern
- Dependency Injection
- Composite Pattern
- Chain of Responsibility
- Builder Pattern
- Template Method

---

### 7. Quy định cấu trúc đầu ra

AI phải sinh đầy đủ:

- Existing Code Analysis
- Refactored Architecture
- Package Structure
- UML Diagram
- Java Source Code
- Runtime Flow
- Comparison Table
- Future Extension
- Best Practices

Nhờ vậy kết quả trở thành một **tài liệu kiến trúc hoàn chỉnh** thay vì chỉ là đoạn mã nguồn.

---

# Giai đoạn 3 - Sử dụng AI Agent trong IDE

Prompt tối ưu tiếp tục được đưa vào AI Agent tích hợp trong IDE.

Khác với Chat AI thông thường, AI Agent có khả năng:

- Đọc toàn bộ project.
- Tạo nhiều file.
- Phân chia package.
- Phát hiện lỗi.
- Biên dịch dự án.
- Tiếp tục sửa lỗi khi phát hiện vấn đề.

Agent tự chia công việc thành nhiều bước.

Ví dụ:

```
Created Todo List
12 Tasks
```

Sau đó Agent lần lượt tạo:

- domain
- exception
- insurance
- payment
- notification
- factory
- billing
- app
- documentation

Toàn bộ kiến trúc được sinh tự động.

---

# 3. Kết quả AI Agent sinh ra

AI Agent tạo đầy đủ các thành phần của hệ thống.

## Domain

- Patient
- VisitRecord
- ServiceItem
- Invoice

---

## Exception

- PatientInactiveException
- PaymentGatewayNotSupportedException
- InsuranceProviderNotFoundException

---

## Insurance Strategy

- InsuranceDiscountStrategy
- BHYTDiscountStrategy
- BaoVietDiscountStrategy
- NoInsuranceStrategy

---

## Payment Strategy

- PaymentGateway
- VNPayGateway
- CashGateway

---

## Notification Strategy

- NotificationChannel
- SMSNotificationChannel

---

## Factory

- InsuranceStrategyFactory
- PaymentGatewayFactory
- NotificationChannelFactory

---

## Billing

- ClinicBillingService

---

## Demo

- BillingDemo
- ExtensionDemo

---

## Documentation

- ARCHITECTURE_DOCUMENTATION.md

---

### Tổng kết

AI Agent đã tạo **hơn 20 class** và toàn bộ cấu trúc project một cách tự động.

---

# 4. Quá trình AI Agent phát hiện và sửa lỗi

Sau khi sinh mã nguồn, Agent tiếp tục thực hiện bước biên dịch.

Trong quá trình này xuất hiện nhiều lỗi và Agent tự phân tích nguyên nhân trước khi sửa.

---

## Lỗi 1

### Thông báo

```text
invalid method declaration;
return type required
```

### Nguyên nhân

Tên constructor trong `Invoice.java` không trùng với tên class.

### Cách AI Agent xử lý

- Đọc file.
- Xác định vị trí lỗi.
- Sửa constructor.
- Biên dịch lại.

**Kết quả:** Biên dịch thành công.

---

## Lỗi 2

### Thông báo

```text
Cannot resolve symbol
InsuranceStrategyFactory
```

### Nguyên nhân

`BillingDemo` đã import `InsuranceStrategyFactory`, nhưng package `factory` và class tương ứng chưa được tạo.

### Cách AI Agent xử lý

Agent thực hiện:

1. Đọc `BillingDemo.java`.
2. Tìm kiếm toàn bộ project.
3. Kiểm tra package `factory`.
4. Đối chiếu với `ARCHITECTURE_DOCUMENTATION.md`.
5. Xác định class còn thiếu.
6. Tạo mới:

- InsuranceStrategyFactory
- PaymentGatewayFactory
- NotificationChannelFactory

Đồng thời tạo thêm các package:

- insurance
- payment
- billing

**Kết quả:** Lỗi được khắc phục.

---

## Lỗi 3

### Thông báo

```text
Cannot resolve symbol
PrudentialDiscountStrategy
```

### Nguyên nhân

`ExtensionDemo` sử dụng `PrudentialDiscountStrategy` để minh họa khả năng mở rộng, tuy nhiên class này chưa tồn tại.

### Cách AI Agent xử lý

Agent:

- Phân tích `ExtensionDemo`.
- Đối chiếu với các Strategy hiện có.
- Tạo mới `PrudentialDiscountStrategy`.
- Triển khai theo cùng interface `InsuranceDiscountStrategy`.

**Kết quả:** Dự án biên dịch thành công.

---

# 5. Kết quả cuối cùng

Sau ba vòng sử dụng AI, kết quả thu được như sau:

| Giai đoạn | Kết quả |
|-----------|----------|
| **Prompt ban đầu** | AI hiểu yêu cầu refactor nhưng còn thiếu định hướng kiến trúc. |
| **Prompt tối ưu** | AI sinh kiến trúc đầy đủ theo SOLID và Clean Architecture. |
| **AI Agent** | Tự động tạo project, phát hiện lỗi, sửa lỗi, biên dịch và hoàn thiện mã nguồn. |


------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

# Bai2

# Báo cáo quá trình sử dụng AI để cải thiện lời giải và mã nguồn

---

# 1. Mục tiêu

Mục tiêu của quá trình sử dụng AI là giải quyết lỗi xử lý JWT trong `JwtAuthenticationFilter`, trong đó khi người dùng gửi JWT sai định dạng, hệ thống trả về **HTTP 500 Internal Server Error** thay vì **HTTP 401 Unauthorized** với định dạng JSON thống nhất.

Ngoài việc sửa lỗi, mục tiêu còn hướng tới xây dựng một kiến trúc xử lý ngoại lệ theo chuẩn **Enterprise Architecture**, tuân thủ các nguyên tắc:

- SOLID
- Clean Architecture
- Spring Security Best Practices

---

# 2. Quá trình sử dụng AI

## Vòng 1 – Đặt câu hỏi theo hướng sửa lỗi

### Mục tiêu Prompt

Ở vòng đầu tiên, AI được cung cấp:

- đoạn mã `JwtAuthenticationFilter`
- log lỗi khi JWT sai định dạng
- yêu cầu xác định nguyên nhân
- yêu cầu sửa lỗi để trả về **HTTP 401** thay vì **HTTP 500**

### Kết quả AI trả về

AI xác định nguyên nhân:

> `MalformedJwtException` không được xử lý nên lan ra Servlet Container và sinh HTTP 500.

Giải pháp AI đề xuất:

- thêm `try-catch` trong `JwtAuthenticationFilter`
- bắt `MalformedJwtException`
- ghi JSON trực tiếp vào `HttpServletResponse`

### Đánh giá

#### Ưu điểm

- Giải quyết được lỗi trước mắt.
- Dễ triển khai.
- Thời gian sửa nhanh.

#### Nhược điểm

- Chỉ là giải pháp cục bộ.
- Logic xử lý ngoại lệ nằm trong Filter.
- Không phù hợp với kiến trúc Spring Security.
- Khó mở rộng khi có nhiều Filter.
- Vi phạm nguyên tắc **Single Responsibility Principle (SRP)**.

### Kết luận vòng 1

Prompt mới chỉ tập trung vào **sửa lỗi**, chưa định hướng AI thiết kế một kiến trúc phù hợp.

---

## Vòng 2 – Tối ưu Prompt theo hướng kiến trúc

### Mục tiêu Prompt

Prompt được bổ sung nhiều ràng buộc nhằm định hướng AI hoạt động như một **Principal Java Software Architect**.

Các yêu cầu mới gồm:

- xác định rõ vai trò AI là Principal Java Software Architect;
- phân tích nguyên nhân trước khi sửa;
- chỉ ra các vấn đề về thiết kế;
- đề xuất kiến trúc tổng thể;
- sử dụng Spring Security Extension Points;
- áp dụng SOLID và Clean Architecture;
- tạo sơ đồ luồng xử lý;
- giải thích luồng Exception;
- mô tả trách nhiệm của từng class;
- sinh mã nguồn hoàn chỉnh với comment bằng tiếng Việt.

### Kết quả AI trả về

AI chuyển hướng từ cách sửa lỗi cục bộ sang thiết kế theo chuẩn Spring Security.

Các thành phần được đề xuất:

- `JwtAuthenticationFilter`
- `JwtAuthenticationEntryPoint`
- `ApiErrorResponse`
- `SecurityConfig`
- `JwtAuthenticationException`
- `JwtService`

### Luồng xử lý

```text
Client
    │
    ▼
JwtAuthenticationFilter
    │
    ▼
AuthenticationEntryPoint
    │
    ▼
HTTP 401 JSON
```

### Đánh giá

#### Ưu điểm

- Kiến trúc rõ ràng.
- Tách biệt trách nhiệm giữa các thành phần.
- Dễ mở rộng.
- Dễ kiểm thử.
- Phù hợp với Spring Security.

#### Hạn chế

AI vẫn chưa phân tích đầy đủ:

- vì sao không nên dùng `try-catch` trực tiếp trong Filter;
- vai trò của `ExceptionTranslationFilter`;
- nguyên nhân lựa chọn `AuthenticationEntryPoint`.

### Kết luận vòng 2

Prompt đã chuyển từ **Fix Bug** sang **Design Architecture**, tuy nhiên vẫn thiếu phần phân tích kiến trúc chuyên sâu.

---

## Vòng 3 – Hoàn thiện Prompt

### Mục tiêu Prompt

Prompt tiếp tục được mở rộng với các yêu cầu nâng cao.

Bổ sung:

- chứng minh vì sao không nên dùng `try-catch` trong Filter;
- phân tích trách nhiệm của `ExceptionTranslationFilter`;
- phân tích trách nhiệm của `AuthenticationEntryPoint`;
- so sánh hai hướng tiếp cận;
- đánh giá theo SOLID;
- đánh giá theo Spring Security Filter Chain;
- yêu cầu mọi kết luận phải dựa trên kiến trúc thay vì ý kiến cá nhân;
- bảng so sánh Before/After;
- đề xuất các cải tiến nâng cao như:
    - RFC7807
    - Correlation ID
    - Audit Logging
    - Token Blacklist
    - Observability

### Kết quả AI trả về

AI không còn chỉ sửa lỗi mà chuyển sang thiết kế theo chuẩn Enterprise.

Đầu ra bao gồm:

- Root Cause Analysis
- Architectural Problems
- Enterprise Architecture
- Request Flow
- Exception Flow
- Complete Implementation
- Comparison Table
- Best Practices
- Potential Improvements

### Kết luận vòng 3

Đây là phiên bản Prompt hoàn chỉnh có thể tái sử dụng cho các bài toán tương tự.

---

# 3. Sử dụng AI Agent

Sau khi hoàn thiện Prompt qua nhiều vòng, Prompt cuối cùng được sử dụng với **AI Agent** trong IDE.

Khác với việc hỏi AI theo từng bước, AI Agent có khả năng:

- đọc toàn bộ project;
- phân tích cấu trúc package;
- hiểu quan hệ giữa các class;
- tự động sinh class mới;
- chỉnh sửa nhiều file liên quan;
- cập nhật `SecurityConfig`;
- cập nhật `build.gradle`;
- tạo DTO;
- tạo `AuthenticationEntryPoint`;
- tạo Exception;
- tạo `JwtService`;
- refactor `JwtAuthenticationFilter`;
- sinh báo cáo tổng hợp sau khi hoàn thành.

Trong quá trình thực hiện, AI Agent còn:

- sinh **Todo List**;
- theo dõi tiến độ từng bước;
- báo cáo trạng thái hoàn thành của từng nhiệm vụ.

Điều này giúp quá trình phát triển minh bạch và dễ kiểm soát hơn.

### Kết quả

Kết quả cuối cùng không chỉ là đoạn mã sửa lỗi mà là một kiến trúc xử lý xác thực JWT hoàn chỉnh:

- phù hợp với Spring Security;
- có khả năng mở rộng;
- dễ bảo trì;
- đáp ứng tiêu chuẩn phát triển phần mềm doanh nghiệp.

---

# 4. Đánh giá hiệu quả sử dụng AI

| Tiêu chí | Ban đầu | Sau tối ưu Prompt | Sau khi dùng AI Agent |
|-----------|----------|-------------------|------------------------|
| Phân tích nguyên nhân | Cơ bản | Chi tiết | Toàn diện |
| Thiết kế kiến trúc | Chưa có | Có | Hoàn chỉnh |
| Tuân thủ SOLID | Thấp | Tốt | Rất tốt |
| Áp dụng Spring Security | Một phần | Đầy đủ | Đầy đủ và nhất quán |
| Chất lượng mã nguồn | Chỉ sửa lỗi | Production-oriented | Production-ready |
| Khả năng mở rộng | Thấp | Tốt | Cao |
| Tự động chỉnh sửa nhiều file | Không | Không | Có |

---

# 5. Kết luận

Quá trình sử dụng AI cho thấy **chất lượng kết quả phụ thuộc rất lớn vào chất lượng Prompt**.

Ở vòng đầu, AI chỉ đưa ra giải pháp vá lỗi bằng `try-catch` trong Filter. Sau nhiều vòng bổ sung yêu cầu về:

- kiến trúc;
- nguyên tắc thiết kế;
- SOLID;
- Clean Architecture;
- Spring Security Best Practices;

AI đã chuyển sang đề xuất một giải pháp theo hướng **Enterprise**, sử dụng:

- `AuthenticationEntryPoint`
- `ExceptionTranslationFilter`
- cơ chế xử lý ngoại lệ tập trung

Việc sử dụng **AI Agent** với Prompt cuối cùng tiếp tục nâng cao hiệu quả khi AI có thể:

- hiểu toàn bộ dự án;
- tự động refactor nhiều thành phần liên quan;
- tạo các class mới;
- cập nhật cấu hình;
- đảm bảo tính nhất quán giữa kiến trúc và mã nguồn.

Kết quả cuối cùng không chỉ giải quyết được lỗi ban đầu mà còn xây dựng được một giải pháp có khả năng mở rộng, dễ bảo trì và phù hợp với tiêu chuẩn phát triển phần mềm doanh nghiệp.

------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
# Bai3

# BÁO CÁO PHÂN TÍCH VÀ THIẾT KẾ HỆ THỐNG VỚI AI

> **Đề bài:** Xây dựng nền tảng **Rikkei Care** cho chuỗi phòng khám tư nhân.

---

# 1. Phân tích yêu cầu nghiệp vụ

## Các chức năng chính

- Quản lý người dùng
  - Bệnh nhân
  - Bác sĩ
  - Quản trị viên
- Tính phí khám linh hoạt
  - Khám tổng quát: **200.000 VNĐ**
  - Khám chuyên khoa: **+150.000 VNĐ**
- Phụ phí ngoài giờ
  - Sau 17h hoặc cuối tuần: **+30%**
- Thẻ thành viên Vàng
  - Miễn phụ phí ngoài giờ
  - Giảm 10% phí chuyên khoa
- Theo dõi số thứ tự khám theo thời gian thực (Realtime)

---

# 2. Nhiệm vụ 1 – Đề xuất Tech Stack

## Tóm tắt công nghệ

| Thành phần | Công nghệ |
|------------|-----------|
| Frontend Mobile | React Native |
| Frontend Web | React + TypeScript |
| Backend | Spring Boot 3 (Java 21) |
| Database | PostgreSQL |
| Cache | Redis |
| Realtime | WebSocket (STOMP) |
| Authentication | Keycloak + JWT |
| API | RESTful |
| Deployment | Kubernetes |
| Monitoring | Prometheus + Grafana |
| Storage | MinIO |
| CI/CD | GitHub Actions |

## Lý do lựa chọn

- Spring Boot phù hợp hệ thống doanh nghiệp.
- PostgreSQL đảm bảo ACID cho dữ liệu y tế.
- Redis xử lý hàng đợi realtime.
- WebSocket cập nhật số thứ tự tức thời.
- Keycloak hỗ trợ OAuth2, JWT và RBAC.

## Nhận xét

Đề xuất phù hợp với quy mô doanh nghiệp, dễ mở rộng và đáp ứng đầy đủ các yêu cầu về bảo mật, realtime và nghiệp vụ.

---

# 3. Nhiệm vụ 2 – Phân tích Entity

## Danh sách Entity

1. User
2. PatientProfile
3. DoctorProfile
4. Specialization
5. DoctorSchedule
6. Appointment
7. QueueToken
8. Invoice
9. InvoiceLineItem

## Mô tả ngắn

| Entity | Vai trò |
|---------|----------|
| User | Tài khoản đăng nhập |
| PatientProfile | Thông tin bệnh nhân |
| DoctorProfile | Thông tin bác sĩ |
| Specialization | Chuyên khoa |
| DoctorSchedule | Lịch làm việc |
| Appointment | Lịch khám |
| QueueToken | Số thứ tự khám |
| Invoice | Hóa đơn |
| InvoiceLineItem | Chi tiết hóa đơn |

---

# 4. Nhiệm vụ 3 – Thiết kế ERD

## Quan hệ chính

- User 1-1 PatientProfile
- User 1-1 DoctorProfile
- Specialization 1-N DoctorProfile
- DoctorProfile 1-N DoctorSchedule
- DoctorProfile 1-N Appointment
- PatientProfile 1-N Appointment
- Appointment 1-1 Invoice
- Appointment 1-1 QueueToken
- Invoice 1-N InvoiceLineItem

---

## Mermaid ERD

```mermaid
erDiagram
USER ||--o| PATIENT_PROFILE : owns
USER ||--o| DOCTOR_PROFILE : owns
SPECIALIZATION ||--o{ DOCTOR_PROFILE : has
DOCTOR_PROFILE ||--o{ DOCTOR_SCHEDULE : works
DOCTOR_PROFILE ||--o{ APPOINTMENT : examines
PATIENT_PROFILE ||--o{ APPOINTMENT : books
PATIENT_PROFILE ||--o{ INVOICE : pays
APPOINTMENT ||--|| INVOICE : creates
APPOINTMENT ||--o| QUEUE_TOKEN : gets
INVOICE ||--|{ INVOICE_LINE_ITEM : contains
```

---

# 5. Kiến trúc hệ thống

```text
React Native / React
        │
        ▼
 API Gateway
        │
 ┌──────┼─────────┐
 │      │         │
User  Billing   Queue
 │      │         │
 └──────┼─────────┘
        ▼
 PostgreSQL + Redis
```

---

# 6. Đánh giá

## Ưu điểm

- Kiến trúc rõ ràng.
- Dễ mở rộng.
- Hỗ trợ realtime.
- Bảo mật tốt.
- Phù hợp hệ thống y tế.

## Rủi ro

- Đặt lịch đồng thời.
- Quá tải WebSocket.
- Thay đổi quy tắc tính phí.

## Giải pháp

- Distributed Lock (Redis).
- Scale WebSocket.
- Lưu snapshot hóa đơn.

---

# Kết luận

Giải pháp đáp ứng đầy đủ yêu cầu của hệ thống Rikkei Care, đảm bảo khả năng mở rộng, bảo mật và hiệu năng. Kiến trúc Modular Monolith có thể phát triển lên Microservices trong tương lai.
