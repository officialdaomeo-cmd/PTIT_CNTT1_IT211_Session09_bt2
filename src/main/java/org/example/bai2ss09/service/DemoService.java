package org.example.bai2ss09.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class DemoService {

    public String applyDiscount(String userId, String code) {

        if (code.equals("VIP")) {

            log.info("Áp dụng thành công cho user: {}", userId);

            return "Áp dụng mã giảm giá thành công";

        } else if (code.equals("EXPIRED")) {

            log.warn("Mã giảm giá đã hết hạn: {}", code);

            return "Mã giảm giá đã hết hạn";

        } else {

            log.error("Lỗi mất kết nối DB khi check mã: {}", code);

            return "Lỗi hệ thống";

        }

    }

}