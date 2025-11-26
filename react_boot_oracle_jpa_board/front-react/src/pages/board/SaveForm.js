import React, { useState } from 'react';
import { Button , Form } from 'react-bootstrap';   
import { useNavigate } from 'react-router-dom';
// import { Form } from 'react-router-dom';     // form import 주의

const SaveForm = () => {

    // 4-2. 
    const navigate = useNavigate();     // redirect 기능 > boardList로 이동
 
    // 3. 입력한 값들이 setBoard를 통해 board변수에 담기고, submit시 컨트롤러로 통신할 때 boardDTO로 한꺼번에 전달
    const [board, setBoard] = useState({
        b_title: '',    // 타이틀 수정
        b_content: '',  // 글내용 수정
        b_writer: '',   // 홍길동
        b_password: '',  // 1234
        //b_reg_date:  new Date()
    });

    // 2. form에 onChange={cangeValue} 추가, 값이 change 될때마다 호출한 함수 changeValue의 (e)에 이벤트 컨텍스트가 넘어간다.
    const changeValue = (e) => {
        setBoard({
            ...board,       // ... 생략시 마지막 input 값만 저장된다. 예)... 생략시 content 작성시 title이 날라가고, writer 작성시 content 날라감
            [e.target.name] : e.target.value    // 동적으로 키값 만들기 -> input 값이 바뀔때마다 value가 name으로 들어간다.
         });
    };

    // 4. 아래 url로 요청시 서버쪽에서 받아주는 확인
    //    실제로 받았다면 save가 제대로 되었는지 확인
    const submitBoard = (e) => {
        e.preventDefault();     // submit이 action을 안 타고 자기 할 일을 그만함
        
        // 스프링부트랑 통신
        fetch("http://localhost:8081/api/board", {
            method : "POST",
            headers: {
                "Content-Type" : "application/json;charset=utf-8"
            },
            body: JSON.stringify(board)     // javascript 오브젝트를 json으로 변경해서 넘긴다. 백엔드에서 데이터를 insert하고 201을 리턴
        })  // 결과를 받는다.
        .then((res) => {    
            console.log(1, res);
            if(res.status === 201) { // 성공여부
                return res.json();
            } else {
                return null;
            }
        })
        .then((res) => {
            console.log('정상', res);
            if(res !== null) {
                // 4-1. App.js의 Route에서 BoardList(게시글 목록) 호출
                navigate('/boardList');     // cf) old 버전 : props.history.push('/boardList');
            } else {
                alert('게시글 작성에 실패했습니다.');
            }
        })
        .catch((error) => {
            console.log('실패', error);
        });
        
    };

    return (
        <div>
            {/* 1. 입력 */}
            <Form onSubmit={submitBoard}>   {/* submit 버튼 클릭시 submitBoard 함수 호출, onClick으로 해도 된다. */}
                <Form.Group className="mb-3" controlId="formBasicEmail">
                    <Form.Label> 글제목 </Form.Label>
                    <Form.Control 
                        type="text" 
                        placeholder="Enter title" 
                        onChange={changeValue} 
                        name="b_title"/>
                </Form.Group>

                <Form.Group className="mb-3" controlId="formBasicEmail">
                    <Form.Label> 글내용 </Form.Label>
                    <Form.Control 
                        type="text" 
                        placeholder="Enter content"
                        onChange={changeValue} 
                        name="b_content"/>
                </Form.Group>

                <Form.Group className="mb-3" controlId="formBasicEmail">
                    <Form.Label> 아이디 </Form.Label>
                    <Form.Control 
                        type="text" 
                        placeholder="Enter id" 
                        onChange={changeValue} 
                        name="b_writer"/>
                </Form.Group>

                <Form.Group className="mb-3" controlId="formBasicEmail">
                    <Form.Label> 비밀번호 </Form.Label>
                    <Form.Control 
                        type="password" 
                        placeholder="Enter password" 
                        onChange={changeValue} 
                        name="b_password"/>
                </Form.Group>

                <Button variant="primary" type="submit">
                    Submit
                </Button>
            </Form>
        </div>
    );
};

export default SaveForm;