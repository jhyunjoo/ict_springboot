# npx create-react-app front-end
# cd front-end
# npm start

# npm i classnames --save      #  package.json에 "classnames": "^2.5.1", 추가
# npm i  bootstrap    # package.json에 최신버전 설치됨, "bootstrap": "^5.3.8", 추가됨
# 버전 강제 설치 => npm i -f bootstrap@^5.2.3  # f는 force로 강제
 
# public > favicon.ico, index.html 제외한 나머지 4개파일 삭제

# src > App.css, App.js, index.js 제회한 나머지 5개파일 삭제
# [ index.js ] 에 bootstrap.min.css 추가 및 수정

import React from 'react';
import ReactDOM from 'react-dom/client';
import App from './App';
import 'bootstrap/dist/css/bootstrap.min.css';

const root = ReactDOM.createRoot(document.getElementById('root'));
root.render(
    <App />
);

# npm start    

# App.js 에러
=> App.js 수정
import './App.css';

function App() {
  return (
    <div className="App">
    </div>
  );
}

export default App;

# npm start     => 에러 사라지고 빈화면

# ---------------------------------------------------------------------------------------------

# [components > Header.js]
   rsc로 자동완성

# [components > AppContent.js]
   rsc로 자동완성
   - 로그인

   - 회원가입

# App.js에 추가

# ---------------------------------------------------------------------------------------------

# [ index.html ] 2즐 주석
    <!-- <link rel="apple-touch-icon" href="%PUBLIC_URL%/logo192.png" /> -->
    <!-- <link rel="manifest" href="%PUBLIC_URL%/manifest.json" /> -->

# [ App.css ] 수정

# [ WelcomeContent.js ] 작성

# [ components/AppContent.js ]에서 WelcomeContent.js 호출

# 실행
header, welcome

# ---------------------------------------------------------------------------------------------

> npm install axios     # package.json에 추가됨   "axios": "^1.12.2",

# [ src/helpers/axios_helper.js ]
- backend와 통신
- 로그인 완료시 JWT를 저장한다.

import axios from 'axios';
import React from 'react';

axios.defaults.baseURL = 'http://localhost:8081'
axios.defaults.headers.post["Content-Type"] = 'application/json'

// backend와 통신
// 로그인 완료시 JWT를 저장한다.

export const request = (method, url, data) => {
    return axios({
        method: method,
        url: url,
        data: data
    })
}

# [ components/LoginForm.js ] 생성 및 완성
# 실행 => 로그인, 회원가입 버튼 클릭 시 화면이 바뀜

# ---------------------------------------------------------------------------------------------

# [ components/AppContent.js ] 추가 => 버튼 클릭시 message

# [ Buttons.js ] 작성

# [ axios_helper.js ] 추가
export const getAuthToken = () => {
    return window.localStorage.getItem("auth_token");
}

export const setAuthToken = (token) => {
    window.localStorage.setItem("auth_token", token);
}