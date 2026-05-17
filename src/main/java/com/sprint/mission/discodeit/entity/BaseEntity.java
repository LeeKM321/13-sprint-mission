package com.sprint.mission.discodeit.entity;

import java.io.Serializable;
import java.util.UUID;

public class BaseEntity implements Serializable {

    private final UUID id;
    private final Long createdAt; // 💡 createAt -> createdAt 으로 수정
    private Long updatedAt;       // 💡 updateAt -> updatedAt 으로 수정

    private static final long serialVersionUID = 1L;

    public BaseEntity() {
        this.id = UUID.randomUUID();
        this.createdAt = System.currentTimeMillis();
        this.updatedAt = createdAt;
    }

    protected void touch() {
        this.updatedAt = System.currentTimeMillis();
    }

    public UUID getId() {
        return id;
    }

    // 💡 메소드명 수정
    public Long getCreatedAt() {
        return createdAt;
    }

    // 💡 메소드명 수정 (이제 JavaApplication의 오류가 사라집니다)
    public Long getUpdatedAt() {
        return updatedAt;
    }
}