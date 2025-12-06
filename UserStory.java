public class UserStory {

  private Team[] teams;

  public UserStory(String teamsFile, String beforeFile, String afterFile) {
    this.teams = createTeams(teamsFile, beforeFile, afterFile);
  }

  public Team[] createTeams(String teamsFile, String beforeFile, String afterFile) {
    String[] names = FileReader.toStringArray(teamsFile);
    double[] before = FileReader.toDoubleArray(beforeFile);
    double[] after = FileReader.toDoubleArray(afterFile);

  // 1D array for the teams points before and after
    Team[] arr = new Team[names.length];

    for (int i = 0; i < names.length; i++) {
      arr[i] = new Team(names[i], before[i], after[i]);
    }

    return arr;
  }
// Gets the biggest increase in points from the team with the biggest difference
  public Team getBiggestIncrease() {
    Team best = teams[0];
    for (Team t : teams) {
      if (t.getChange() > best.getChange()) {
        best = t;
      }
    }
    return best;
  }

// to string method to get the world cup teams
  public String toString() {
    String result = "World Cup Teams:\n";
    for (Team t : teams) {
      result += t + "\n";
    }
    return result;
  }
}
