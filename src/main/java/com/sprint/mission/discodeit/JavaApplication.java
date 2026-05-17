package com.sprint.mission.discodeit;

import com.sprint.mission.discodeit.entity.Channel;
import com.sprint.mission.discodeit.entity.Message;
import com.sprint.mission.discodeit.entity.User;
// 1. 사용할 인터페이스와 File 서비스 임포트
import com.sprint.mission.discodeit.service.UserService;
import com.sprint.mission.discodeit.service.ChannelService;
import com.sprint.mission.discodeit.service.MessageService;
import com.sprint.mission.discodeit.service.file.FileUserService;
import com.sprint.mission.discodeit.service.file.FileChannelService;
import com.sprint.mission.discodeit.service.file.FileMessageService;

public class JavaApplication {
    public static void main(String[] args) {
        // ⭐️ 서비스 구현체를 인터페이스 타입으로 선언하고 File*Service로 생성합니다.
        UserService userService = new FileUserService();
        ChannelService channelService = new FileChannelService();
        MessageService messageService = new FileMessageService();

        System.out.println("=== [File 기반 CRUD 테스트 시작] ===");

        // 등록 (이제 실행 시점에 프로젝트 폴더 내에 .dat 파일들이 생성됩니다)
        User user1 = new User("코드잇");
        userService.create(user1);
        Channel channel1 = new Channel("서울");
        channelService.create(channel1);
        Message message1 = new Message("안녕");
        messageService.create(message1);

        // 조회(단건)
        User foundUser = userService.read(user1.getId());
        System.out.println("조회결과 유저: " + foundUser.getName());
        Channel foundChannel = channelService.read(channel1.getId());
        System.out.println("조회결과 채널: " + foundChannel.getName());
        Message foundMessage = messageService.read(message1.getId());
        System.out.println("조회결과 메시지: " + foundMessage.getContent());

        // 조회(전체)
        System.out.println("\n--- 모든 유저 목록 ---");
        for (User u : userService.readAll()) {
            System.out.println("- " + u.getName());
        }
        System.out.println("--- 모든 채널 목록 ---");
        for (Channel c : channelService.readAll()) {
            System.out.println("- " + c.getName());
        }
        System.out.println("--- 모든 대화 목록 ---");
        for (Message m : messageService.readAll()) {
            System.out.println("- " + m.getContent());
        }

        // 수정
        System.out.println("\n=== 데이터 수정 ===");
        userService.update(user1.getId(), "코드댓");
        channelService.update(channel1.getId(), "부산");
        messageService.update(message1.getId(), "방가");

        // 수정된 데이터 조회
        User updatedUser = userService.read(user1.getId());

        if (updatedUser != null) {
            System.out.println("수정된 유저: " + updatedUser.getName() + " (수정시간: " + updatedUser.getUpdatedAt() + ")");
        } else {
            System.out.println("수정된 유저를 찾을 수 없습니다.");
        }

        Channel updateChannel = channelService.read(channel1.getId());
        System.out.println("수정된 채널: " + updateChannel.getName());
        Message updateMessage = messageService.read(message1.getId());
        System.out.println("수정된 대화: " + updateMessage.getContent());

        // 삭제 테스트를 확인하고 싶다면 아래 주석을 해제하세요.
        /*
        System.out.println("\n=== 데이터 삭제 ===");
        userService.delete(user1.getId());
        channelService.delete(channel1.getId());
        messageService.delete(message1.getId());

        // 삭제 후 조회
        User delete1 = userService.read(user1.getId());
        System.out.println("유저 삭제 여부: " + (delete1 == null ? "삭제 완료" : "삭제 실패"));
        Channel delete2 = channelService.read(channel1.getId());
        System.out.println("채널 삭제 여부: " + (delete2 == null ? "삭제 완료" : "삭제 실패"));
        Message delete3 = messageService.read(message1.getId());
        System.out.println("메시지 삭제 여부: " + (delete3 == null ? "삭제 완료" : "삭제 실패"));
        */
    }
}