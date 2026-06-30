import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class StudentGradeManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int orderBy = 0;
        int students = getValidStudent(sc, "Nhập số học sinh trong lớp: ");
        float[] studentsGrades = new float[students];

        System.out.println("Nhập điềm cho từng sinh viên! ");
        for (int i = 0; i < students; i++) {
            studentsGrades[i] = getValidPoints(sc, "Điểm của sinh viên thứ " + (i + 1) + ": ");
        }

        int choice;
        do {
            System.out.println("\n--- QUẢN LÝ ĐIỂM SINH VIÊN ---");
            System.out.println("1. Xem tất cả điểm");
            System.out.println("2. Sắp xếp điểm");
            System.out.println("3. Tìm kiếm điểm");
            System.out.println("4. Thống kê");
            System.out.println("5. Thoát");
            System.out.print("Chọn chức năng: ");
            choice = getValidChoice(sc, "Mời chọn chương trình (1-5): ");

            switch (choice) {
                case 1 -> {
                    System.out.println("Lựa chọn của bạn: 1");
                    for (int i = 0; i < students; i++) {
                        System.out.printf("Điểm của sinh viên %d: %.1f\n", i + 1, studentsGrades[i]);
                    }
                }
                case 2 -> {
                    System.out.println("Lựa chọn của bạn: 2");
                    do {
                        System.out.println("Chọn cách sắp xếp:");
                        System.out.println("1. Tăng dần");
                        System.out.println("2. Giảm dần");
                        orderBy = getValidOrderBy(sc, "Chọn cách sắp xếp: ");

                        sort(studentsGrades, orderBy);
                        System.out.println(orderBy == 1 ? "Đã sắp xếp tăng dần" : "Đã sắp xếp giảm dần");
                        for (float grade : studentsGrades) {
                            System.out.print(grade + " ");
                        }
                        break;
                    } while (true);
                }
                case 3 -> {
                    System.out.println("Lựa chọn của bạn: 3");
                    String order = "";
                    if (orderBy == 1) {
                        order = "(mảng tăng dần)";
                    } else if (orderBy == 2) {
                        order = "(mảng giảm dần)";
                    }

                    float target = getValidPoints(sc, "Mời nhập điểm muốn tìm: ");
                    System.out.print("Tìm kiếm tuyến tính: ");
                    linearSearch(studentsGrades, target);
                    System.out.printf("Tìm kiếm nhị phân %s : ", order);
                    binarySearch(studentsGrades, target, orderBy);
                }

                case 4 -> {
                    System.out.println("Lựa chọn của bạn: 4");
                    float sumPoint = 0f;
                    float minPoint = studentsGrades[0];
                    float maxPoint = studentsGrades[0];
                    int count = 0;

                    for (int i = 0; i < studentsGrades.length - 1; i++) {
                        sumPoint += studentsGrades[i];
                    }

                    for (float grade : studentsGrades) {
                        if (minPoint > grade) {
                            minPoint = grade;
                        }
                    }
                    for (float grade : studentsGrades) {
                        if (maxPoint < grade) {
                            maxPoint = grade;
                        }
                    }

                    float avgPoint = sumPoint / (studentsGrades.length - 1);
                    for (float grade : studentsGrades) {
                        if (avgPoint < grade) {
                            count++;
                        }
                    }

                    System.out.println("Điểm trung bình: " + Math.round(avgPoint * 10.0) / 10.0);
                    System.out.println("Điểm cao nhất: " + maxPoint);
                    System.out.println("Điểm thấp nhất: " + minPoint);
                    System.out.println("Số sinh viên có điểm trên điểm trung bình: " + count);

                }

                case 5 -> {
                    System.out.println("Lựa chọn của bạn: 5");
                    System.out.println("Thoát chương trình");
                    System.exit(0);
                }

                default -> {
                    System.out.println("Phải nhập số từ 1-5!!!");
                }
            }
        } while (true);
    }

    public static int getValidChoice(Scanner sc, String mess) {
        while (true) {
            System.out.print(mess);
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Lựa chọn phải là 1 số nguyên từ 1-5");
            }
        }
    }

    public static int getValidStudent(Scanner sc, String mess) {
        while (true) {
            System.out.print(mess);
            try {
                int n = Integer.parseInt(sc.nextLine());
                if (n > 0) {
                    return n;
                } else {
                    System.out.println("Lỗi: Số lượng học sinh phải lớn hơn 0!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng chỉ nhập số nguyên!");
            }
        }
    }

    public static int getValidOrderBy(Scanner sc, String mess) {
        while (true) {
            System.out.print(mess);
            try {
                int od = Integer.parseInt(sc.nextLine());
                if (od == 1 || od == 2) {
                    return od;
                } else {
                    System.out.println("Lỗi: Vui lòng chọn giá trị 1(tăng dần) hoặc 2(giảm dần) !!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng chỉ nhập số nguyên!");
            }
        }
    }

    public static float getValidPoints(Scanner sc, String mess) {
        while (true) {
            System.out.print(mess);
            try {
                float points = Float.parseFloat(sc.nextLine());
                if (points < 0 || points > 10) {
                    System.out.println("Lỗi: Điểm số phải trong khoảng từ 0 - 10!!!");
                } else {
                    return points;
                }
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Điểm số không được là ký tự. Vui lòng nhập số!!!");
            }
        }
    }

    public static void sort(float[] arr, int orderBy) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {

                boolean shouldSwap = (orderBy == 1) ? (arr[i] > arr[j]) : (arr[i] < arr[j]);

                if (shouldSwap) {
                    swap(arr, i, j);
                }
            }
        }
    }

    private static void swap(float[] arr, int i, int j) {
        float temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void linearSearch(float[] arr, float target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                System.out.printf("Tìm thấy %.1f tại vị trí: %d\n", target, i);
                return;
            }
        }
        System.out.println("Không tìm thấy giá trị " + target + " trong mảng.");
    }

    public static void binarySearch(float[] arr, float target, int orderBy) {
        if (orderBy == 0) {
            System.out.println("Mảng chưa được sắp xếp!!! Hãy sắp xếp lại mảng!!!");
            return;
        }

        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (target == arr[mid]) {
                System.out.printf("Tìm thấy %.1f tại vị trí: %d\n", target, mid);
                return;
            }

            if (orderBy == 1) {
                if (target < arr[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else if (orderBy == 2) {
                if (target < arr[mid]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }

        }
        System.out.println("Không tìm thấy giá trị " + target + " trong mảng.");
    }
}
