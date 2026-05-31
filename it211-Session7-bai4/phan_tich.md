Tạo file phan_tich.md ở root project:

# Phân tích chiến lược xử lý ngoại lệ

## 1. Bài toán nghiệp vụ

Hệ thống cần giải quyết đồng thời 2 mục tiêu:

1. Trả JSON lỗi chuẩn cho Frontend

Ví dụ:

```json
{
  "status": 404,
  "message": "Không tìm thấy khóa học"
}
Ghi log nội bộ chi tiết để debug

Ví dụ:

class lỗi
method lỗi
stacktrace
thời gian
2. Vì sao không nên try-catch trong Service?

Ví dụ:

try {

} catch (Exception e) {

}

Nếu viết ở mọi service sẽ gây:

code duplication
service bị rác
khó bảo trì
business logic trộn với error handling
3. So sánh @RestControllerAdvice và @AfterThrowing
Tiêu chí	@RestControllerAdvice	@AfterThrowing
Mục đích chính	Xử lý HTTP Response	Theo dõi/Audit lỗi
Tầng hoạt động	Web layer (Controller)	Service layer
Có bắt Exception không?	Có	Có
Có sửa JSON response được không?	Có	Không
Có custom status code được không?	Có	Không
Có ghi log ngầm được không?	Có nhưng không tối ưu	Rất phù hợp
Có can thiệp response body không?	Có	Không
Có phù hợp audit log không?	Không tối ưu	Rất phù hợp
Có làm sạch tầng Service không?	Có	Có
Có phù hợp để ẩn stacktrace khỏi client không?	Có	Không trực tiếp
4. Kết luận lựa chọn công cụ
Dùng @RestControllerAdvice để:
gom exception toàn hệ thống
trả JSON chuẩn
custom HTTP status
ẩn stacktrace khỏi client
Dùng @AfterThrowing để:
ghi log bí mật
audit lỗi nội bộ
log stacktrace
debug production
5. Kiến trúc tối ưu

Client
↓
Controller
↓
Service
↓ (ném Exception)
@AfterThrowing ghi log nội bộ
↓
@RestControllerAdvice trả JSON chuẩn