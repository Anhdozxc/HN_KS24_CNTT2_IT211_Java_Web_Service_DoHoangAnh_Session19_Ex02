# PHẦN 1 - PHÂN TÍCH LOGIC

## 1. Lỗ hổng HARDCODED_SECRET_KEY

Trong đoạn code, Secret Key được khai báo trực tiếp trong mã nguồn:

```java
private static final String HARDCODED_SECRET_KEY = "...";
```

Đây là lỗ hổng bảo mật vì nếu mã nguồn bị lộ hoặc bị truy cập trái phép, kẻ tấn công có thể lấy được Secret Key và tự
tạo JWT hợp lệ.

Hậu quả:

* Giả mạo người dùng.
* Giả mạo tài khoản quản trị viên.
* Truy cập trái phép vào hệ thống.
* Thực hiện các giao dịch không hợp lệ.

## 2. Lỗ hổng ACCESS_TOKEN_EXPIRATION_DAYS

Trong đoạn code:

```java
private static final long ACCESS_TOKEN_EXPIRATION_DAYS = 30;
```

Access Token có thời gian sống tới 30 ngày.

Nếu token bị đánh cắp, kẻ tấn công có thể sử dụng token đó trong suốt 30 ngày.

Hậu quả:

* Tăng thời gian khai thác lỗ hổng.
* Khó phát hiện hành vi tấn công.
* Gây rủi ro lớn cho dữ liệu và giao dịch của người dùng.

## Giải pháp

* Không hardcode Secret Key trong mã nguồn, lấy từ biến môi trường JWT_SECRET_KEY.
* Giảm thời gian sống của Access Token xuống 15 phút.
* Từ chối các token được ký bằng Secret Key không hợp lệ.
