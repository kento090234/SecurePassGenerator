import java.util.Random;

public class PasswordGenerator {

    private static final String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";
    private static final String DIGITS = "0123456789";

    public static void main(String[] args) {

        String character = LOWERCASE + DIGITS;
        Random random = new Random();

        StringBuilder password = new StringBuilder();

        // 小文字を1文字追加
        password.append(
                LOWERCASE.charAt(random.nextInt(LOWERCASE.length()))
        );

        // 数字を1文字追加
        password.append(
                DIGITS.charAt(random.nextInt(DIGITS.length()))
        );

        // 残り6文字追加
        for (int i = 0; i < 6; i++) {
            char c = character.charAt(random.nextInt(character.length()));
            password.append(c);
        }

        // ===== シャッフル =====
        char[] array = password.toString().toCharArray();

        for (int i = 0; i < array.length; i++) {

            int j = random.nextInt(array.length);

            char temp = array[i];
            array[i] = array[j];
            array[j] = temp;
        }

        String result = new String(array);

        System.out.println("生成されたパスワード: " + result);

        LogWriter logWriter = new LogWriter();
        logWriter.save(result);
    }
}