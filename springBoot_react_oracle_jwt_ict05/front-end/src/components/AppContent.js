import React, { Component } from 'react';
import WelcomeContent from './WelcomeContent';
import LoginForm from './LoginForm';
import Buttons from './Buttons';
import { request, setAuthToken } from '../helpers/axios_helper';

class AppContent extends Component {

    constructor(props) {
        super(props);
        this.state = {
            componentToShow: "welcome"
        }
    };

    // Buttons 호출시 props 구현
    login = () => {
        this.setState({componentToShow: "login"});
    }

    logout = () => {
        this.setState({componentToShow: "welcome"});
        setAuthToken(null);     // 토큰 초기화
    }

    // LoginForm 호출시 props 구현, 요청 처리
    // 로그인시에만 토큰이 발생, 가입시나 로그아웃시 토큰이 null
    onLogin = (e, id, password) => {
        e.preventDefault();
        request(
            "POST",
            "/login",
            {
                id: id,
                password: password,
            }
        )
        .then((res) => {    // 콜백함수, res에 로그인 결과
            this.setState({componentToShow: "message"});
            setAuthToken(res.data.token); // 로그인 성공 시 스프링부트에서 생성한 토큰을 저장 후, 다른 메뉴 클릭시 토큰을 들고가서 인증받는다.
        })
        .catch((error) => {
            this.setState({componentToShow: "welcome"});
            setAuthToken(null);
        })
    };

    onRegister = (e, id, password, first_name, last_name) => {
        e.preventDefault();
        request(
            "POST",
            "/register",
            {
                id: id,
                password: password,
                first_name: first_name,
                last_name: last_name
            }
        )
        .then((res) => {    // 콜백함수, res에 회원등록 결과
            this.setState({componentToShow: "message"});
            setAuthToken(res.data.token);     // null
        })
        .catch((error) => {
            this.setState({componentToShow: "welcome"});
            setAuthToken(null);
        })
    };

    render() {
        return (
            <div>
                {/* Buttons 호출, props 전달, 위에 함수 정의 */}
                <Buttons login={this.login}
                         logout={this.logout}/>
                {this.state.componentToShow === "welcome" && <WelcomeContent/>}
                {/* LoginForm 호출시 onLogin, onRegister라는 props 전달, 위에 함수 정의 */}
                {this.state.componentToShow === "login" && <LoginForm onLogin={this.onLogin} onRegister={this.onRegister}/>}
                
            </div>
        );
    }
    
};

export default AppContent;