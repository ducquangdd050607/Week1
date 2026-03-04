# Bài tập: Tính tổng các chữ số (Sum of Digits)

## 1. Tóm tắt ý tưởng
Chương trình thực hiện việc tính tổng các chữ số của 1 số nguyên với các ràng buộc sau:
- **Input:** Số nguyên `n` với kiểu `int`.
- **Logic chính:** 
  - **Vòng lặp tách số:**
    - Sử dụng `n % 10` để lấy chữ số cuối cùng và `n / 10` để loại bỏ nó.
    - Cộng dồn các chữ số vào biến `tong`.
  - **Xử lý dấu:**
    - Thay vì cố gắng chuyển số `n` thành số dương ngay từ đầu (dễ gây lỗi), tôi để thuật toán chạy bình thường với cả số âm.
    - Nếu `n` âm, các chữ số tách ra sẽ là số âm -> Tổng `tong` sẽ là số âm.
    - Kết quả cuối cùng trả về `-tong` (nếu tổng âm) để đảm bảo kết quả luôn dương.
## 2. Lý do lựa chọn hướng tiếp cận
Tôi sử dụng cách làm trên vì:
   - **Hiệu năng:** Độ phức tạp thời gian là O(log(n)). Vì số nguyên `int` có tối đa 10 chữ số, nên vòng lặp chỉ chạy tối đa 10 lần.
   - **Bộ nhớ:** Độ phức tạp không gian là O(1) (chỉ sử dụng biến tạm).
## 3. Cách chạy
Tại thư mục Bai09, chạy lệnh:
```bash
./run.sh