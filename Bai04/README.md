# Bài tập: Tính số Fibonacci

## 1. Tóm tắt ý tưởng
Chương trình thực hiện tính số Fibonacci thứ n với các ràng buộc sau:
- **Input:** Số nguyên n với kiểu `long`.
- **Logic chính:**
  - Xử lý trường hợp n < 0: Trả về `-1`.
  - Xử lý trường hợp cơ bản (`n = 0`, `n = 1`): Trả về giá trị tương ứng.
  - Sử dụng vòng lặp để tính các giá trị tiếp theo dựa trên hai giá trị liền trước (`f(n) = f(n-1) + f(n-2)`).
  - Kiểm tra điều kiện tràn số (Overflow) trước khi thực hiện phép cộng.

## 2. Lý do lựa chọn hướng tiếp cận
Tôi sử dụng phương pháp **Quy hoạch động (Dynamic programming)** thay vì **Đệ quy (Recursive)** vì:
  - **Hiệu năng:** Độ phức tạp thời gian là O(n), nhanh hơn rất nhiều so với đệ quy thông thường là O(2^n).
  - **Bộ nhớ:** Độ phức tạp không gian là O(1) (chỉ lưu tối đa 4 biến tạm), tránh được StackOverflow khi n đủ lớn (lên tới 100).
  - **Tránh tràn bộ nhớ:** Giải quyết vấn đề tràn kiểu dữ liệu `long`. Thay vì để chương trình tự động quay vòng về số âm khi tràn, tôi sử dụng phép kiểm tra `Long.MAX_VALUE - f(n-2) < f(n-1)` để trả về giá trị tràn `Long.MAX_VALUE` theo yêu cầu đề bài.

## 3. Cách chạy
Tại thư mục Bai04, chạy lệnh:
```bash
./run.sh