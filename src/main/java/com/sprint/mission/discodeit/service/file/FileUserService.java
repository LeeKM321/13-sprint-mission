package com.sprint.mission.discodeit.service.file;

import com.sprint.mission.discodeit.entity.User;
import com.sprint.mission.discodeit.service.UserService;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class FileUserService implements UserService {
    // 파일명은 요구사항에 자유롭게 지정 가능 (예: users.dat 또는 users.ser)
    private static final String FILE_PATH = "users.dat";

    /**
     * 파일에서 전체 유저 리스트를 역직렬화하여 읽어오는 메소드
     */
    @SuppressWarnings("unchecked")
    private List<User> loadUsers() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            return new ArrayList<>(); // 파일이 최초에 없으면 빈 리스트 반환
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<User>) ois.readObject();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    /**
     * 유저 리스트를 파일에 직렬화하여 저장하는 메소드
     */
    private void saveUsers(List<User> users) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_PATH))) {
            oos.writeObject(users);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // [C] 생성: 인터페이스 규격에 맞춰 User 객체를 직접 받음
    @Override
    public User create(User user) {
        List<User> users = loadUsers();
        users.add(user);
        saveUsers(users);
        return user;
    }

    // [R] 단건 조회: UUID 기반으로 조회
    @Override
    public User read(UUID id) {
        List<User> users = loadUsers();
        for (User user : users) {
            if (user.getId().equals(id)) {
                return user;
            }
        }
        return null; // 찾지 못하면 null 반환
    }

    // [R] 전체 조회: 인터페이스 규격 명칭인 readAll 사용
    @Override
    public List<User> readAll() {
        return loadUsers();
    }

    // [U] 수정: 인터페이스 규격(UUID, String) 및 엔티티 내 update() 활용
    @Override
    public User update(UUID id, String name) {
        List<User> users = loadUsers();
        User updatedUser = null;

        for (User user : users) {
            if (user.getId().equals(id)) {
                user.update(name); // 엔티티의 update() 호출 -> name 변경 및 updatedAt 자동 갱신
                updatedUser = user;
                break;
            }
        }

        if (updatedUser != null) {
            saveUsers(users); // 변경 사항이 있을 때만 파일에 다시 저장
        }
        return updatedUser;
    }

    // [D] 삭제: 인터페이스 규격에 맞게 UUID를 받고 delete 명칭 사용
    @Override
    public void delete(UUID id) {
        List<User> users = loadUsers();
        // 리스트에서 해당 UUID를 가진 유저 삭제 시도
        boolean removed = users.removeIf(user -> user.getId().equals(id));

        if (removed) {
            saveUsers(users); // 삭제 성공 시 파일 최신화
        }
    }
}