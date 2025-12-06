public class Team {

  private String name;
  private double pointsBefore;
  private double pointsAfter;

  public Team(String name, double pointsBefore, double pointsAfter) {
    this.name = name;
    this.pointsBefore = pointsBefore;
    this.pointsAfter = pointsAfter;
  }

  // gets the name of each team
  public String getName() {
    return name;
  }
// gets the number of points before the world cup of each team
  public double getPointsBefore() {
    return pointsBefore;
  }
// gets the number of points after the world cup of each team
  public double getPointsAfter() {
    return pointsAfter;
  }
// gets the difference of the points of each team before and after the world cup
  public double getChange() {
    return pointsAfter - pointsBefore;
  }
// displays the team with the biggest difference and the amount of point they have 
  public String toString() {
    return "Team: " + name + "\n" + "Before: " + pointsBefore + "\n"  + "After: " + pointsAfter + "\n" + "Change: " + getChange() + "\n";
}
}
