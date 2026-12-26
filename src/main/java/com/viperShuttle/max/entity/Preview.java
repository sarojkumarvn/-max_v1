package com.viperShuttle.max.entity;


import com.viperShuttle.max.entity.enums.PreviewStatus;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Preview {
    Long id  ;
    Project project ;
    String nameSpace ;
    String podName ;
    String previewUrl ;

    PreviewStatus status;

    Instant startedAt ;
    Instant terminatedAt ;
    Instant updatedAt ;
}
