package com.example.precourse.Discount;

import com.example.precourse.AppConfig;
import com.example.precourse.Movie.Movie;
import com.example.precourse.Theater.Theater;
import com.example.precourse.User.User;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

/*
* 무비데이, 시간 조건 모두 만족하는 경우
* 할인 테스트
*/

class DiscountPolicyTest {

    private User user;
    private Movie movie;
    private Theater theater;

    @BeforeEach
    public void beforeEach() {
        AppConfig appConfig = new AppConfig();

    }
}