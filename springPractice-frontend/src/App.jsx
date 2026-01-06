import './App.css'
import Navbar from './components/Navbar/Navbar.jsx'
import Dashboard from './pages/Dashboard/Dashboard.jsx'
import PostEmployee from './pages/PostEmployee/PostEmployee.jsx'
import {BrowserRouter, Route, Routes} from "react-router-dom";

function App() {


  return (
    <>
        <BrowserRouter>
            <Navbar />
            <Routes>
                <Route path="/" element={<Dashboard />} />
                <Route path="/dashboard" element={<Dashboard />} />
                <Route path="/post-employee" element={<PostEmployee />} />
            </Routes>
        </BrowserRouter>
    </>
  )
}

export default App
