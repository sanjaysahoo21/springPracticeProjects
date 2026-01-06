import React, { useEffect, useState } from 'react'
import Container from 'react-bootstrap/Container';
import Row from "react-bootstrap/Row";
import Col from "react-bootstrap/Col";
import Table from "react-bootstrap/Table";
import Button from "react-bootstrap/Button"
import { useNavigate } from 'react-router-dom';


export default function Dashboard() {

    const [employees, setEmployees] = useState([]);

    const navigate = useNavigate();

    useEffect( () => {
        const fetchEmployees = async () => {
            try{
                const response = await fetch("http://localhost:8080/api/employees");
                const data = await response.json();

                setEmployees(data);
            } catch(error) {
                console.error("error fetching employees:", error.message);
            }
        }

        fetchEmployees();

    },[]);

    const handleDelete = async (employeeId) => {
        try {
            const response =  await fetch(`http://localhost:8080/api/employee/${employeeId}`, {
                method:"DELETE",
            });
            if(response.ok) {
                setEmployees((prevEmployees) => {
                    prevEmployees.filter((employees) => employees.id !== employeeId); 
                })
            }
            console.log(`employee with id ${employeeId} deleted successfully`);
        } catch (error) {
            console.log("error deleting employee:", error.message);
        }
    }


    const handleUpdate = (employeeId) => {
        navigate(`/employee/${employeeId}`)
    }

  return (
    <>
        <Container>
            <Row>
                <Col>
                    <h1 className='text-center'>Employees</h1>
                    <Table striped bordered hover responsive>
                        <thead>
                            <tr>
                                <th>Name</th>
                                <th>Email</th>
                                <th>Phone</th>
                                <th>Departement</th>
                                <th>Action</th>
                            </tr>
                        </thead>
                        <tbody>
                            {employees.map((employees) => (
                                <tr key={employees.id}>
                                    <td>{employees.name}</td>
                                    <td>{employees.email}</td>
                                    <td>{employees.phone}</td>
                                    <td>{employees.department}</td>
                                    <Button variant='outline-secondary' onClick={() => handleUpdate(employees.id)}>update</Button>{" "}
                                    <Button variant='outline-danger' onClick={() => handleDelete(employees.id)}>Delete</Button>
                                </tr>
                            ))}
                        </tbody>
                    </Table>
                </Col>
            </Row>
        </Container>
    </>
  )
}