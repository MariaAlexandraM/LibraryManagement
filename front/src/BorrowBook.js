import axiosInstance from "./axios";
import React from "react";
import TextField from "@mui/material/TextField";
import { FormControl, InputLabel, MenuItem, Select, Grid } from "@mui/material";
import Container from "@mui/material/Container";
import Button from "@mui/material/Button";
import NavigationBar from './NavigationBar';
import { withTranslation } from 'react-i18next';
import * as SockJS from 'sockjs-client';
import * as Stomp from 'stompjs';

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
        this.wsconnected = false;
    }


    connect() {
        const URL = "http://localhost:8080/socket";
        const websocket = new SockJS(URL);
        const stompClient = Stomp.over(websocket);
        stompClient.connect({}, frame => {
            console.log('Connected: ' + frame);
            stompClient.subscribe('/topic/borrow-details/borrow-book', notification => {
                let message = notification.body;
                console.log(message);
                alert(message);
            });
        });
    }


    componentDidMount() {
        if (!this.wsconnected) {
            this.connect();
            this.wsconnected = true;
        }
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
        const { selectedUser, selectedBook, selectedBorrowDate, selectedDueDate } = this.state;
        const dto = {
            userId: selectedUser,
            bookId: selectedBook,
            borrowDate: selectedBorrowDate,
            dueDate: selectedDueDate
        };

        axiosInstance
            .post("/borrow-details/borrow-book", dto)
            .then((response) => {
                if (response.status === 200 || response.status === 201) {
                    //alert("Borrow successful");
                    //window.location.reload();
                } else {
                    alert("Fail: " + response.status);
                }
            })
            .catch((error) => {
                console.error(error);
                if (error.response && error.response.data) {
                    alert("Fail: " + error.response.data.message);
                } else {
                    alert("Fail");
                }
            });
    };



    render() {
        const { t } = this.props;
        return (<div> <NavigationBar />
            <Container maxWidth="sm">
                <h2>{t('Borrow Book')}</h2>
                <Grid container spacing={2}>
                    <Grid item xs={12}>
                        <FormControl fullWidth>
                            <InputLabel id="users-dropdown-label">{t('User')}</InputLabel>
                            <Select
                                labelId="users-dropdown-label"
                                name="selectedUser"
                                value={this.state.selectedUser}
                                onChange={this.handleDropdownChange}
                            >
                                <MenuItem value="">{t('Select a user')}</MenuItem>
                                {this.state.users.map((user, index) => (
                                    <MenuItem key={index} value={user.id}>
                                        {user.name}
                                    </MenuItem>
                                ))}
                            </Select>
                        </FormControl>
                    </Grid>
                    <Grid item xs={12}>
                        <FormControl fullWidth>
                            <InputLabel id="books-dropdown-label">{t('Book')}</InputLabel>
                            <Select
                                labelId="books-dropdown-label"
                                name="selectedBook"
                                value={this.state.selectedBook}
                                onChange={this.handleDropdownChange}
                            >
                                <MenuItem value="">{t('Select a book')}</MenuItem>
                                {this.state.books.map((book, index) => (
                                    <MenuItem key={index} value={book.id}>
                                        {book.title}
                                    </MenuItem>
                                ))}
                            </Select>
                        </FormControl>
                    </Grid>
                    <Grid item xs={12}>
                        <TextField
                            fullWidth
                            variant="outlined"
                            margin="normal"
                            required
                            id="selectedBorrowDate"
                            label={t("Borrow Date")}
                            name="selectedBorrowDate"
                            type="date"
                            InputLabelProps={{
                                shrink: true,
                            }}
                            onChange={this.handleInputChange}
                        />
                    </Grid>
                    <Grid item xs={12}>
                        <TextField
                            fullWidth
                            variant="outlined"
                            margin="normal"
                            required
                            id="selectedDueDate"
                            label={t("Due Date")}
                            name="selectedDueDate"
                            type="date"
                            InputLabelProps={{
                                shrink: true,
                            }}
                            onChange={this.handleInputChange}
                        />
                    </Grid>
                    <Grid item xs={12}>
                        <Button
                            fullWidth
                            variant="contained"
                            sx={{
                                backgroundColor: '#cc00cc',
                                '&:hover': {
                                    backgroundColor: '#800080',
                                }
                            }}
                            onClick={this.borrowBook}
                        >
                            {t('Borrow')}
                        </Button>
                    </Grid>
                </Grid>
            </Container>
        </div>);
    }
}

export default withTranslation()(BorrowBook);
