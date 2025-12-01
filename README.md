## Spring Boot와 Python을 이용한 클릭율 분석 및 시각화

Spring Boot를 활용하여 사용자 클릭 이벤트를 수집하고, Python(Flask, Pandas, Matplotlib) 을 활용하여 클릭률을 분석 및 시각화하는 통합 웹 서비스입니다.

## 기술 스택
- Backend(Java) : Spring Boot, JPA/Hibernate, Gradle, Lombok, RestTemplate
- Backend(Python) : Flask, Pandas(데이터 분석), Matplotlib(시각화), mysql-connector-python
- Database : MySQL
- Frontend : Thymeleaf

## 필수 요구 사항
- JDK 17 이상
- Python 3.8 이상
- MySQL 서버 실행
- Gradle 빌드 도구 (or Maven)

## 설치 및 실행 방법
1. 데이터베이스 설정
- MySQL 데이터베이스 설정
- application.properties(.yml) 에 DB 접속 정보 설정
- LINK_MASTER 테이블에 초기 데이터 삽입
2. Python 분석 서버 실행
- Python 프로젝트 폴더로 이동 후 가상 환경 설정화
- 필요 라이브러리 설치
- database.py 파일에 MySQL 접속 정보 입력
- Flask 서버 실행

## Spring Boot 서버 실행
- IDE(IntelliJ / STS)에서 Gradle 프로젝트 로드
- Spring Boot 애플리케이션 실행

## 주요 API 엔드포인트
1. 클릭 추적 : GET /track/{linkId} : 클릭 로그를 기록하고 원본 URL로 리다이렉트
2. 분석 대시보드 : GET /analysis/dashboard : Python API를 호출하여 분석 결과를 HTML로 시각화
3. Python REST API : GET /http://localhost:5000/api/analysis/clicks : Spring Boot가 통계 데이터를 요청하는 백엔드 API
