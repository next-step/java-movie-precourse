# java-movie-precourse
## 구현 기능 목록
1. 유저 관리
2. 영화 관리
3. 상영관 관리
4. 좌석 관리
5. 상영 관리
6. 예약 관리
7. 할인 정책
8. 예외 처리
## 구현 전략
1. 데이터 구조
 - 메모리 기반 저장소에 관리
 - 각 레포지토리는 인터페이스와 메모리 구현체로 작성
2. 클래스 설계
 - Movie: 영화 정보
 - Schedule: 상영 일정
 - User: 회원
 - Reservation: 예매 정보
 - DiscountPolicy: 할인 정책
3. 레포지토리 역할
 - UserRepository: 회원 CRUD
 - MovieRepository: 영화 CRUD
 - ScheduleRepository: 상영 정보 CRUD
 - ReservationRepository: 예매 CRUD
4. 확장 고려
