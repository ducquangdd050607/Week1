# Bài tập: Kiểm tra một số có phải số nguyên tố hay không

## 1. Tóm tắt ý tưởng
Chương trình thực hiện kiểm tra xem một số có phải là số nguyên tố hay không với các ràng buộc sau:
- **Input:** Số nguyên `n` với kiểu `int`.
- **Logic chính:**
    - Nếu `n < 2`: Trả về `false` (0, 1 và số âm không phải số nguyên tố).
    - Nếu `n = 2` hoặc `n = 3`: Trả về `true`.
    - Ta kiểm tra xem từ 2 đến `sqrt(n)` xem có ước của n trong khoảng này không, vì nếu `n` có ước số, chắc chắn sẽ có ít nhất một ước số nằm trong khoảng trên.
    - Xử lý tràn số (Integer Overflow): Đây là điểm mấu chốt để thuật toán chạy đúng với các số nguyên lớn (gần giới hạn `Integer.MAX_VALUE`). Trong vòng lặp kiểm tra, thay vì viết điều kiện dừng theo cách thông thường `while (i * i <= n)`, tôi sử dụng phép chia `while (i <= n/i)` để đảm bảo mọi phép tính đều nằm trong giới hạn an toàn của kiểu `int`.

## 2. Lý do lựa chọn hướng tiếp cận
Tôi sử dụng cách làm trên vì:
   - **Hiệu năng:** Độ phức tạp thời gian là O(sqrt(n)). Với n lớn nhất của kiểu `int` (khoảng 2 tỷ hơn), vòng lặp chỉ chạy khoảng 46000 lần, nhanh hơn rất nhiều so với 2 tỷ lần.
   - **Bộ nhớ:** Độ phức tạp không gian là O(1) (chỉ lưu 1 biến tạm và 1 biến chạy).

## 3. Cách chạy
Tại thư mục Bai06, chạy lệnh:
```bash
./run.sh