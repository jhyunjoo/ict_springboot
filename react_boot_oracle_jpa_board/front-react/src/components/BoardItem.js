import React from 'react';
import { Card } from 'react-bootstrap';
import { Link } from 'react-router-dom';

const BoardItem = (props) => {


    // 구조분해할당
    const{b_num, b_title, b_content, b_writer, b_read_cnt, b_reg_date, b_comment_count} = props.board;

    // b_password

    return (
        <div>
            <Card>
                <Card.Body>
                    <Card.Title> 글번호 : {b_num} </Card.Title>
                    <Link to={"/board/" + b_num} className="btn btn-primary"> 상세보기 </Link>
                    {/* b_num은 key이며, boardList에서 넘김, Link to => App.js로 이동 */}
                    <Card.Title> 글제목 : {b_title} </Card.Title>
                    <Card.Title> 글내용 : {b_content} </Card.Title>
                    <Card.Title> 작성자 : {b_writer} </Card.Title>
                    {/* <Card.Title> 비밀번호 : {b_password} </Card.Title> */}
                    <Card.Title> 조회수 : {b_read_cnt} </Card.Title>
                    <Card.Title> 작성일 : {b_reg_date} </Card.Title>
                    <Card.Title> 댓글수 : {b_comment_count} </Card.Title>
                </Card.Body>
            </Card>
        </div>
    );
};

export default BoardItem;