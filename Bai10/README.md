# Bài tập: Tìm số lớn thứ 2 trong mảng

## 1. Tóm tắt ý tưởng
Chương trình thực hiện tìm số lớn thứ hai trong một mảng số nguyên với các ràng buộc sau:
- **Input:** Mảng số nguyên `arr` với kiểu `int`.
- **Logic chính:** Sử dụng 2 biến `lonnhat` và `lonnhi`. Duyệt qua từng phần tử `x` trong mảng:
  1.  **Nếu `x > lonnhat`:** Tìm thấy số lớn hơn số `lonnhat`, khi này số `lonnhat` trước đó được gán vào số `lonnhi`, đồng thời cập nhật `lonnhat = x`.
  2.  **Nếu `x < lonnhat` và `x > lonnhi`:** Cập nhật lại số `lonnhi = x`.
## 2. Lý do lựa chọn hướng tiếp cận
Tôi sử dụng cách làm trên vì:
  - **Hiệu năng:** Độ phức tạp thời gian là $O(n)$ (Vòng lặp duyệt qua mảng đúng 1 lần)
   - **Bộ nhớ:** Độ phức tạp không gian là $O(1)$ (chỉ sử dụng biến tạm).

## 3. Cách chạy
Tại thư mục Bai10, chạy lệnh:
```bash
./run.sh