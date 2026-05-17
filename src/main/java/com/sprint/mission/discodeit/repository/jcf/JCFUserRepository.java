package com.sprint.mission.discodeit.repository.jcf;

import com.sprint.mission.discodeit.entity.User;
import com.sprint.mission.discodeit.repository.UserRepository;

import java.util.*;

public class JCFUserRepository implements UserRepository {
    // Java Collections Framework(Map)를 활용한 final 데이터 필드
    private final Map<UUID, User> data;

    // 생성자에서 초기화
    public JCFUserRepository() {
        this.data = new HashMap<>();
    }

    @Override
    public User create(User user) {
        data.put(user.getId(), user);
        return user;
    }

    @Override
    public User read(UUID id) {
        return data.get(id);
    }

    @Override
    public List<User> readAll() {
        return new ArrayList<>(data.values());
    }

    @Override
    public User update(UUID id, String name) {
        User user = data.get(id);
        if (user != null) {
            user.update(name); // User 엔티티 내부의 update 로직 호출
        }
        return user;
    }

    @Override
    public void delete(UUID id) {
        data.remove(id);
    }
}