import React from "react";
import axiosInstance from "./axios";
import { FormControl, InputLabel, MenuItem, Select, Grid, Table, TableBody, TableCell, TableContainer, TableHead, TableRow, Paper } from "@mui/material";
import Container from "@mui/material/Container";
import Button from "@mui/material/Button";
import NavigationBar from './NavigationBar';
import { withTranslation } from 'react-i18next';
import { saveAs } from 'file-saver';


class ReturnBook extends React.Component {
    constructor(props) {
        super(props);
        this.state = {
            users: [],
            selectedUser: "",
            borrowDetails: []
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
    }

    handleDropdownChange = (event) => {
        this.setState({
            [event.target.name]: event.target.value
        }, () => {
            if (this.state.selectedUser) {
                this.fetchBorrowDetails();
            }
        });
    };

    handleReturnBook = (borrowDetailId) => {
        const returnDate = new Date().toISOString().split('T')[0];
        // in js, Date: YYYY-MM-DDTHH:mm:ss.sssZ => split inainte de T
        // toISOString: returns a string representation of the date in the date time string format, with the time zone offset always set to Z (UTC).
        axiosInstance
            .post("/borrow-details/return-book", null, { params: { borrowDetailsId: borrowDetailId, returnDate: returnDate } })
            .then((res) => {
                this.fetchBorrowDetails();
            })
            .catch((error) => {
                console.log(error);
            });
    };

    exportData(fileType, id) {
        axiosInstance
            .get(`/borrow-details/export/${this.state.selectedUser}`, { params: { fileType: fileType } })
            .then(res => {
                let typeForBlob = fileType === 'txt' ? 'text/plain;charset=utf-8' : 'text/xml;charset=utf-8';
                let blob = new Blob([res.data], { type: typeForBlob });
                saveAs(blob, "borrow-details-data." + fileType);
                console.log(blob);

            })
            .catch(error => {
                console.log(error);
            });
    }

    fetchBorrowDetails = () => {
        axiosInstance
            .get(`/borrow-details/user/${this.state.selectedUser}`)
            .then((res) => {
                this.setState({
                    borrowDetails: res.data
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
                <h2>{t('Return Book')}</h2>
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
                    {this.state.selectedUser && (
                        <Grid item xs={12}>
                            <TableContainer component={Paper}>
                                <Table>
                                    <TableHead>
                                        <TableRow>
                                            <TableCell>{t('Title')}</TableCell>
                                            <TableCell>{t('Borrow Date')}</TableCell>
                                            <TableCell>{t('Due Date')}</TableCell>
                                            <TableCell>{t('Return Date')}</TableCell>
                                            <TableCell>{t('Late Return Fee')}</TableCell>
                                        </TableRow>
                                    </TableHead>
                                    <TableBody>
                                        {this.state.borrowDetails.map((borrowDetail, index) => (
                                            <TableRow key={index}>
                                                <TableCell>{borrowDetail.bookTitle}</TableCell>
                                                <TableCell>{borrowDetail.borrowDate}</TableCell>
                                                <TableCell>{borrowDetail.dueDate}</TableCell>
                                                <TableCell>
                                                    {borrowDetail.returnDate ? borrowDetail.returnDate :
                                                        <Button variant="contained" color="primary" onClick={() => this.handleReturnBook(borrowDetail.id)}>
                                                            {t('Return')}
                                                        </Button>
                                                    }
                                                </TableCell>
                                                <TableCell>{borrowDetail.lateReturnFee}</TableCell>
                                            </TableRow>
                                        ))}
                                    </TableBody>
                                </Table>
                            </TableContainer>
                            <button onClick={() => this.exportData('xml', this.state.selectedUser)}>{t('Export to .xml')}</button>
                            <button onClick={() => this.exportData('txt', this.state.selectedUser)}>{t('Export to .txt')}</button>
                        </Grid>)}
                </Grid>
            </Container>
        </div>);
    }
}

export default withTranslation()(ReturnBook);