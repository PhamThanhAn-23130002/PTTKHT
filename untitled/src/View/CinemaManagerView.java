package View;

import java.util.Scanner;

import Controller.MovieController;
import Controller.InventoryController;
import Controller.ScheduleController;

public class CinemaManagerView {

    private Scanner scanner;

    private MovieView movieView;
    private InventoryView inventoryView;
    private MovieController movieController;
    private ScheduleController scheduleController;

    public CinemaManagerView(Scanner scanner) {

        this.scanner = scanner;

        MovieController movieController =
                new MovieController();

        InventoryController inventoryController =
                new InventoryController();

        movieView = new MovieView(movieController);
        inventoryView = new InventoryView(inventoryController);
    }

    public void displayManagerMenu() {

        int choice = -1;

        while (choice != 0) {

            System.out.println("\n------------------------------------------");
            System.out.println("QUẢN LÝ PHIM, PHÒNG & LỊCH CHIẾU");
            System.out.println("------------------------------------------");
            System.out.println("1. Thêm / Sửa / Xóa phim");
            System.out.println("2. Lập lịch chiếu");
            System.out.println("3. Cập nhật trạng thái phim");
            System.out.println("4. Sơ đồ phòng chiếu");
            System.out.println("5. Quản lý kho bắp nước");
            System.out.println("0. Quay lại Menu Chính");
            System.out.print("Nhập lựa chọn: ");

            try {

                choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {

                    case 1:
                        movieView.showMenu();
                        break;

                    case 2:
                        displayCreateSchedule();
                        break;

                    case 3:
                        movieView.updateStatusMenu();
                        break;

                    case 5:
                        inventoryView.showMenu();
                        break;

                    case 0:
                        System.out.println("Quay lại Menu Chính...");
                        break;
                }

            } catch (NumberFormatException e) {

                System.out.println("Lỗi: Vui lòng nhập số nguyên!");
            }
        }
    }

    private void displayCreateSchedule() {
        System.out.println("\n==========================================");
        System.out.println("            TẠO LỊCH CHIẾU MỚI");
        System.out.println("==========================================");

        // BƯỚC 1: LOAD DỮ LIỆU ĐỂ QUẢN LÝ DỄ CHỌN LỰA
        // Thay vì bắt người dùng nhớ mã, hệ thống phải in ra danh sách trước
        System.out.println("\n--- DANH SÁCH PHIM ĐANG CHIẾU ---");
        if (movieController != null) {
            movieController.getMovies();
        } else {
            System.out.println("(Chưa kết nối được Controller Phim)");
        }

        System.out.println("\n--- DANH SÁCH PHÒNG CHIẾU ---");
        //roomController.displayAllRooms();
        System.out.println("(Giả định danh sách phòng đã được hiển thị)");

        System.out.println("\n--- NHẬP THÔNG TIN SUẤT CHIẾU ---");

        String movieId = "";
        while (movieId.trim().isEmpty()) {
            System.out.print("Nhập mã Phim : ");
            movieId = scanner.nextLine().trim();
            if (movieId.isEmpty()) {
                System.out.println("Mã phim không được để trống");
            }
        }

        String roomId = "";
        while (roomId.trim().isEmpty()) {
            System.out.print("Nhập mã Phòng : ");
            roomId = scanner.nextLine().trim();
            if (roomId.isEmpty()) {
                System.out.println("Mã phòng không được để trống");
            }
        }

        String startTime = "";
        while (startTime.trim().isEmpty()) {
            System.out.print("Nhập thời gian chiếu (): ");
            startTime = scanner.nextLine().trim();
            if (startTime.isEmpty()) {
                System.out.println("Thời gian chiếu không được để trống");
            }
        }
        System.out.println("\nĐang kiểm tra tính hợp lệ của lịch chiếu...");

        // Lưu ý: Bạn cần phải khởi tạo scheduleController ở đầu class CinemaManagerView
        // Giống như cách bạn đã khởi tạo movieController
        boolean isSuccess = scheduleController.createSchedule(movieId, roomId, startTime);
        System.out.println("------------------------------------------");
        if (isSuccess) {
            System.out.println("Lịch chiếu mới đã được lưu vào hệ thống");
        } else {
            System.out.println("Không thể tạo lịch chiếu. Vui lòng xem lại");
        }

        System.out.println("\nNhấn 0 để quay lại Menu...");
        scanner.nextLine();
    }
}