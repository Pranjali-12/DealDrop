package project.dealdrop.dto;

import java.time.LocalDateTime;

import lombok.Data;
import project.dealdrop.type.AuctionStatus;

@Data
public class GetAuctionResponseDto {
    private Long id;
    private String title;
    private String description;
    private AuctionStatus status;
    private Double startingPrice;
    private Double currentPrice;
    private Integer bidCount;
    private String seller;
    private String highestBidder;
    private String winner;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
}
