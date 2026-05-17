package com.sprint.mission.discodeit.service.file;

import com.sprint.mission.discodeit.entity.Channel;
import com.sprint.mission.discodeit.service.ChannelService;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class FileChannelService implements ChannelService {
    private static final String FILE_PATH = "channels.dat";

    /**
     * 파일에서 전체 채널 리스트를 역직렬화하여 읽어오는 메소드
     */
    @SuppressWarnings("unchecked")
    private List<Channel> loadChannels() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<Channel>) ois.readObject();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    /**
     * 채널 리스트를 파일에 직렬화하여 저장하는 메소드
     */
    private void saveChannels(List<Channel> channels) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_PATH))) {
            oos.writeObject(channels);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public Channel create(Channel channel) {
        List<Channel> channels = loadChannels();
        channels.add(channel);
        saveChannels(channels);
        return channel;
    }

    @Override
    public Channel read(UUID id) {
        List<Channel> channels = loadChannels();
        for (Channel channel : channels) {
            if (channel.getId().equals(id)) {
                return channel;
            }
        }
        return null;
    }

    @Override
    public List<Channel> readAll() {
        return loadChannels();
    }

    @Override
    public Channel update(UUID id, String name) {
        List<Channel> channels = loadChannels();
        Channel updatedChannel = null;

        for (Channel channel : channels) {
            if (channel.getId().equals(id)) {
                channel.update(name); // Channel 엔티ti에 정의된 update 메소드 호출
                updatedChannel = channel;
                break;
            }
        }

        if (updatedChannel != null) {
            saveChannels(channels);
        }
        return updatedChannel;
    }

    @Override
    public void delete(UUID id) {
        List<Channel> channels = loadChannels();
        boolean removed = channels.removeIf(channel -> channel.getId().equals(id));

        if (removed) {
            saveChannels(channels);
        }
    }
}