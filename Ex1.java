import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Ex1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Double> grades = new ArrayList<>();
        while (true) {
            System.out.println("\n****************QUẢN LÝ ĐIỂM SV****************");
            System.out.println("1. Nhập danh sách điểm sinh viên");
            System.out.println("2. In danh sách điểm");
            System.out.println("3. Tính điểm trung bình của các sinh viên");
            System.out.println("4. Tìm điểm cao nhất và thấp nhất");
            System.out.println("5. Đếm số lượng sinh viên đạt và trượt");
            System.out.println("6. Sắp xếp điểm tăng dần");
            System.out.println("7. Thống kê số lượng sinh viên giỏi và xuất sắc");
            System.out.println("8. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println(">> Vui lòng nhập số từ 1 đến 8!");
                continue;
            }
            switch (choice) {
                case 1:
                    inputGrades(scanner, grades);
                    break;
                case 2:
                    printGrades(grades);
                    break;
                case 3:
                    calculateAverage(grades);
                    break;
                case 4:
                    findMaxMin(grades);
                    break;
                case 5:
                    countPassFail(grades);
                    break;
                case 6:
                    sortGrades(grades);
                    break;
                case 7:
                    countGoodExcellent(grades);
                    break;
                case 8:
                    System.out.println("Đã thoát chương trình.");
                    scanner.close();
                    return;
                default:
                    System.out.println(">> Lựa chọn không hợp lệ, vui lòng chọn lại.");
            }
        }
    }
    public static void inputGrades(Scanner scanner, ArrayList<Double> grades) {
        System.out.print("Nhập số lượng sinh viên: ");
        int n;
        try {
            n = Integer.parseInt(scanner.nextLine());
        } catch (Exception e) {
            System.out.println(">> Số lượng phải là số nguyên!");
            return;
        }

        grades.clear(); // Xóa dữ liệu cũ nếu nhập mới
        for (int i = 0; i < n; i++) {
            while (true) {
                System.out.print("Nhập điểm cho sinh viên thứ " + (i + 1) + ": ");
                try {
                    double score = Double.parseDouble(scanner.nextLine());
                    if (score < 0 || score > 10) {
                        System.out.println(">> Điểm phải từ 0 đến 10.");
                    } else {
                        grades.add(score);
                        break;
                    }
                } catch (NumberFormatException e) {
                    System.out.println(">> Vui lòng nhập số thực.");
                }
            }
        }
        System.out.println(">> Đã nhập xong danh sách.");
    }
    public static void printGrades(ArrayList<Double> grades) {
        if (grades.isEmpty()) {
            System.out.println(">> Danh sách trống!");
            return;
        }
        System.out.print(">> Danh sách điểm: ");
        for (Double score : grades) {
            System.out.print(score + "  ");
        }
        System.out.println();
    }
    public static void calculateAverage(ArrayList<Double> grades) {
        if (grades.isEmpty()) {
            System.out.println(">> Danh sách trống!");
            return;
        }
        double sum = 0;
        for (Double score : grades) {
            sum += score;
        }
        System.out.println(">> Điểm trung bình: " + (sum / grades.size()));
    }
    public static void findMaxMin(ArrayList<Double> grades) {
        if (grades.isEmpty()) {
            System.out.println(">> Danh sách trống!");
            return;
        }
        double max = grades.get(0);
        double min = grades.get(0);
        for (Double score : grades) {
            if (score > max) max = score;
            if (score < min) min = score;
        }
        System.out.println(">> Điểm cao nhất: " + max);
        System.out.println(">> Điểm thấp nhất: " + min);
    }
    public static void countPassFail(ArrayList<Double> grades) {
        if (grades.isEmpty()) {
            System.out.println(">> Danh sách trống!");
            return;
        }
        int pass = 0;
        int fail = 0;
        for (Double score : grades) {
            if (score >= 5.0) {
                pass++;
            } else {
                fail++;
            }
        }
        System.out.println(">> Số sinh viên Đạt (>= 5): " + pass);
        System.out.println(">> Số sinh viên Trượt (< 5): " + fail);
    }
    public static void sortGrades(ArrayList<Double> grades) {
        if (grades.isEmpty()) {
            System.out.println(">> Danh sách trống!");
            return;
        }
        Collections.sort(grades);
        System.out.println(">> Đã sắp xếp danh sách tăng dần. Hãy chọn chức năng 2 để xem lại.");
    }
    public static void countGoodExcellent(ArrayList<Double> grades) {
        if (grades.isEmpty()) {
            System.out.println(">> Danh sách trống!");
            return;
        }
        int count = 0;
        for (Double score : grades) {
            if (score >= 8.0) {
                count++;
            }
        }
        System.out.println(">> Số lượng sinh viên Giỏi/Xuất sắc (>= 8): " + count);
    }
}