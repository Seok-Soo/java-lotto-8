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

        System.out.println("당첨 번호를 입력해 주세요.");
        List<Integer> winningNumbers = parseNumbers(Console.readLine());

        System.out.println("보너스 번호를 입력해 주세요.");
        int bonus = Integer.parseInt(Console.readLine());

        printResult(lottoList, winningNumbers, bonus);


        // TODO: 프로그램 구현
    }

    private static void validateMoney(int money) {
        if (money % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1000원 단위여야 합니다.");
        }
    }

    private static List<Integer> parseNumbers(String input) {
        String[] tokens = input.split(",");
        List<Integer> numbers = new ArrayList<>();
        for (String token : tokens) {
            numbers.add(Integer.parseInt(token.trim()));
        }
        return numbers;
    }

    private static void printResult(List<Lotto> lottoList, List<Integer> winningNumbers, int bonus) {
        Map<Rank, Integer> result = new EnumMap<>(Rank.class);

        for (Lotto lotto : lottoList) {
            int match = lotto.countMatch(winningNumbers);
            boolean hasBonus = lotto.hasBonus(bonus);
            Rank rank = Rank.valueOf(match, hasBonus);
            result.put(rank, result.getOrDefault(rank, 0) + 1);
        }

        System.out.println("\n당첨 통계\n---");
        printStatistics(result);
    }



    private static void printStatistics(Map<Rank, Integer> result) {
        for (Rank rank : Rank.values()) {
            if (rank == Rank.NONE) continue;
            System.out.printf("%s - %d개%n", rank.getMessage(), result.getOrDefault(rank, 0));
        }
    }
}
