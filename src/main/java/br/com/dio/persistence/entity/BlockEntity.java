package br.com.dio.persistence.entity;

import java.time.OffsetDateTime;

public class BlockEntity {
    private long id;
    private OffsetDateTime blockedAt;
    private String blockReason;
    private OffsetDateTime unblockedAt;
    private String unblockReason;
}
