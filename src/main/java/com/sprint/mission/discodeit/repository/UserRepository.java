package com.sprint.mission.discodeit.repository;

import com.sprint.mission.discodeit.entity.User;

import java.util.List;
import java.util.UUID;

public interface UserRepository {
    User create(User user);              // 생성
    User read(UUID id);                  // 단일 조회
    List<User> readAll();                // 전체 조회
    User update(UUID id, String name);   // 수정
    void delete(UUID id);                // 삭제
}
