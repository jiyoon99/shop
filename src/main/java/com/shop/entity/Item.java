package com.shop.entity;

import com.shop.constant.ItemSellStatus;
import com.shop.dto.ItemFormDto;
import com.shop.exception.OutOfStockException;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "item")
@Getter
@Setter
@ToString
public class Item extends BaseEntity {
    @Id //기본키
    @Column(name="item_id")
    @GeneratedValue(strategy = GenerationType.AUTO) // 자동을 1씩 증가
    private Long id; // 상품코드

    @Column(nullable = false, length = 50)
    private String itemNm; // 카페명

    @Column(name="price", nullable = false)
    private String price; // 번호

    @Column(nullable = false)
    private String stockNumber; // 오픈 시간

    @Lob
    @Column(nullable = false)
    private String itemDetail; // 카페 상세 설명

    @Lob
    private String requests; // 한줄평

    @Enumerated(EnumType.STRING)
    private ItemSellStatus itemSellStatus; // 상품 판매 상태

    @Lob
    private String placesLa; // 위도

    @Lob
    private String placesMa; // 경도

    @ManyToMany
    @JoinTable(
            name = "member_item",
            joinColumns = @JoinColumn(name = "member_id"),
            inverseJoinColumns = @JoinColumn(name = "item_id")
    )
    private List<Member> member;


    public void updateItem(ItemFormDto itemFormDto){
        this.itemNm = itemFormDto.getItemNm();
        this.price = itemFormDto.getPrice();
        this.requests = itemFormDto.getRequests();
        this.stockNumber = itemFormDto.getStockNumber();
        this.itemDetail = itemFormDto.getItemDetail();
        this.itemSellStatus = itemFormDto.getItemSellStatus();
        this.placesLa = itemFormDto.getPlacesLa();
        this.placesMa = itemFormDto.getPlacesMa();
    }

    public void addStock(int stockNumber){
        this.stockNumber += stockNumber;
    }

}
