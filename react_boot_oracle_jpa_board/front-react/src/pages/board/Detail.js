import React, { useEffect, useState } from 'react';
import { Button, Card } from 'react-bootstrap';
import { useNavigate, useParams } from 'react-router-dom';

// props에 BoardItem에서 b_num을 전달한다.
const Detail = (props) => {

    console.log('detail', props);

    // 1. 파라미터 읽어오기
    const propsParams = useParams();
    const b_num = propsParams.b_num;
    const navigate = useNavigate();

    // 상태
    const [board, setBoard] = useState({
        b_num: '',
        b_title: '',
        b_content:'',
        b_writer: '',
        b_read_cnt: ''
    });

    // 상세페이지
    useEffect(() => {
        // 2. 스프링부트 상세페이지로 이동
        fetch('http://localhost:8081/api/board/' + b_num)
            // 3. 결과 돌려받아서 res에 담는다.
            .then((res) => res.json())  // 1건 상세정보 select
            .then((res) => {
                setBoard(res);  // 4. 상세정보(res) -> setBoard -> board dto에 담고 -> 화면에 뿌린다.
            });
    }, []);

    // 수정페이지
    const updateBoard = () => {
        navigate('/updateForm/' + b_num);   // App.js의 Route에서 UpdateForm(수정페이지) 호출.
    };

    // 삭제페이지
    const deleteBoard = () => {
        fetch('http://localhost:8081/api/board/' + b_num, {
            method: 'DELETE',
        })
        .then((res) => res.text())
        .then((res) => {
            if(res === "ok") {  // 대소문자 주의
                // App.js의 Route에서 BoardList(게시글 목록) 호출 .. DB에서 show='N'으로 수정.. 목록에서 'Y'인 것만 보이도록 수정
                navigate('/boardList');
            } else {
                alert('삭제 실패');
            }
        });
    };

    return (
        // 5. 화면
        <div>
            <Card>
                <Card.Title> 글번호 : {board.b_num} </Card.Title>
                <Card.Title> 제목 : {board.b_title} </Card.Title>
                <Card.Title> 내용 : {board.b_content} </Card.Title>
                <Card.Title> 작성자 : {board.b_writer} </Card.Title>
                <Card.Title> 조회수 : {board.b_read_cnt} </Card.Title>
            </Card>

            <Button variant="warning" onClick={updateBoard}> 수정 </Button>
                {' '}
            <Button variant="success" onClick={deleteBoard}> 삭제 </Button>
            <hr/>
        </div>
    );
};

export default Detail;