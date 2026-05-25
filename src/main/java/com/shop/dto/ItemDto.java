package com.shop.dto;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.Lob;
import java.time.LocalDateTime;

@Getter
@Setter
public class ItemDto {

    private Long id;

    private String itemNm; // 카페이름

    private String price; // 번호

    private String itemDetail; // 카페 상세 설명

    private String requests; // 한줄평

    private String stockNumber; // 오픈 시간

    private LocalDateTime regTime; // 등록 시간

    private LocalDateTime updateTime; // 수정 후 시간

    private String placesLa; // 위도

    private String placesMa; // 경도
}