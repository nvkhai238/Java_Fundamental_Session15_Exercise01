package presentation;

import business.MovieManager;
import model.Movie;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MovieManager<Movie> manager = new MovieManager<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        // Du lieu mau ban dau de test nhu trong anh
        manager.addMovie(new Movie(1, "Na tra", "Nguyen Cong Huong", LocalDate.parse("23-02-2025", formatter), 9.5));
        manager.addMovie(new Movie(2, "Tay Du Ky", "Khong Biet", LocalDate.parse("01-01-1973", formatter), 7.9));

        while (true) {
            System.out.println("\nChon chuc nang:");
            System.out.println("1. Them phim");
            System.out.println("2. Xoa phim");
            System.out.println("3. Sua phim");
            System.out.println("4. Hien thi phim");
            System.out.println("5. Tim kiem phim theo ten");
            System.out.println("6. Loc phim theo rating");
            System.out.println("7. Thoat");
            System.out.print("Nhap lua chon: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Loi: Vui long nhap so tu 1 den 7!");
                continue;
            }

            if (choice == 7) {
                System.out.println("Tam biet!");
                break;
            }

            try {
                switch (choice) {
                    case 1: // Them phim
                        System.out.print("Nhap ID phim: ");
                        int id = Integer.parseInt(scanner.nextLine());
                        if (manager.findById(id) != null) {
                            System.out.println("Loi: ID phim da ton tai!");
                            break;
                        }
                        System.out.print("Nhap tieu de phim: ");
                        String title = scanner.nextLine();
                        System.out.print("Nhap dao dien: ");
                        String director = scanner.nextLine();
                        System.out.print("Nhap ngay phat hanh (dd-MM-yyyy): ");
                        LocalDate releaseDate = LocalDate.parse(scanner.nextLine(), formatter);
                        System.out.print("Nhap rating: ");
                        double rating = Double.parseDouble(scanner.nextLine());

                        manager.addMovie(new Movie(id, title, director, releaseDate, rating));
                        System.out.println("Phim da duoc them thanh cong.");
                        break;

                    case 2: // Xoa phim
                        System.out.print("Nhap ID phim can xoa: ");
                        int idDelete = Integer.parseInt(scanner.nextLine());
                        if (manager.deleteMovie(idDelete)) {
                            System.out.println("Phim da duoc xoa thanh cong.");
                        } else {
                            System.out.println("Khong tim thay phim muon xoa !");
                        }
                        break;

                    case 3: // Sua phim
                        System.out.print("Moi nhap id phim muon sua : ");
                        int idEdit = Integer.parseInt(scanner.nextLine());
                        Movie movieEdit = manager.findById(idEdit);
                        if (movieEdit == null) {
                            System.out.println("Khong tim thay phim voi id = " + idEdit);
                            break;
                        }
                        System.out.print("Nhap tieu de phim: ");
                        movieEdit.setTitle(scanner.nextLine());
                        System.out.print("Nhap dao dien: ");
                        movieEdit.setDirector(scanner.nextLine());
                        System.out.print("Nhap ngay phat hanh (dd-MM-yyyy): ");
                        movieEdit.setReleaseDate(LocalDate.parse(scanner.nextLine(), formatter));
                        System.out.print("Nhap rating: ");
                        movieEdit.setRating(Double.parseDouble(scanner.nextLine()));
                        System.out.println("Cap nhat phim thanh cong !");
                        break;

                    case 4: // Hien thi phim
                        System.out.println("Danh sach phim:");
                        for (Movie m : manager.getMovieList()) {
                            System.out.println(m);
                        }
                        break;

                    case 5: // Tim kiem theo ten
                        System.out.print("Nhap tieu de phim de tim kiem: ");
                        String searchTitle = scanner.nextLine();
                        List<Movie> searchResult = manager.searchByTitle(searchTitle);
                        if (searchResult.isEmpty()) {
                            System.out.println("Khong tim thay phim");
                        } else {
                            for (Movie m : searchResult) {
                                System.out.println("Phim tim thay: " + m);
                            }
                        }
                        break;

                    case 6: // Loc phim theo rating
                        System.out.print("Nhap rating toi thieu de loc: ");
                        double minRating = Double.parseDouble(scanner.nextLine());
                        List<Movie> filterResult = manager.filterByRating(minRating);
                        System.out.println("Phim co rating lon hon " + minRating + ":");
                        for (Movie m : filterResult) {
                            System.out.println(m);
                        }
                        break;

                    default:
                        System.out.println("Loi: Lua chon khong hop le (1 -> 7).");
                }
            } catch (NumberFormatException e) {
                System.out.println("Loi du lieu: ID hoac Rating phai la ky tu so!");
            } catch (DateTimeParseException e) {
                System.out.println("Loi dinh dang: Ngay phat hanh phai dung dang dd-MM-yyyy!");
            }
        }
        scanner.close();
    }
}