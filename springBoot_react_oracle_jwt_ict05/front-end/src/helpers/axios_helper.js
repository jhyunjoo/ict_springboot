import axios from 'axios';

axios.defaults.baseURL = 'http://localhost:8081'
axios.defaults.headers.post["Content-Type"] = 'application/json'

// backend와 통신
// 로그인 완료시 JWT를 저장한다.

export const getAuthToken = () => {
    return window.localStorage.getItem("auth_token");
}

export const setAuthToken = (token) => {
    window.localStorage.setItem("auth_token", token);
}

export const request = (method, url, data) => {

    const token = localStorage.getItem("auth_token");
    //const headers = token ? { Authorization: `Bearer ${token}`} : {};
    const headers = (token && token !== 'null' && token !== 'undefined')
    ? { Authorization: `Bearer ${token}` }
    : {};

    console.log('axios !!!!!!');
    console.log('method : ' , method);
    console.log('url : ' , url);
    console.log('data : ' , data);

    return axios({
        method: method,
        headers: headers,
        url: url,
        data: data
    });
}