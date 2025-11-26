# 플젝 생성
npx create-react-app 플젝명

# 실행 : npm start

# install
npm i react-bootstrap bootstrap

# Header.js 작성
import { Link } from 'react-router-dom';    // npm i react0router-dom
import { Button, Container, Form, Nav, Navbar, NavDropdown } from 'react-bootstrap'; 
    // 구조분해 할당(1개는 먼저 만들어야 나머지가 자동완성)

# index.js
import 'bootstrap/dist/css/bootstrap.min.css';    // react bootstrap > Getting started > css 복사해서 붙여넣기

# App.js 작성
<BrowserRouter>
    <Header /> 
</BrowserRouter>

# header 실행

# App.js > Header.js > App.js - 해당 컴포넌트로 이동 > index.html

# npm i react-router-dom 설치
# App.js 작성
import { BrowserRouter, Route, Routes } from "react-router-dom";    // 설치, import
import Header from "./common/Header";

function App() {
  return (
    <div className="App">
      <BrowserRouter>   {/* Link 연동 */}
        <Header/>
        <Routes>
          <Route path="/joinForm" exact={true} element={<JoinForm/>}/>    {/* 회원가입 */}
          <Route path="/loginForm" exact={true} element={<LoginForm/>}/>    {/* 로그인 */}
          <Route path="/boardList" exact={true} element={<BoardList/>}/>    {/* 라스트 */}
          <Route path="/saveForm" exact={true} element={<SaveForm/>}/>    {/* 글쓰기 */}
          <Route path="/board/:b_num" exact={true} element={<Detail/>}/>    {/* 상세 */}
          <Route path="/updateForm/:b_num" exact={true} element={<UpdateForm/>}/>    {/* 수정 */}
        </Routes>
      </BrowserRouter>
    </div>
  );
}

export default App;



# App.js에서 연결할 각 js를 생성만 한다. (not defined 에러가 발생)
# LoginForm 작성예시 - rsc엔터
# 컴포넌트명 Ctrl+space 누르고 엔터치면 자동 import가 된다.
import React from 'react';

const LoginForm = () => {
    return (
        <div>
            <h3> 로그인 폼 </h3>
        </div>
    );
};

export default LoginForm;



# ------------------------- 게시판 목록 -----------------------------------
# 백엔드 - boardList : Controller, Service, Mapper 작성
    백엔드 실행(에러가 없어야 한다.)

# BoardList.js에서 결과 받아 -> BoardItem.js로 넘겨준다.
    게시글 목록 -> F12 -> blocked by CORS policy 에러 => Controller 클래스에 @CrossOrigin 추가
                      -> 컨트롤러 진입 직전에 동착한다.
                      -> 외부에서 자바스크립트 요청이 오는 것을 허용한다. F5해서 콘솔 다시 확인




# ------------------------- postman 설치 및 백엔드 테스트 ------------------------------

# -------------------------- [ 게시글 등록 ] -----------------------------------------
SaveForm.js 작성 > 등록한 글이 게시글 목록에 추가되어 뿌려진다.

** Form import 주의
import { Form } from 'react-bootstrap';   // 'react-bootstrap'으로 import 해야 함
import { Form } from 'react-router-dom';    => 자동 import시 잘못 import됨

# ---------------------------[ 상세 > 삭제 ] ------------------------------------------------
Detail.js 작성 - 상세페이지 > 삭제버튼 클릭 - 삭제처리

# ---------------------------[ 상세 > 수정 ] ------------------------------------------------
Detail.js 작성 - 상세페이지 > 수정버튼 클릭 > 수정처리페이지(UpdateForm.js)로 이동
mapper에 writer 수정추가(기존 세션값을 읽어왔으므로)




