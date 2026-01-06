import React from 'react';
import './Navbar.css';
import { Link } from 'react-router-dom';

const Navbar = () => {
    return (
        <div className="navbar">
            <h2>Employee Management System</h2>
            <div className="navbar-items">
                <Link to="/post-employee">
                    <div className="navitem1">Post Employee</div>
                </Link>
                <Link to="/dashboard">
                    <div className="navitem2">Dashboard</div>
                </Link>
            </div>
        </div>
    );
};

export default Navbar;