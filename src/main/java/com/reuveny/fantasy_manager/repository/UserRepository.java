/**
 * @package fantasy-manager
 * @author Elad Reuveny
 */
package com.reuveny.fantasy_manager.repository;

import com.reuveny.fantasy_manager.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    @Override
    long count();

    boolean existsByEmail(String email);

    boolean existsByUserTeamName(String userTeamName);

    Optional<User> findByEmail(String email);
}
