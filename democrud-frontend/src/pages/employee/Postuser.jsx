import React, { useState } from 'react'
import './Postuser.css'
import Form from 'react-bootstrap/Form'
import Button from 'react-bootstrap/Button'
import { useNavigate } from 'react-router-dom'

 export default function Postuser() {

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

    const navigate = useNavigate();

    const handleSubmit = async (e) => {
        e.preventDefault();
        console.log('Submitting', formdata);
        //`formdata` to backend API

        try {
            const response = await fetch("http://localhost:8080/api/employee",{
                method : "POST",
                headers: {"Content-Type":"application/json"},
                body: JSON.stringify(formdata)
            });

            const data = await response.json();
            console.log("employee created:", data);
            navigate("/");
        } catch (error) {
            console.log("error creating employee:", error.message);
        }

    }

  return (
    <>
        <div className='center-form'>
            <h1>Post new Employee</h1>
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

                <Button variant="primary" type="submit" className="w-100">post employee</Button>
            </Form>
        </div>
    </>
  )
}

