import React from "react";
import axiosInstance from "./axios";
import TextField from "@mui/material/TextField";
import {FormControl, InputLabel, MenuItem, Select, Grid} from "@mui/material";
import Container from "@mui/material/Container";
import Button from "@mui/material/Button";

class BorrowBook extends React.Component {
    constructor(props) {
        super(props);
        this.state = {
            users: [],
            books: [],
            selectedUser: "",
            selectedBook: "",
            borrowDate: "",
            dueDate: ""
        };
    }

    componentDidMount() {
        axiosInstance
            .get("/user")
            .then((res) => {
                this.setState({
                    users: res.data
                });
            })
            .catch((error) => {
                console.log(error);
            });

        axiosInstance
            .get("/book")
            .then((res) => {
                this.setState({
                    books: res.data
                });
            })
            .catch((error) => {
                console.log(error);
            });
    }

    handleDropdownChange = (event) => {
        this.setState({
            [event.target.name]: event.target.value
        });
    };

    handleInputChange = (event) => {
        this.setState({
            [event.target.name]: event.target.value
        });
    };

    borrowBook = () => {
        const { selectedUser, selectedBook, borrowDate, dueDate } = this.state;
        const dto = {
            userId: selectedUser,
            bookId: selectedBook,
            borrowDate: borrowDate,
            dueDate: dueDate
        };

        axiosInstance
            .post("/borrow-details", dto)
            .then((response) => {
                alert("Book borrowed successfully")
            })
            .catch((error) => {
                console.error(error);
            });
    };

    render() {
        return (
            <Container maxWidth="sm">
                <h2>Borrow Book</h2>
                <Grid>
                    <Grid>
                        <FormControl fullWidth>
                            <InputLabel id="users-dropdown-label">User</InputLabel>
                            <Select
                                labelId="users-dropdown-label"
                                name="selectedUser"
                                value={this.state.selectedUser}
                                onChange={this.handleDropdownChange}
                            >
                                <MenuItem value="">Select a user</MenuItem>
                                {this.state.users.map((user, index) => (
                                    <MenuItem key={index} value={user.id}>
                                        {user.name}
                                    </MenuItem>
                                ))}
                            </Select>
                        </FormControl>
                    </Grid>
                    <Grid>
                        <FormControl fullWidth>
                            <InputLabel id="books-dropdown-label">Book</InputLabel>
                            <Select
                                labelId="books-dropdown-label"
                                name="selectedBook"
                                value={this.state.selectedBook}
                                onChange={this.handleDropdownChange}
                            >
                                <MenuItem value="">Select a book</MenuItem>
                                {this.state.books.map((book, index) => (
                                    <MenuItem key={index} value={book.id}>
                                        {book.title}
                                    </MenuItem>
                                ))}
                            </Select>
                        </FormControl>
                    </Grid>
                    <Grid>
                        <TextField
                            fullWidth
                            variant="outlined"
                            margin="normal"
                            required
                            id="borrowDate"
                            label="Borrow Date"
                            name="borrowDate"
                            type="date"
                            InputLabelProps={{
                                shrink: true,
                            }}
                            onChange={this.handleInputChange}
                        />
                    </Grid>
                    <Grid>
                        <TextField
                            fullWidth
                            variant="outlined"
                            margin="normal"
                            required
                            id="dueDate"
                            label="Due Date"
                            name="dueDate"
                            type="date"
                            InputLabelProps={{
                                shrink: true,
                            }}
                            onChange={this.handleInputChange}
                        />
                    </Grid>
                    <Grid>
                        <Button fullWidth variant="contained" color="primary" onClick={this.borrowBook}>
                            Borrow
                        </Button>
                    </Grid>
                </Grid>
            </Container>
        );
    }
}

export default BorrowBook;