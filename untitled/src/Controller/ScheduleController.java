package Controller;

import Model.Movie;
import Model.MovieScreening;
import Model.Room;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class ScheduleController {
    private  Movie movie;
    private Room room;
    private MovieScreening screening;
    public boolean createSchedule(String movieId, String roomId, String startTimeStr) {
        String regex = "^\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}$";

        if (startTimeStr == null || !startTimeStr.matches(regex)) {
            System.out.println("Sai định dạng thời gian yyyy-MM-dd HH:mm");
            return false;
        }

        Movie mov = movie.getMovieById(movieId);
        if (mov == null) {
            System.out.println("Mã phim không tồn tại!");
            return false;
        }

        Room rm = room.getRoomById(roomId);
        if (rm == null || !rm.isAvailable()) {
            System.out.println("Phòng chiếu không khả dụng");
            return false;
        }

        boolean isConflict = screening.checkConflictByString(roomId, startTimeStr);
        if (isConflict) {
            System.out.println("Phòng " + roomId + " đã có suất chiếu vào đúng thời điểm này");
            return false;
        }

        MovieScreening newScreening = new MovieScreening(movieId, roomId, startTimeStr);
        screening.addScreening(newScreening);

        return true;
    }
}
