package lotto;

import camp.nextstep.edu.missionutils.Console;
import java.util.*;

public class Application {
    public static void main(String[] args) {
        try {
            System.out.println("구입금액을 입력해 주세요.");
            int money = readInt(Console.readLine());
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
            int bonus = readInt(Console.readLine());

            Map<Rank, Integer> result = calculateResult(lottoList, winningNumbers, bonus);
            printStatistics(result);
            printProfitRate(result, money);
        } catch (IllegalArgumentException e) {
            // 테스트가 [ERROR] 문자열 출력을 기대하므로 예외 메시지를 출력하고 예외를 전파하지 않음
            System.out.println(e.getMessage());
        }
    }

    // ===== 입력 검증 =====
    private static int readInt(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자를 입력해야 합니다.");
        }
    }

    private static void validateMoney(int money) {
        if (money < 1000 || money % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1000원 단위여야 합니다.");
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

    // ===== 결과 계산 =====
    private static Map<Rank, Integer> calculateResult(List<Lotto> lottoList, List<Integer> winningNumbers, int bonus) {
        Map<Rank, Integer> result = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            result.put(rank, 0);
        }

        for (Lotto lotto : lottoList) {
            int match = lotto.countMatch(winningNumbers);
            boolean hasBonus = lotto.hasBonus(bonus);
            Rank rank = Rank.valueOf(match, hasBonus);
            result.put(rank, result.get(rank) + 1);
        }
        return result;
    }

    // ===== 출력 =====
    private static void printStatistics(Map<Rank, Integer> result) {
        System.out.println("당첨 통계");
        System.out.println("---");
        for (Rank rank : Rank.values()) {
            if (rank == Rank.NONE) continue;
            System.out.printf("%s - %d개%n", rank.getMessage(), result.get(rank));
        }
    }

    private static void printProfitRate(Map<Rank, Integer> result, int money) {
        long totalReward = 0;
        for (Rank rank : Rank.values()) {
            totalReward += (long) rank.getReward() * result.get(rank);
        }
        double rate = ((double) totalReward / money) * 100;
        System.out.printf("총 수익률은 %.1f%%입니다.%n", rate);
    }
}
