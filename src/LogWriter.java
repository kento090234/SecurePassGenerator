import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LogWriter {

    public void save(String password) {

        try (FileWriter writer = new FileWriter("password.txt", true)) {

            LocalDateTime now = LocalDateTime.now();

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

            String date = now.format(formatter);

            writer.write(date + " | " + password + System.lineSeparator());

        } catch (IOException e) {
            System.out.println("ファイルの保存に失敗しました。");
            e.printStackTrace();
        }
    }
}