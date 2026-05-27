package com.interview.excercise.repository.login;

import com.interview.excercise.core.domain.Player;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlayerRepository extends JpaRepository<Player, Integer> {
}
