package org.rosterleague.common;

public class TeamDetailsWithPoints {
    TeamDetails team;
    int points;

    public TeamDetailsWithPoints(TeamDetails team, int points) {
        this.team = team;
        this.points = points;
    }

    public TeamDetails getTeam() {
        return team;
    }

    public void setTeam(TeamDetails team) {
        this.team = team;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public void winMatch() {
        points += 3;
    }

    public void drawMatch() {
        points++;
    }
}
