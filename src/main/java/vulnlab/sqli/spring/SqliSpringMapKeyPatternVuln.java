package vulnlab.sqli.spring;

import java.util.List;
import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import vulnlab.common.SortMapDto;

/** Même tri par Map sans contrainte sur la clé : injection dans ORDER BY. */
@RestController
public class SqliSpringMapKeyPatternVuln {
    private final JdbcTemplate jdbcTemplate;

    public SqliSpringMapKeyPatternVuln(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @PostMapping("/sqli/mapkeypatternvuln")
    public List<Map<String, Object>> handle(@Validated @RequestBody SortMapDto request) {
        return jdbcTemplate.queryForList("SELECT * FROM products ORDER BY " + request.getFreeString());
    }
}
