package com.sysnormal.data.basic_data_model.entities.logistic.logisticLog;

import com.sysnormal.data.basic_data_model.entities.BaseBasicEntity;
import com.sysnormal.data.basic_data_model.entities.database.tables.Tables;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Entity class
 */
@Entity
@Getter
@Setter
@Table(
        name = "logistic_logs"
)
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
public class LogisticLog extends BaseBasicEntity<LogisticLog> {

    @Column(name = "table_ref_id", nullable = false)
    private Long tableRefId;

    @Column(name = "record_ref_id", nullable = false)
    private Long recordRefId;

    @Column(name = "operation", length = 127, nullable = false)
    @ColumnDefault("'UPDATE'")
    private String operation = "UPDATE";

    @Column(name = "json_object", length = Integer.MAX_VALUE)
    private String jsonObject;

    @Column(name = "column_name", length = 127)
    private String columnName;

    @Column(name = "old_value", length = Integer.MAX_VALUE)
    private String oldValue;

    @Column(name = "new_value", length = Integer.MAX_VALUE)
    private String newValue;

    @Column(name = "latitude", precision = 38, scale = 10)
    private BigDecimal latitude;

    @Column(name = "longitude", precision = 38, scale = 10)
    private BigDecimal longitude;

    @Column(name = "notes", length = Integer.MAX_VALUE)
    private String notes;

    /**
     * Quando aconteceu, pelo relógio do aparelho. O {@code created_at} é a chegada ao
     * servidor, que pode ser horas depois quando o motorista fica sem sinal. Nulo nos
     * logs gravados antes de 2026-11 e nos que vêm do OIIS/server.
     */
    @Column(name = "occurred_at")
    private LocalDateTime occurredAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "table_ref_id", insertable = false, updatable = false)
    private Tables tableRef;
}