package com.ra.demo.model.DTO;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class AnswerDTO {
    private String content;
    private boolean correct;

}
