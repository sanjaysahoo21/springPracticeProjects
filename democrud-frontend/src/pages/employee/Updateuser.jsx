import React, { useEffect } from 'react'
import './Updateuser.css'
import { useState } from 'react'
import Button from 'react-bootstrap/esm/Button'
import Row from 'react-bootstrap/esm/Row'
import Col from 'react-bootstrap/esm/Col'
import Form from 'react-bootstrap/Form'
import { useParams, useNavigate } from 'react-router-dom'

function Updateuser() {

    const {id} = useParams();
    const navigate = useNavigate();

    const [formdata, setFormData] = useState (
        {
            name:"",
            email:"",
            phone:"",
            department:""
        }
    )

    const handleInputChange = (event) => {
        const { name, value } = event.target;
        setFormData(prev => ({
            ...prev,
            [name]: value,
        }));
    }

    useEffect(() => {
        const fetchEmployee = async () => {
            try {
                const response = await fetch(`http://localhost:8080/api/employee/${id}`);
                const data = await response.json();
                setFormData(data);
            } catch(error) {
                console.error("error fetching user:", error.message);
            }
        }
        fetchEmployee();
    }, [id])


    const handleSubmit = async (e) => {
        e.preventDefault();

        try {
            const response = await fetch(`http://localhost:8080/api/employee/${id}`,{
                method :'PATCH',
                headers: {
                    "Content-Type": "application/json",
                },
                body: JSON.stringify(formdata),
            });
            const data = await response.json();
            console.log("user updated:", data);
            navigate("/");
        } catch(error) {
            console.error("error updating user:", error.message);
        }

    }

  return (
    <>
        <div className='center-form'>
            <h1>update Employee</h1>
            <Form onSubmit={handleSubmit}>
                <Form.Group controlId="formBasicName">
                    <Form.Control type='text' name="name" placeholder='Enter name' value={formdata.name} onChange={handleInputChange}/>
                </Form.Group>
                <Form.Group controlId="formBasicName">
                    <Form.Control type='email' name="email" placeholder='Enter email' value={formdata.email} onChange={handleInputChange}/>
                </Form.Group>
                <Form.Group controlId="formBasicName">
                    <Form.Control type='text' name="phone" placeholder='Enter phone' value={formdata.phone} onChange={handleInputChange}/>
                </Form.Group>
                <Form.Group controlId="formBasicName">
                    <Form.Control type='text' name="department" placeholder='Enter department' value={formdata.department} onChange={handleInputChange}/>
                </Form.Group>

                <Button variant="primary" type="submit" className="w-100">update employee</Button>
            </Form>
        </div>
    </>
  )
}

export default Updateuser