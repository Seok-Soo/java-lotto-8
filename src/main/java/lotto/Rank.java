package lotto;

public enum Rank {
    FIRST(6, false, 2_000_000_000, "6개 일치 (2,000,000,000원)"),
    SECOND(5, true, 30_000_000, "5개 일치, 보너스 볼 일치 (30,000,000원)"),
    THIRD(5, false, 1_500_000, "5개 일치 (1,500,000원)"),
    FOURTH(4, false, 50_000, "4개 일치 (50,000원)"),
    FIFTH(3, false, 5_000, "3개 일치 (5,000원)"),
    NONE(0, false, 0, "");

    private final int matchCount;
    private final boolean bonus;
    private final int reward;
    private final String message;

    Rank(int matchCount, boolean bonus, int reward, String message) {
        this.matchCount = matchCount;
        this.bonus = bonus;
        this.reward = reward;
        this.message = message;
    }

    public int getReward() {
        return reward;
    }

    public String getMessage() {
        return message;
    }

    public static Rank valueOf(int matchCount, boolean hasBonus) {
        for (Rank rank : values()) {
            if (rank.matchCount == matchCount && rank.bonus == hasBonus) {
                return rank;
            }
        }
        // 보너스 없는 5개 일치 예외 처리
        if (matchCount == 5 && !hasBonus) return THIRD;
        if (matchCount == 4) return FOURTH;
        if (matchCount == 3) return FIFTH;
        if (matchCount == 6) return FIRST;
        return NONE;
    }
}
