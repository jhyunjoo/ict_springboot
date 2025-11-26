import React, { useEffect, useState } from 'react';
import { Button, Form } from 'react-bootstrap';
import { useNavigate, useParams } from 'react-router-dom';

const UpdateForm = () => {

    const propsParams = useParams();
    const b_num = propsParams.b_num;
    // const {b_num} = useParams();

    const navigate = useNavigate();     // redirect 기능 > boardList로 이동
 
    // 2. 입력한 값들이 setBoard를 통해 board변수에 담기고, submit시 컨트롤러로 통신할 때 boardDTO로 한꺼번에 전달
    const [board, setBoard] = useState({
        b_title: '',    
        b_content: '',  
        b_writer: '',   
        b_password: ''  
    });

    // 1. 1건 조회
    useEffect(() => {
        fetch('http://localhost:8081/api/board/' + b_num)
            .then((res) => res.json())
            .then((res) => {
                setBoard(res);      // 비어있는 페이지에 상세정보를 setBoard -> board 전달해서 화면에 뿌린다.
            });
    }, []);

    // 5. form에 onChange={cangeValue} 추가, 상세정보로 가져온 기존 값이 change 될때마다 호출한 함수 changeValue의 (e)에 이벤트 컨텍스트가 넘어간다.
    const changeValue = (e) => {
        setBoard({
            // 기존 상세 페이지에 수정내역이 반영
            ...board,       
            [e.target.name] : e.target.value 
         });
    };

    // 6. 스프링부트로 수정처리 요청
    const submitBoard = (e) => {
        e.preventDefault();     // submit이 action을 안 타고 자기 할 일을 그만함
        
        // 스프링부트랑 통신
        fetch("http://localhost:8081/api/board/"  + b_num, {
            method : "PUT",
            headers: {
                "Content-Type" : "application/json;charset=utf-8"
            },
            body: JSON.stringify(board)     // javascript 오브젝트를 json으로 변경해서 넘긴다. 백엔드에서 데이터를 update하고 200을 리턴
        })  // 결과를 받는다.
        .then((res) => {    
            console.log(1, res);
            if(res.status === 200) { // 성공여부
                return res.json();
            } else {
                return null;
            }
        })
        .then((res) => {
            console.log('정상', res);
            if(res !== null) {
                // 4-1. App.js의 Route에서 BoardList(게시글 목록) 호출
                navigate('/board/' + b_num);     // cf) old 버전 : props.history.push('/boardList');
            } else {
                alert('게시글 수정에 실패했습니다.');
            }
        })
        .catch((error) => {
            console.log('실패', error);
        });
        
    };

    return (
        <div>
            {/* 3. 상세정보를 화면에 뿌린다. value={결과} */}
            {/* 3. input값 변경 : changeValue() 호출 */}
            <Form onSubmit={submitBoard}>   {/* submit 버튼 클릭시 submitBoard 함수 호출, onClick으로 해도 된다. */}
                <Form.Group className="mb-3" controlId="formBasicEmail">
                    <Form.Label> 글제목 </Form.Label>
                    <Form.Control 
                        type="text" 
                        placeholder="Enter title" 
                        onChange={changeValue} 
                        name="b_title"
                        value={board.b_title}/>
                </Form.Group>

                <Form.Group className="mb-3" controlId="formBasicEmail">
                    <Form.Label> 글내용 </Form.Label>
                    <Form.Control 
                        type="text" 
                        placeholder="Enter content"
                        onChange={changeValue} 
                        name="b_content"
                        value={board.b_content}/>
                </Form.Group>

                <Form.Group className="mb-3" controlId="formBasicEmail">
                    <Form.Label> 아이디 </Form.Label>
                    <Form.Control 
                        type="text" 
                        placeholder="Enter id" 
                        onChange={changeValue} 
                        name="b_writer"
                        value={board.b_writer}/>
                </Form.Group>

                <Form.Group className="mb-3" controlId="formBasicEmail">
                    <Form.Label> 비밀번호 </Form.Label>
                    <Form.Control 
                        type="password" 
                        placeholder="Enter password" 
                        onChange={changeValue} 
                        name="b_password"
                        value={board.b_password}/>
                </Form.Group>

                <Button variant="primary" type="submit">
                    Submit
                </Button>
            </Form>
        </div>
    );
};

export default UpdateForm;