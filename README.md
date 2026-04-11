# 업적 뷰어 사이트
<img width="250" height="140" alt="스크린샷 2026-04-10 121556" src="https://github.com/user-attachments/assets/08dbdf66-e108-4f51-874c-275dd17c347f" />

<br>


<div>
  <h3>📜 배경</h3>  
  <hr>
  
  <ul>
    <li>게임을 플레이 하는 과정에서 현재 업적의 진행 상황을 확인하려고 했으나, 숨겨진 업적들이 섞여있어 한번에 확인하는 것이 쉽지 않았다.</li>
    <li>이에 따라, 업적에 관한 정보를 쉽게 구분하고 체크할 수 있는 사이트를 통해 불편함을 완화해보고 싶어 개발을 해보게 되었습니다.</li>
  </ul>
</div>

<br>
<br>

<div>
  <h3>🔎 프로젝트 내용</h3>
  <hr>

  <div>
    <p>📅 개발일자: 2026.02 ~ 2026.03</p>
    <p>⭐ 인원 수: 1명 (개인 프로젝트)</p>
    <p>🛠️ 관련 기술</p>
    <img src="https://img.shields.io/badge/java-007396?style=for-the-badge&logo=java&logoColor=white">
    <img src="https://img.shields.io/badge/springboot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white">
    <img src="https://img.shields.io/badge/h2database-F80000?style=for-the-badge&logo=h2database&logoColor=white">
    <img src="https://img.shields.io/badge/jpa-FFCA28?style=for-the-badge&logo=jpa&logoColor=white">
    <img src="https://img.shields.io/badge/react-61DAFB?style=for-the-badge&logo=react&logoColor=black">
    <img src="https://img.shields.io/badge/css-1572B6?style=for-the-badge&logo=css3&logoColor=white">
    
  </div>

  <br>

  <div>
    <h4>카테고리 분류</h4>
    <p><img width="267" height="341" alt="image (4)" src="https://github.com/user-attachments/assets/6b26f4cc-814c-404f-be4e-9fbcc2345948" /></p>    
    <ul>
      <li>큰 카테고리와 작은 카테고리로 구분하여 업적들이 분류된다.</li>
      <li>업적 이름에 검색하고자 하는 이름이 포함되는 경우를 찾을 수 있다.</li>
    </ul>
  </div>

  <br>

  <div>
    <h4>업적 정보 출력</h4>
    <p><img width="1578" height="524" alt="image (1)" src="https://github.com/user-attachments/assets/9bcaa801-d231-4d3c-bd85-0cc7165f249b" /></p>
    <ul>
      <li>현재 선택된 카테고리에 해당하는 업적들을 확인하고 체크 리스트를 사용할 수 있다.</li>
      <li>완료한 업적 혹은 숨겨진 업적을 필터링을 통해 확인할 수 있다.</li>
    </ul>
  </div>

  <br>

  <div>
    <h4>전체화면 및 데이터베이스</h4>
    <p><img width="1868" height="1124" alt="image (2)" src="https://github.com/user-attachments/assets/67b644bc-81e0-4c1b-9fd5-51bc9d8ecf99" /></p>
</p>
  </div>
</div>

<br>
<br>

<div>
  <h3>🔎 문제점 및 해결 방법</h3>
  <hr>

  <ul>
    <li>
      <p>카테고리가 원하는 순서로 정렬되지 않는 현상</p>
      <ul> 
        <li>업적들을 구분하는 카테고리가 정해진 순서에 따라 정렬되도록 DB에서 카테고리 테이블에 우선순위 비교를 위한 열을 추가하였다./li>
      </ul>
    </li>
    <li>
      <p>DB에서 가져온 특정 정보가 중복되는 현상</p>
      <ul> 
        <li>큰 카테고리는 동일하지만, 업적이 작은 카테고리에서 다른 범주에 속할 때 특정 정보가 중복되어 표시되는 상황이 발생하였다.</li>
        <li>업적 정보를 출력할 때 크고 작은 카테고리를 함께 이용해서 복합 키와 유사한 형식으로 개선하였다.</li>
      </ul>
    </li>
    <br>
    <li>
      <p>복합키 사용 방식의 개선이 필요</p>
      <ul><li>데이터가 많아지거나, 테이블 구조의 변화가 필요할 때 대처가 어려울 수 있어 변경이 필요</li></ul>
      <p><img width="859" height="325" alt="image (3)" src="https://github.com/user-attachments/assets/278a5990-7a89-41d0-aec4-2f576967149a" />
    </li>
  </ul>
</div>
