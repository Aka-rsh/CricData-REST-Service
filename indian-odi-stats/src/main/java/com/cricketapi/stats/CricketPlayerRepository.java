package com.cricketapi.stats;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional; // Import this

@Repository
public interface CricketPlayerRepository extends JpaRepository<CricketPlayer, Integer> {
   
   @Modifying
   @Transactional
   @Query(value = "UPDATE odi_players SET span = split_part(span, '-', 1) || '-2026' WHERE span IS NOT NULL", nativeQuery = true)
   int updateSpansTo2026();
   void deleteByName(String playerName);
   
   Optional<CricketPlayer> findByName(String name);

   List<CricketPlayer> findByNameContainingIgnoreCase(String name);
}
