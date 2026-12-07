package lessons;

public enum Difficulty {
    EASY(1),
    MEDIUM(2),
    HARD(3);
    private  final int difficultyLevel;

    Difficulty(int difficultyLevel) {
        this.difficultyLevel = difficultyLevel;
    }
    public int getDifficultyLevel(){
        return this.difficultyLevel;
    }
}

