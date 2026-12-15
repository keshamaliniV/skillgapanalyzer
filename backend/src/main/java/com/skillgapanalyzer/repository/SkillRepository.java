
package com.skillgapanalyzer.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skillgapanalyzer.entity.Skill;

public interface SkillRepository extends JpaRepository<Skill, Long> {
}
