package com.uep.wap.repository;

import com.uep.wap.model.Game; // Обязательно импортируй свою модель
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GameRepository extends JpaRepository<Game, Long> {
}