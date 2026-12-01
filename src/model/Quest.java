package model;

public class Quest {
    private String questName;
    private int xpReward;

    public Quest(String questName, int xpReward) {
        this.questName = questName;
        this.xpReward = xpReward;
    }

    public String getQuestName() { return questName; }
    public int getXpReward() { return xpReward; }
}
