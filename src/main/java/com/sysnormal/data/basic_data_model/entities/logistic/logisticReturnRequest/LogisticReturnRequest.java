package com.sysnormal.data.basic_data_model.entities.logistic.logisticReturnRequest;

import com.sysnormal.data.basic_data_model.entities.BaseBasicEntity;
import com.sysnormal.data.basic_data_model.entities.logistic.logisticOrder.LogisticOrder;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDateTime;

/**
 * Devolução de uma nota pedida pelo motorista no app de entregas, a fazer no Winthor: total
 * (só devolve) ou parcial (devolve a nota inteira e refaz a nota com o que ficou). Uma linha por
 * nota; é a fila e o registro do resultado.
 */
@Entity
@Getter
@Setter
@Table(
        name = "logistic_return_requests",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "logistic_return_requests_u1",
                        columnNames = {"sale_transaction"}
                )
        },
        indexes = {
                @Index(name = "logistic_return_requests_i1", columnList = "request_status, next_attempt_at"),
                @Index(name = "logistic_return_requests_i2", columnList = "cargo_number")
        }
)
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
public class LogisticReturnRequest extends BaseBasicEntity<LogisticReturnRequest> {

    /** Id gerado no aparelho. */
    @Column(name = "request_uuid", length = 127, nullable = false)
    private String requestUuid;

    @Column(name = "logistic_order_id")
    private Long logisticOrderId;

    /** Carga (PCCARREG.NUMCAR). */
    @Column(name = "cargo_number", nullable = false)
    private Long cargoNumber;

    /** Nota de venda a devolver (PCNFSAID.NUMTRANSVENDA). */
    @Column(name = "sale_transaction", nullable = false)
    private Long saleTransaction;

    @Column(name = "invoice_number")
    private Long invoiceNumber;

    /** TOTAL ou PARTIAL. */
    @Column(name = "return_kind", length = 31, nullable = false)
    private String returnKind;

    /** Motivo (PCTABDEV.CODDEVOL). */
    @Column(name = "reason_code", nullable = false)
    private Long reasonCode;

    /** O que ficou com o cliente, na unidade de estoque: [{productCode, quantity}]. Vazio na total. */
    @Column(name = "kept_items", length = Integer.MAX_VALUE)
    private String keptItems;

    /** PENDING, RUNNING, DONE ou NEEDS_ATTENTION (alguém tem de resolver no Winthor). */
    @Column(name = "request_status", length = 31, nullable = false)
    @ColumnDefault("'PENDING'")
    private String requestStatus = "PENDING";

    /** A devolução já entrou no Winthor (ou pode ter entrado): dali em diante só se continua. */
    @Column(name = "return_started", nullable = false)
    @ColumnDefault("0")
    private Boolean returnStarted = false;

    @Column(name = "attempts", nullable = false)
    @ColumnDefault("0")
    private Integer attempts = 0;

    @Column(name = "next_attempt_at")
    private LocalDateTime nextAttemptAt;

    @Column(name = "last_attempt_at")
    private LocalDateTime lastAttemptAt;

    @Column(name = "finished_at")
    private LocalDateTime finishedAt;

    /** Quando o motorista confirmou, pelo relógio do aparelho. */
    @Column(name = "requested_at")
    private LocalDateTime requestedAt;

    /** O agente do SSO que pediu (o motorista). */
    @Column(name = "requester_sso_agent_id", nullable = false)
    private Long requesterSsoAgentId;

    /** O que impediu, para quem lê; nulo quando deu certo. */
    @Column(name = "result_message", length = Integer.MAX_VALUE)
    private String resultMessage;

    /** Entrada da devolução (PCNFENT.NUMTRANSENT). */
    @Column(name = "entry_transaction")
    private Long entryTransaction;

    /** Pedido que refez a nota (PCPEDC.NUMPED). */
    @Column(name = "new_order_number")
    private Long newOrderNumber;

    /** Nota nova (PCNFSAID.NUMTRANSVENDA). */
    @Column(name = "new_sale_transaction")
    private Long newSaleTransaction;

    @Column(name = "new_invoice_number")
    private Long newInvoiceNumber;

    /** A última resposta do winthor-integration-service, inteira. */
    @Column(name = "result_json", length = Integer.MAX_VALUE)
    private String resultJson;

    /** Quando alguém a deu por resolvida fora da fila; nulo na que a fila terminou. */
    @Column(name = "resolved_at")
    private LocalDateTime resolvedAt;

    /** O agente do SSO que a deu por resolvida. */
    @Column(name = "resolver_sso_agent_id")
    private Long resolverSsoAgentId;

    /** Como foi resolvida, nas palavras de quem resolveu. */
    @Column(name = "resolution_notes", length = 1000)
    private String resolutionNotes;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "logistic_order_id", insertable = false, updatable = false)
    private LogisticOrder logisticOrder;
}
