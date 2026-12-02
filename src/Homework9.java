import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Scanner;

public class Homework9 {
    public static void main(String[] args) {

        HashMap<String, String> db = new HashMap<>();

        // db.txt 파일로부터 ID와 비밀번호 읽기
        try {
            Scanner fileScanner = new Scanner(new File("db.txt"));

            while (fileScanner.hasNext()) {
                String id = fileScanner.next().trim();
                String password = fileScanner.next().trim();

                db.put(id, password);
            }

            fileScanner.close();

        } catch (FileNotFoundException e) {
            System.out.println("db.txt 파일을 찾을 수 없습니다.");
            return;
        }

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("id와 password를 입력해주세요.");

            System.out.print("id : ");
            String id = scanner.nextLine().trim();

            // 입력한 ID가 존재하지 않는 경우
            if (!db.containsKey(id)) {
                System.out.println("입력하신 id는 존재하지 않습니다. 다시 입력해주세요.");
                continue;
            }

            // ID가 존재하면 비밀번호 입력
            System.out.print("password : ");
            String password = scanner.nextLine().trim();

            // 비밀번호 확인
            if (db.get(id).equals(password)) {
                System.out.println("id와 비밀번호가 일치합니다.");
                break;
            } else {
                System.out.println("비밀번호가 일치하지 않습니다. 다시 입력해주세요.");
            }
        }

        scanner.close();
    }
}