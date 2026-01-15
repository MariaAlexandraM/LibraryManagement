import React from "react";
import Button from "@mui/material/Button";
import TextField from "@mui/material/TextField";
import Container from "@mui/material/Container";
import axiosInstance from "./axios";
import Grid from "@mui/material/Grid";
import history from './history';
import InputAdornment from '@mui/material/InputAdornment';
import IconButton from '@mui/material/IconButton';
import Visibility from '@mui/icons-material/Visibility';
import VisibilityOff from '@mui/icons-material/VisibilityOff';
import { Link } from 'react-router-dom';
import { withTranslation } from 'react-i18next';
import * as SockJS from 'sockjs-client';
import * as Stomp from 'stompjs';


class Login extends React.Component {


    constructor(props) {
        super(props);
        this.state = {
            email: "",
            password: "",
            showPassword: false,
            loginSuccess: {
                id: 0,
                role: 0,
            },
            loginError: false
        };
    }

    handleInput = event => {
        const { value, name } = event.target;
        this.setState({
            [name]: value
        });
    };

    handleClickShowPassword = () => {
        this.setState({
            showPassword: !this.state.showPassword
        });
    };

    onSubmitFunction = event => {
        event.preventDefault();
        let credentials = {
            email: this.state.email,
            password: this.state.password
        };

        axiosInstance.post("/login", credentials)
            .then(
                res => {
                    this.setState({
                        loginSuccess: res.data,
                        loginError: false
                    });
                    localStorage.setItem("role", res.data.role);
                    console.log(localStorage.getItem("role"));
                    //history.push("/borrow-book");
                    //history.push("/return-book");
                    history.push("/dashboard");
                    window.location.reload();
                }
            )
            .catch(error => {
                console.error("Login failed:", error.response.data);
                this.setState({
                    loginSuccess: {
                        id: 0,
                        role: 0,
                    },
                    loginError: true
                });
            });
    };


    

    render() {
        const { t } = this.props;
        return (
            <Container maxWidth="sm">
                <div>
                    <Grid>
                        <h2 style={{ textAlign: "center", marginBottom: 20 }}>{t('Welcome')}</h2>
                        <form onSubmit={this.onSubmitFunction}>
                            <TextField
                                variant="outlined"
                                margin="normal"
                                required
                                fullWidth
                                id="email"
                                label={t("Email")}
                                name="email"
                                autoComplete="string"
                                onChange={this.handleInput}
                                autoFocus
                            />
                            <TextField
                                variant="outlined"
                                margin="normal"
                                required
                                fullWidth
                                name="password"
                                label={t("Password")}
                                type={this.state.showPassword ? 'text' : 'password'}
                                id="password"
                                onChange={this.handleInput}
                                autoComplete="current-password"
                                InputProps={{
                                    endAdornment: (
                                        <InputAdornment position="end">
                                            <IconButton
                                                aria-label="toggle password visibility"
                                                onClick={this.handleClickShowPassword}
                                            >
                                                {this.state.showPassword ? <Visibility /> : <VisibilityOff />}
                                            </IconButton>
                                        </InputAdornment>
                                    ),
                                }}
                            />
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
                            >
                                {t('Log in')}
                            </Button>
                        </form>
                        <div style={{ textAlign: "center", marginTop: 20 }}>
                            {t('New here? Register by clicking this ')}<Link to="/register" style={{ textDecoration: 'underline' }}>{t('link')}</Link>
                        </div>
                        {this.state.loginSuccess.id !== 0 && <div style={{ color: "green", marginTop: 10 }}>{t('Login Successful')}</div>}
                        {this.state.loginError && <div style={{ color: "red", marginTop: 10 }}>{t('Login Failed')}</div>}
                    </Grid>
                </div>

            </Container>
        );
    }
}

export default withTranslation()(Login);