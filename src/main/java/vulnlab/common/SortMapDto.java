package vulnlab.common;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import java.util.Map;

/** Tri par Map (forme de MeterSphere) : la CLÉ (colonne) est contrainte sur son type, la valeur seulement comparée. */
public class SortMapDto {
    private Map<@Valid @Pattern(regexp = "^[A-Za-z]+$") String, @Valid @NotBlank String> sort;
    /** Même forme sans contrainte : la clé arrive telle quelle dans le SQL. */
    private Map<String, String> free;

    public String getSortString() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : sort.entrySet()) {
            sb.append(entry.getKey()).append(' ').append("desc".equalsIgnoreCase(entry.getValue()) ? "desc" : "asc").append(',');
        }
        return sb.substring(0, sb.length() - 1);
    }

    public String getFreeString() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : free.entrySet()) {
            sb.append(entry.getKey()).append(' ').append("desc".equalsIgnoreCase(entry.getValue()) ? "desc" : "asc").append(',');
        }
        return sb.substring(0, sb.length() - 1);
    }

    public Map<String, String> getSort() { return sort; }
    public void setSort(Map<String, String> sort) { this.sort = sort; }
    public Map<String, String> getFree() { return free; }
    public void setFree(Map<String, String> free) { this.free = free; }
}
