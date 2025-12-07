package com.ra.demo.model.DTO;

import lombok.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ExamDTO {
    private String title;
    private String description;

}
