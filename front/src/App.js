import './App.css';
import { BrowserRouter as Router, Navigate as Redirect, Route, Routes as Switch } from "react-router-dom";
import Login from "./Login";
import BorrowBook from "./BorrowBook";
import ReturnBook from "./ReturnBook";
import Dashboard from "./Dashboard";
import SearchBook from "./SearchBook";
import Register from "./Register";
import LangBar from './LangBar';

function App() {

  const defaultRoute = window.location.pathname === "/" ? <Redirect to="/log-in" /> : undefined;

  return (
    <Router>
      <LangBar />
      <Switch>
        <Route exact path="/log-in" element={<Login />} />
        <Route exact path="/login" element={<Login />} />
        <Route exact path="/borrow-book" element={<BorrowBook />} />
        <Route exact path="/return-book" element={<ReturnBook />} />
        <Route exact path="/dashboard" element={<Dashboard />} />
        <Route exact path="/search-book" element={<SearchBook />} />
        <Route exact path="/register" element={<Register />} />
      </Switch>
      {defaultRoute}
    </Router>
  );
}

export default App;
