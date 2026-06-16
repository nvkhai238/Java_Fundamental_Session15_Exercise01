package business;

import model.Movie;
import java.util.ArrayList;
import java.util.List;

public class MovieManager<T extends Movie> {
    private final List<T> movieList;

    public MovieManager() {
        this.movieList = new ArrayList<>();
    }

    public List<T> getMovieList() {
        return movieList;
    }

    // 1. Them phim
    public void addMovie(T movie) {
        movieList.add(movie);
    }

    // Ham bo tro: Tim phim theo ID
    public T findById(int id) {
        for (T movie : movieList) {
            if (movie.getId() == id) {
                return movie;
            }
        }
        return null;
    }

    // 2. Xoa phim theo ID
    public boolean deleteMovie(int id) {
        T movie = findById(id);
        if (movie != null) {
            movieList.remove(movie);
            return true;
        }
        return false;
    }

    // 3. Tim kiem phim theo ten (chua tu khoa, khong phan biet hoa thuong)
    public List<T> searchByTitle(String title) {
        List<T> result = new ArrayList<>();
        for (T movie : movieList) {
            if (movie.getTitle().toLowerCase().contains(title.toLowerCase())) {
                result.add(movie);
            }
        }
        return result;
    }

    // 4. Loc phim theo rating toi thieu
    public List<T> filterByRating(double minRating) {
        List<T> result = new ArrayList<>();
        for (T movie : movieList) {
            if (movie.getRating() > minRating) {
                result.add(movie);
            }
        }
        return result;
    }
}