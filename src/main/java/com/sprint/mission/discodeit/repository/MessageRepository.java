package com.sprint.mission.discodeit.repository;

import com.sprint.mission.discodeit.entity.Message;

import java.util.List;
import java.util.UUID;

public interface MessageRepository {
    Message create(Message message);        // 생성
    Message read(UUID id);                  // 단일 조회
    List<Message> readAll();                // 전체 조회
    Message update(UUID id, String name);   // 수정
    void delete(UUID id);                   // 삭제
}
