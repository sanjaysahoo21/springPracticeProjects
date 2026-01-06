import React from 'react'
import Header from './pages/Header/Header'
import 'bootstrap/dist/css/bootstrap.min.css';
import { Route, Routes } from 'react-router-dom';
import Dashboard from './pages/dashboard/Dashboard';
import NoMatch from './pages/noMatch/NoMatch';
import Postuser from './pages/employee/Postuser';
import Updateuser from './pages/employee/Updateuser';

function App() {
  return (
    <>
      <Header />
      <Routes>
        <Route path='/' element={ <Dashboard/> } />
        <Route path='*' element={ <NoMatch/> } />
        <Route path='/employee' element={ <Postuser/> } />
        <Route path='/employee/:id' element={ <Updateuser/> } />
      </Routes>
    </>
  )
}

export default App
