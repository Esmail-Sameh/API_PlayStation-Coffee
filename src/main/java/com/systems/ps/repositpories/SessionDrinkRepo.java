package com.systems.ps.repositpories;

import com.systems.ps.entities.SessionDrink;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface SessionDrinkRepo extends JpaRepository<SessionDrink, UUID> {

//    @Query("SELECT sd FROM SessionDrink sd WHERE sd.sessionId = :sessionId")
//    List<SessionDrink> findBySession(@Param("sessionId") UUID sessionId);

    List<SessionDrink> findBySessionId(UUID sessionId);


}
