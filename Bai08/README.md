# Bài tập: Kiểm tra số đối xứng (Palindrome number)

## 1. Tóm tắt ý tưởng
Chương trình thực hiện việc một số nguyên có phải **số đối xứng (Palindrome number)** hay không với các ràng buộc sau:
- **Input:** Số nguyên `n` với kiểu `int`.
- **Logic chính:** 
  - **Loại bỏ trường hợp cơ bản:**
      - Nếu `n < 0`: Trả về `false` ngay lập tức (số âm không phải là số đối xứng vì dấu `-` làm mất đi tính đối xứng).
  - **Đảo ngược số:**
      - Tạo biến sao chép `m = n` để giữ nguyên giá trị `n` gốc dùng cho việc so sánh sau này.
      - Sử dụng vòng lặp `while` để tách từng chữ số của `m` và xây dựng số đảo ngược `a`.
  - **So sánh:**
      - Sau khi vòng lặp kết thúc, so sánh số đảo ngược `a` với số gốc `n`. Nếu bằng nhau trả về `true`.
## 2. Lý do lựa chọn hướng tiếp cận
Tôi sử dụng cách làm trên vì:
   - **Hiệu năng:** Độ phức tạp thời gian là $O(\log{n})$. Vòng lặp duyệt qua từng chữ số của `n`. Số lượng chữ số tỉ lệ với log cơ số 10 của `n`.
   - **Bộ nhớ:** Độ phức tạp không gian là $O(1)$ (chỉ sử dụng biến tạm).
## 3. Cách chạy
Tại thư mục Bai08, chạy lệnh:
```bash
./run.sh