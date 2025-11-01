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

    private static List<Integer> parseNumbers(String input) {
        String[] tokens = input.split(",");
        List<Integer> numbers = new ArrayList<>();
        for (String token : tokens) {
            numbers.add(Integer.parseInt(token.trim()));
        }
        return numbers;
    }

    private static void printResult(List<Lotto> lottoList, List<Integer> winningNumbers, int bonus) {
        Map<Integer, Integer> result = new HashMap<>();

        for (Lotto lotto : lottoList) {
            int match = lotto.countMatch(winningNumbers);
            boolean hasBonus = lotto.hasBonus(bonus);
            int rank = getRank(match, hasBonus);
            if (rank != 0) {
                result.put(rank, result.getOrDefault(rank, 0) + 1);
            }
        }

        System.out.println("\n당첨 통계\n---");
        printStatistics(result, lottoList.size());
    }

    private static int getRank(int match, boolean hasBonus) {
        if (match == 6) return 1;
        if (match == 5 && hasBonus) return 2;
        if (match == 5) return 3;
        if (match == 4) return 4;
        if (match == 3) return 5;
        return 0;
    }

    private static void printStatistics(Map<Integer, Integer> result, int totalCount) {
        System.out.println("3개 일치 (5,000원) - " + result.getOrDefault(5, 0) + "개");
        System.out.println("4개 일치 (50,000원) - " + result.getOrDefault(4, 0) + "개");
        System.out.println("5개 일치 (1,500,000원) - " + result.getOrDefault(3, 0) + "개");
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + result.getOrDefault(2, 0) + "개");
        System.out.println("6개 일치 (2,000,000,000원) - " + result.getOrDefault(1, 0) + "개");
    }
}
