package org.example.gamestore.repository;

import org.example.gamestore.model.Jogo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JogoRepository extends JpaRepository <Jogo, Long> {

}
