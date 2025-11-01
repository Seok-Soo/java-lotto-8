package lotto;

import camp.nextstep.edu.missionutils.Console;
import java.util.*;

public class Application {
    public static void main(String[] args) {
        System.out.println("구입금액을 입력해 주세요.");
        int money = Integer.parseInt(Console.readLine());
        validateMoney(money);

        int count = money / 1000;
        System.out.println(count + "개를 구매했습니다.");

        List<Lotto> lottoList = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            Lotto lotto = Lotto.generate();
            lottoList.add(lotto);
            System.out.println(lotto);
        }

        System.out.println("\n당첨 번호를 입력해 주세요.");
        List<Integer> winningNumbers = parseNumbers(Console.readLine());

        System.out.println("\n보너스 번호를 입력해 주세요.");
        int bonus = Integer.parseInt(Console.readLine());

        printResult(lottoList, winningNumbers, bonus);


        // TODO: 프로그램 구현
    }

    private static void validateMoney(int money) {
        if (money % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1000원 단위여야 합니다.");
        }
    }

    private static List<Integer> parseNumbers(String input){
        String[] tokens = input.split(",");
        List<Integer> numbers = new ArrayList<>();
        for(String token : tokens){
            numbers.add(Integer.parseInt(token.trim()));
        }
        return numbers;
    }

    private static void printResult(List<Lotto> lottoList, List<Integer> winningNumbers, int bonus) {
        Map<Integer, Integer> result = new HashMap<>();

        for (Lotto lotto : lottoList) {
            int match = lotto.countMatch(winningNumbers);
            boolean hasBonus = lotto.hasBonus(bonus);
            int rank = 0;
            if (rank != 0) {
                result.put(rank, result.getOrDefault(rank, 0) + 1);
            }
        }

        System.out.println("\n당첨 통계\n---");

    }
}
