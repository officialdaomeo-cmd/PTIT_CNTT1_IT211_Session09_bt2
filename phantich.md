# Phân tích cấp độ Log Levels

- INFO:
    - Dùng cho các hành động chạy thành công bình thường của hệ thống.
    - Ví dụ: Áp dụng mã giảm giá thành công cho user.

- WARN:
    - Dùng cho lỗi nghiệp vụ hoặc lỗi do người dùng nhập sai nhưng hệ thống vẫn hoạt động bình thường.
    - Ví dụ: Mã giảm giá hết hạn, mã không hợp lệ.

- ERROR:
    - Dùng cho lỗi hệ thống nghiêm trọng cần Dev xử lý gấp.
    - Ví dụ: Mất kết nối database, lỗi logic xử lý, exception hệ thống.