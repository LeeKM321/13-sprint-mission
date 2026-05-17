package com.sprint.mission.discodeit.repository;

import com.sprint.mission.discodeit.entity.Channel;

import java.util.List;
import java.util.UUID;

public interface ChannelRepository {
    Channel create(Channel channel);        // 생성
    Channel read(UUID id);                  // 단일 조회
    List<Channel> readAll();                // 전체 조회
    Channel update(UUID id, String name);   // 수정
    void delete(UUID id);                   // 삭제
}
