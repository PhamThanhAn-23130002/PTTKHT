package Model;

public class Seat {
    private String id;
    private String type; // Thường, VIP
    private String status; // Trống, Đang giữ, Đã bán

    public Seat(String id, String type, String status) {
        this.id = id;
        this.type = type;
        this.status = status;
    }

    public boolean isAvailable() {
        return this.status.equals("Trống");
    }

    public boolean markAsHold() {
        if (isAvailable()) {
            this.status = "Đang giữ";
            return true;
        }
        return false;
    }

    public boolean markAsSold() {
        if (this.status.equals("Đang giữ")) {
            this.status = "Đã bán";
            return true;
        }
        return false;
    }

    public boolean markAsEmpty() {
        if (this.status.equals("Đang giữ")) {
            this.status = "Trống";
            return true;
        }
        return false;
    }

    public String getId() { return id; }
    public String getStatus() { return status; }
}