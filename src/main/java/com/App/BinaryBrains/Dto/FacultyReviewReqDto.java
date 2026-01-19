package com.App.BinaryBrains.Dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
public class FacultyReviewReqDto {
    private Long userId;
    private int rating;
    private String commnet;
}
