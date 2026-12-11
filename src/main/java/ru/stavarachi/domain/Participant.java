package ru.stavarachi.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@ToString
public class Participant {
    private Long chatId;
    private String username;
    private Long recipientId;
    private String recipientUsername;
}
