package com.sasy.tgccodes.repositories;

import com.sasy.tgccodes.entities.Code;
import org.springframework.data.repository.CrudRepository;
import java.util.List;

public interface CodeRepository extends CrudRepository<Code, Long> {

    List<Code> findCodeByValidity(Boolean validity);

    boolean existsByCode(String code);
}
