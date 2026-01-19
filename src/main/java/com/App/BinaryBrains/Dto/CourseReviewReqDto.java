package com.App.BinaryBrains.Dto;

import lombok.Data;

@Data
public class CourseReviewReqDto {
    private Long userId;
    private int rating;
    private String comment;
}
