//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.emergencia.repository;

import com.emergencia.model.EstacionMonitoreo;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EstacionMonitoreoRepository extends JpaRepository<EstacionMonitoreo, Long> {
    List<EstacionMonitoreo> findByZonaId(Long zonaId);
}
