package org.example.bai2ss09.entity;


import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class DiscountRequest {

    private String userId;
    private String code;

}