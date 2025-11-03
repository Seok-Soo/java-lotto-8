package lotto.view;

import lotto.Lotto;
import lotto.Rank;

import java.util.List;
import java.util.Map;

public class LottoOutputView {

    public static void printTicketCount(int count) {
        System.out.println(count + "개를 구매했습니다.");
    }

    public static void printLottos(List<Lotto> lottoList) {
        for (Lotto lotto : lottoList) {
            System.out.println(lotto);
        }
    }

    public static void printStatistics(Map<Rank, Integer> result) {
        System.out.println("당첨 통계");
        System.out.println("---");
        for (Rank rank : Rank.values()) {
            if (rank == Rank.NONE) continue;
            System.out.printf("%s - %d개%n", rank.getMessage(), result.get(rank));
        }
    }

    public static void printProfitRate(Map<Rank, Integer> result, int money) {
        long totalReward = 0;
        for (Rank rank : Rank.values()) {
            totalReward += (long) rank.getReward() * result.get(rank);
        }
        double rate = ((double) totalReward / money) * 100;
        System.out.printf("총 수익률은 %.1f%%입니다.%n", rate);
    }
}
