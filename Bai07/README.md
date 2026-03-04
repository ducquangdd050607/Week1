# Bài tập: Đảo ngược một số nguyên

## 1. Tóm tắt ý tưởng
Chương trình thực hiện việc đảo ngược một số nguyên với các ràng buộc sau:
- **Input:** Số nguyên `n` với kiểu `int`.
- **Logic chính:** Sử dụng vòng lặp `while (n != 0)` để tách từng chữ số:
  - Lấy chữ số cuối cùng: `digit = n % 10`.
  - Bỏ chữ số cuối cùng khỏi `n`: `n = n / 10`.
  - Cộng dồn vào kết quả: `result = result * 10 + digit`.
- **Kiểm tra Tràn số (Overflow Check):** ta phải kiểm tra điều kiện tràn **TRƯỚC KHI** thực hiện phép tính nhân 10 (`result * 10`).

  Giả sử `max = 2147483647` (Integer.MAX_VALUE) và `min = -2147483648` (Integer.MIN_VALUE). Tôi sẽ so sánh biến kết quả `a` với `max / 10`:

  1.  **Trường hợp số dương:**
      - Nếu `a > max / 10`: Chắc chắn phép `a * 10` sẽ gây tràn số -> **Return 0**.
      - Nếu `a == max / 10`: Lúc này `a = 214748364`. Ta chỉ được phép cộng thêm chữ số cuối nếu `chuso <= 7` (số cuối của MAX_VALUE). Nếu `chuso > 7` -> **Return 0**.

  2.  **Trường hợp số âm:**
      - Nếu `a < min / 10`: Chắc chắn tràn số -> **Return 0**.
      - Nếu `a == min / 10`: Lúc này `a = -214748364`. Ta chỉ được phép cộng thêm chữ số cuối nếu `chuso >= -8` (số cuối của MIN_VALUE). Nếu `chuso < -8` -> **Return 0**.

  Cách làm này đảm bảo chương trình không bao giờ bị lỗi Runtime Error do tràn bộ nhớ số học.
## 2. Lý do lựa chọn hướng tiếp cận
Tôi sử dụng cách làm trên vì:
   - **Hiệu năng:** Độ phức tạp thời gian là O(log(n)). Vòng lặp duyệt qua từng chữ số của `n`. Số lượng chữ số tỉ lệ với log cơ số 10 của `n`.
   - **Bộ nhớ:** Độ phức tạp không gian là O(1) (chỉ sử dụng biến tạm).
## 3. Cách chạy
Tại thư mục Bai07, chạy lệnh:
```bash
./run.sh