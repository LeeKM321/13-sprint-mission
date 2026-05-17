package com.sprint.mission.discodeit.repository.jcf;

import com.sprint.mission.discodeit.entity.Message;
import com.sprint.mission.discodeit.repository.MessageRepository;

import java.util.*;

public class JCFMessageRepository implements MessageRepository {
    // Java Collections Framework(Map)를 활용한 final 데이터 필드
    private final Map<UUID, Message> data;

    // 생성자에서 초기화
    public JCFMessageRepository() {
        this.data = new HashMap<>();
    }

    @Override
    public Message create(Message message) {
        data.put(message.getId(), message);
        return message;
    }

    @Override
    public Message read(UUID id) {
        return data.get(id);
    }

    @Override
    public List<Message> readAll() {
        return new ArrayList<>(data.values());
    }

    @Override
    public Message update(UUID id, String content) {
        Message message = data.get(id);
        if (message != null) {
            message.update(content); // Message 엔티티 내부의 내용 변경 및 시간 갱신 로직 호출
        }
        return message;
    }

    @Override
    public void delete(UUID id) {
        data.remove(id);
    }
}