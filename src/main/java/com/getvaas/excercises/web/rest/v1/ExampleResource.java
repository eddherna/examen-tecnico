package com.getvaas.excercises.web.rest.v1;

import com.getvaas.excercises.core.domain.Fixture;
import com.getvaas.excercises.core.domain.Match;
import com.getvaas.excercises.core.domain.Player;
import com.getvaas.excercises.core.domain.Team;
import com.getvaas.excercises.core.football.MatchCoordinator;
import com.getvaas.excercises.repository.login.MatchRepository;
import com.getvaas.excercises.repository.login.TeamRepository;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api/v1/example")
public class ExampleResource {
    private MatchCoordinator matchCoordinator;
    private TeamRepository teamRepository;

    @GetMapping("/get-first-team")
    @ApiOperation(value = "Hello World", produces = "application/json")
    public ResponseEntity<?> getFirstTeam() {

        return ResponseEntity.ok(matchCoordinator.retrieveAllMatches());

    }

    @GetMapping("/get-team")
    @ApiOperation(value = "Hello World", produces = "application/json")
    public ResponseEntity<?> getTeam(@RequestAttribute(name = "teamId") Integer teamId) {

        return ResponseEntity.ok(teamRepository.findById(teamId));

    }

    @GetMapping("/save-info")
    @ApiOperation(value = "Hello World", produces = "application/json")
    public ResponseEntity<?> saveInfo(@RequestParam(name = "fixtureId") Long fixtureId,
                                      @RequestParam(name = "matchId") Long matchId,
                                      @RequestParam(name = "teamId") Long teamId,
                                      @RequestParam(name = "playerName") String playerName) {

        Fixture fixture = new Fixture();
        fixture.id = fixtureId;

        Match match = new Match();
        match.id = matchId;

        Team team = new Team();
        team.id = teamId;

        Player player = new Player();
        player.name = playerName;
        player.team = team;

        List<Player> playerList = new ArrayList<>();
        playerList.add(player);

        List<Team> teamList = new ArrayList<>();
        teamList.add(team);

        team.playerList = playerList;
        match.teamList = teamList;

        List<Match> matchList = new ArrayList<>();
        matchList.add(match);
        fixture.listaDePartidos = matchList;

        return ResponseEntity.ok(matchCoordinator.saveInfo(fixture, match, playerList, teamList));

    }

}
