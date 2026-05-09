
package com.aguacates.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.aguacates.model.Aguacate;

public interface AguacateRepository extends JpaRepository<Aguacate, Long> {

}
