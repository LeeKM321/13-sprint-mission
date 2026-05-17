package com.sprint.mission.discodeit.service.file;

import com.sprint.mission.discodeit.entity.Message;
import com.sprint.mission.discodeit.service.MessageService;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class FileMessageService implements MessageService {
    private static final String FILE_PATH = "messages.dat";

    /**
     * 파일에서 전체 메시지 리스트를 역직렬화하여 읽어오는 메소드
     */
    @SuppressWarnings("unchecked")
    private List<Message> loadMessages() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<Message>) ois.readObject();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    /**
     * 메시지 리스트를 파일에 직렬화하여 저장하는 메소드
     */
    private void saveMessages(List<Message> messages) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_PATH))) {
            oos.writeObject(messages);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public Message create(Message message) {
        List<Message> messages = loadMessages();
        messages.add(message);
        saveMessages(messages);
        return message;
    }

    @Override
    public Message read(UUID id) {
        List<Message> messages = loadMessages();
        for (Message message : messages) {
            if (message.getId().equals(id)) {
                return message;
            }
        }
        return null;
    }

    @Override
    public List<Message> readAll() {
        return loadMessages();
    }

    @Override
    public Message update(UUID id, String content) {
        List<Message> messages = loadMessages();
        Message updatedMessage = null;

        for (Message message : messages) {
            if (message.getId().equals(id)) {
                message.update(content); // Message 엔티티의 내용 수정 및 updatedAt 갱신 메소드 호출
                updatedMessage = message;
                break;
            }
        }

        if (updatedMessage != null) {
            saveMessages(messages);
        }
        return updatedMessage;
    }

    @Override
    public void delete(UUID id) {
        List<Message> messages = loadMessages();
        boolean removed = messages.removeIf(message -> message.getId().equals(id));

        if (removed) {
            saveMessages(messages);
        }
    }
}