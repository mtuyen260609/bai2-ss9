# Phân tích cấp độ log

Cần phân loại log theo mức độ ảnh hưởng để dễ lọc và xử lý:

1. Trường hợp thành công: dùng `INFO`
   - Ví dụ: mã `VIP` được áp dụng thành công cho user.
   - Đây là thông tin bình thường của hệ thống, không phải lỗi.

2. Trường hợp người dùng nhập sai mã hoặc mã hết hạn: dùng `WARN`
   - Ví dụ: mã `EXPIRED` đã hết hạn.
   - Đây là lỗi nghiệp vụ/dữ liệu đầu vào từ người dùng, cần ghi nhận nhưng không phải lỗi hệ thống cần sửa gấp.

3. Trường hợp lỗi logic hoặc database: dùng `ERROR`
   - Ví dụ: mất kết nối DB khi check mã.
   - Đây là lỗi hệ thống nghiêm trọng, cần ưu tiên kiểm tra và khắc phục.
