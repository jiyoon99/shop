package com.shop.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CartDetailDto {
    private Long cartItemId; // 즐겨찾기 상품 아이디
    private String itemNm; // 카페명
    private String price; // 카페 번호
    //private int count; // 수량 필요 없는디
    private String imgUrl; // 상품이미지 경로

    private String requests; // 한줄평

    public CartDetailDto(Long cartItemId, String itemNm, String price, String imgUrl, String requests){
        this.cartItemId = cartItemId;
        this.itemNm = itemNm;
        this.price = price;
        this.imgUrl = imgUrl;
        this.requests = requests;
        //this.count = count;
    }
}
