import React from "react";
import axiosInstance from "./axios";
import { FormControl, InputLabel, Input, Grid, Table, TableBody, TableCell, TableContainer, TableHead, TableRow, Paper, Button } from "@mui/material";
import Container from "@mui/material/Container";
import NavigationBar from './NavigationBar';
import { withTranslation } from 'react-i18next';

class SearchBook extends React.Component {
    constructor(props) {
        super(props);
        this.state = {
            title: "",
            genre: "",
            books: []
        };
    }

    handleInputChange = (event) => {
        this.setState({
            [event.target.name]: event.target.value
        });
    };

    handleSearchClick = () => {
        if (this.state.title) {
            this.getBooksByTitle();
        }
        if (this.state.genre) {
            this.getBooksByGenre();
        }
    };

    getBooksByTitle = (title) => {
        axiosInstance
            .get("/book/search/title", { params: { title: this.state.title } })
            .then((res) => {
                this.setState({
                    books: res.data
                });
            })
            .catch((error) => {
                console.log(error);
            });
    };

    getBooksByGenre = (genre) => {
        axiosInstance
            .get("/book/search/genre", { params: { genre: this.state.genre } })
            .then((res) => {
                this.setState({
                    books: res.data
                });
            })
            .catch((error) => {
                console.log(error);
            });
    };

    getAvailableBooks = () => {
        axiosInstance
            .get("/book/available")
            .then((res) => {
                this.setState({
                    books: res.data
                });
            })
            .catch((error) => {
                console.log(error);
            });
    };

    render() {
        const { t } = this.props;
        return (<div> <NavigationBar />
            <Container maxWidth="sm">
                <h2>{t('Search Book')}</h2>
                <Grid container spacing={2} alignItems="center">
                    <Grid item xs={9}>
                        <FormControl fullWidth>
                            <InputLabel htmlFor="title-input">{t('Title containing:')}</InputLabel>
                            <Input
                                id="title-input"
                                name="title"
                                value={this.state.title}
                                onChange={this.handleInputChange}
                            />
                        </FormControl>
                    </Grid>
                    <Grid item xs={3}>
                        <Button variant="contained" onClick={this.handleSearchClick} sx={{
                            backgroundColor: '#cc00cc',
                            '&:hover': {
                                backgroundColor: '#800080',
                            }
                        }}>
                            {t('Search')}
                        </Button>
                    </Grid>
                    <Grid item xs={9}>
                        <FormControl fullWidth>
                            <InputLabel htmlFor="genre-input">{t('Genre:')}</InputLabel>
                            <Input
                                id="genre-input"
                                name="genre"
                                value={this.state.genre}
                                onChange={this.handleInputChange}
                            />
                        </FormControl>
                    </Grid>
                    <Grid item xs={3}>
                        <Button variant="contained" onClick={() => this.getBooksByGenre(this.state.genre)} sx={{
                            backgroundColor: '#cc00cc',
                            '&:hover': {
                                backgroundColor: '#800080',
                            }
                        }}>
                            {t('Search')}
                        </Button>
                    </Grid>
                    <Grid item xs={12}>
                        <Button variant="contained" onClick={this.getAvailableBooks} sx={{
                            backgroundColor: '#cc00cc',
                            '&:hover': {
                                backgroundColor: '#800080',
                            }
                        }}>
                            {t('Show available books')}
                        </Button>
                    </Grid>
                    {this.state.books.length > 0 && (
                        <Grid item xs={12}>
                            <TableContainer component={Paper}>
                                <Table>
                                    <TableHead>
                                        <TableRow>
                                            <TableCell>{t('Title')}</TableCell>
                                            <TableCell>{t('Genre')}</TableCell>
                                            <TableCell>{t('Stock')}</TableCell>
                                        </TableRow>
                                    </TableHead>
                                    <TableBody>
                                        {this.state.books.map((book, index) => (
                                            <TableRow key={index}>
                                                <TableCell>{book.title}</TableCell>
                                                <TableCell>{book.genre}</TableCell>
                                                <TableCell>{book.stock}</TableCell>
                                            </TableRow>
                                        ))}
                                    </TableBody>
                                </Table>
                            </TableContainer>
                        </Grid>)}
                </Grid>
            </Container>
        </div>);
    }
}

export default withTranslation()(SearchBook);