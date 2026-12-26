package com.viperShuttle.max.entity;


import com.viperShuttle.max.entity.enums.MessageRole;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ChatMessages {
    Long id  ;
    ChatSession chatSession ;

    String content ;

    MessageRole role ;

    String toolCalls ; // JSON Array of Tools Called

    Integer tokenUsed ;

    Instant createdAt ;

}
