package lotto.controller;

import lotto.Lotto;
import lotto.Rank;
import lotto.service.LottoService;
import lotto.view.LottoInputView;
import lotto.view.LottoOutputView;

import java.util.List;
import java.util.Map;

public class LottoController {
    private final LottoService lottoService = new LottoService();

    public void run() {
        int money = LottoInputView.inputMoney();
        int count = lottoService.getTicketCount(money);
        LottoOutputView.printTicketCount(count);

        List<Lotto> lottoList = lottoService.generateLottos(count);
        LottoOutputView.printLottos(lottoList);

        List<Integer> winningNumbers = LottoInputView.inputWinningNumbers();
        int bonus = LottoInputView.inputBonusNumber();

        Map<Rank, Integer> result = lottoService.calculateResult(lottoList, winningNumbers, bonus);

        LottoOutputView.printStatistics(result);
        LottoOutputView.printProfitRate(result, money);
    }
}
