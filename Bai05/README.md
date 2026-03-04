# Bài tập: Tính ước chung lớn nhất (ƯCLN) của 2 số

## 1. Tóm tắt ý tưởng
Chương trình thực hiện tìm ƯCLN của 2 số với các ràng buộc sau:
- **Input:** Hai số nguyên `a`, `b` với kiểu `int`.
- **Logic chính:**
  - Sử dụng nguyên lý của **Thuật toán Euclid (Euclidean Algorithm):** ƯCLN của `a` và `b` cũng chính là ƯCLN của 2 số `b` và `a % b`. Chúng ta cứ chia lấy dư liên tục cho đến khi số chia `b` bằng 0. Khi đó số bị chia `a` chính là kết quả ƯCLN cần tìm.
  - Nếu 1 trong 2 số `a`, `b` là số âm, ta lấy trị tuyệt đối số đó ngay từ đầu để tìm ƯCLN (dấu của số đó không ảnh hưởng đến kết quả ƯCLN của 2 số) để đảm bảo tính toán trên số dương.
  - Sử dụng vòng lặp `while` để đưa ra điều kiện dừng: Khi `b = 0`, kết quả là `a`.

## 2. Lý do lựa chọn hướng tiếp cận
Tôi sử dụng **Thuật toán Euclid (Euclidean Algorithm)** vì:
  - **Hiệu năng:** Độ phức tạp thời gian là O(log(min(a, b))), nhanh hơn rất nhiều so với việc ta chạy với 2 số `b` và `a - b` (có độ phức tạp O(max(a, b)))
  - **Bộ nhớ:** Độ phức tạp không gian là O(1) (chỉ lưu tối đa 3 biến tạm để hoán đổi các giá trị), không sử dụng **Đệ quy (Recursion)** để tránh lỗi tràn ngăn xếp (Stack Overflow) với các số lớn.

## 3. Cách chạy
Tại thư mục Bai05, chạy lệnh:
```bash
./run.sh