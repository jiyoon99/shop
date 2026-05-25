package com.shop.dto;

import com.shop.constant.ItemSellStatus;
import com.shop.entity.Item;
import lombok.Getter;
import lombok.Setter;
import org.modelmapper.ModelMapper;

import javax.persistence.Lob;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class ItemFormDto {

    private Long id;

    @NotBlank(message = "카페명은 필수 입력 값입니다.")
    private String itemNm;

    @NotNull(message = "카페 번호는 필수 입력 값입니다.")
    private String price;

    @NotBlank(message = "카페 상세내용은 필수 입력 값입니다.")
    private String itemDetail;

    private String requests; // 한줄평

    @NotNull(message = "카페 오픈 시간은 필수 입력 값입니다.")
    private String stockNumber;

    private ItemSellStatus itemSellStatus;

    private String placesLa; // 위도

    private String placesMa; // 경도

    private List<ItemImgDto> itemImgDtoList = new ArrayList<>(); //상품 이미지 정보

    private List<Long> itemImgIds = new ArrayList<>(); //상품 이미지 아이디 수정용
    private static ModelMapper modelMapper = new ModelMapper();



    public Item createItem(){
        return modelMapper.map(this, Item.class); // ItemFormDto -> Item 연결
    }
    public static ItemFormDto of(Item item){

        return modelMapper.map(item, ItemFormDto.class); // Item -> ItemFormDto 연결
    }
}
