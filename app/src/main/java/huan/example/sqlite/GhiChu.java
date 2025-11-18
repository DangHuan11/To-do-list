package huan.example.sqlite;
public class GhiChu {
    public int id;
    public String text;
    public int status; // 0 = chưa xong, 1 = hoàn thành

    public GhiChu(int id, String text, int status) {
        this.id = id;
        this.text = text;
        this.status = status;
    }
}
