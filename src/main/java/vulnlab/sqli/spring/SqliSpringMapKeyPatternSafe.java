package vulnlab.sqli.spring;

import java.util.List;
import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import vulnlab.common.SortMapDto;

/** Clé de Map contrainte sur son type (Map<@Pattern("^[A-Za-z]+$") String, ...>) et @Validated : sûr. */
@RestController
public class SqliSpringMapKeyPatternSafe {
    private final JdbcTemplate jdbcTemplate;

    public SqliSpringMapKeyPatternSafe(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @PostMapping("/sqli/mapkeypatternsafe")
    public List<Map<String, Object>> handle(@Validated @RequestBody SortMapDto request) {
        return jdbcTemplate.queryForList("SELECT * FROM products ORDER BY " + request.getSortString());
    }
}
