package lotto.service;

import lotto.Lotto;
import lotto.Rank;

import java.util.*;

public class LottoService {

    public int getTicketCount(int money) {
        validateMoney(money);
        return money / 1000;
    }

    public List<Lotto> generateLottos(int count) {
        List<Lotto> lottoList = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            lottoList.add(Lotto.generate());
        }
        return lottoList;
    }

    public Map<Rank, Integer> calculateResult(List<Lotto> lottoList, List<Integer> winningNumbers, int bonus) {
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

    private void validateMoney(int money) {
        if (money < 1000 || money % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1000원 단위여야 합니다.");
        }
    }
}
