package lotto.view;

import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.List;

public class LottoInputView {

    public static int inputMoney() {
        System.out.println("구입금액을 입력해 주세요.");
        return parseInt(Console.readLine(), "[ERROR] 숫자를 입력해야 합니다.");
    }

    public static List<Integer> inputWinningNumbers() {
        System.out.println("당첨 번호를 입력해 주세요.");
        return parseNumbers(Console.readLine());
    }

    public static int inputBonusNumber() {
        System.out.println("보너스 번호를 입력해 주세요.");
        return parseInt(Console.readLine(), "[ERROR] 숫자를 입력해야 합니다.");
    }

    private static int parseInt(String input, String errorMessage) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(errorMessage);
        }
    }

    private static List<Integer> parseNumbers(String input) {
        try {
            String[] tokens = input.split(",");
            List<Integer> numbers = new ArrayList<>();
            for (String token : tokens) {
                numbers.add(Integer.parseInt(token.trim()));
            }
            return numbers;
        } catch (Exception e) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호 형식이 잘못되었습니다.");
        }
    }
}
