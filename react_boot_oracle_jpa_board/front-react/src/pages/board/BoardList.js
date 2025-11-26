import React, { useEffect, useState } from 'react';
import { Container } from 'react-bootstrap';
import BoardItem from '../../components/BoardItem';

const BoardList = () => {

    const [boardList, setBoardList] = useState([]);     // 초기값을 모르므로 빈 배열로 boardList에 대입

    useEffect(() => {
        fetch("http://localhost:8081/api/boardList", {
            method: "GET"
        })
        .then(res => res.json()  // 응답이 오면 javascript object로 바꾸겠다.
        )
        .then(res => {
            console.log(1, res);
            setBoardList(res);      // res값으로 boardList 변수에 변경을 해서 리스트가 뿌려진다.
        })
    }, []);     // []은 디펜던시인데, setState로 랜더링될때마다 실행되면 안되고, 1번만 실행되도록 빈배열을 넣어둔다.

    return (
        <div>
            <Container>
                <h3> BoardList </h3>
                <br/>

                {/* boardList 길이만큼 <BoardItem/> 을 뿌린다. setBoardList(res)에 의해 조회된 값을 뿌린다. */}
                {boardList.map(board => 
                    // 자식 컴포넌트에게 props 값 전달
                    // key 생략시 unique "key" props 에러   
                    <BoardItem key={board.b_num} board={board}/>    
                )}
            </Container>
        </div>
    );
};

export default BoardList;