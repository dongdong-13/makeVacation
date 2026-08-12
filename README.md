# LeaveApp MVP

Kotlin + Jetpack Compose + Material 3 기반 소규모 사업장 휴가 신청/승인 앱의 시작 프로젝트입니다.

## 포함된 화면
- 직원 홈
- 휴가 신청
- 관리자 승인
- 관리자 휴가 정책 설정

## 현재 상태
데이터는 InMemoryLeaveRepository 예시만 포함되어 있습니다. 다음 단계에서 Supabase Auth/PostgreSQL 연결을 추가하면 됩니다.

## 권장 다음 작업
1. Android Studio에서 프로젝트 열기
2. Gradle Sync
3. 에뮬레이터/실기기 실행
4. Supabase 프로젝트 생성
5. companies / profiles / leave_policies / leave_requests / leave_balances 테이블 연결
6. 관리자/직원 역할별 Navigation 분리
