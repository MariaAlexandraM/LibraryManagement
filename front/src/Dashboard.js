import React from "react";
import Button from "@mui/material/Button";
import Container from "@mui/material/Container";
import Grid from "@mui/material/Grid";
import history from './history';
import { withTranslation } from 'react-i18next';

class Dashboard extends React.Component {

    handleBorrow = () => {
        history.push("/borrow-book");
        window.location.reload();
    };

    handleReturn = () => {
        history.push("/return-book");
        window.location.reload();
    };

    handleSearch = () => {
        history.push("/search-book");
        window.location.reload();
    };

    render() {
        const { t } = this.props;
        return (
            <Container maxWidth="sm">
                <div>
                    <Grid>
                        <h2 style={{ textAlign: "center", marginBottom: 20 }}>{t('Hello, user!')}</h2>
                        <Button
                            type="submit"
                            fullWidth
                            variant="contained"
                            sx={{
                                backgroundColor: '#cc00cc',
                                '&:hover': {
                                    backgroundColor: '#800080',
                                }
                            }}
                            onClick={this.handleBorrow}
                            style={{ marginBottom: 10 }}
                        >
                            {t('Borrow Book')}
                        </Button>
                        <Button
                            type="submit"
                            fullWidth
                            variant="contained"
                            sx={{
                                backgroundColor: '#cc00cc',
                                '&:hover': {
                                    backgroundColor: '#800080',
                                }
                            }}
                            onClick={this.handleReturn}
                            style={{ marginBottom: 10 }}
                        >
                            {t('Return Book')}
                        </Button>
                        <Button
                            type="submit"
                            fullWidth
                            variant="contained"
                            sx={{
                                backgroundColor: '#cc00cc',
                                '&:hover': {
                                    backgroundColor: '#800080',
                                }
                            }}
                            onClick={this.handleSearch}
                            style={{ marginBottom: 10 }}
                        >
                            {t('Books')}
                        </Button>

                    </Grid>
                </div>
            </Container>
        );
    }
};

export default withTranslation()(Dashboard);