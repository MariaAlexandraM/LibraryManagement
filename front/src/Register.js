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

class Register extends React.Component {
    constructor(props) {
        super(props);
        this.state = {
            email: "",
            password: "",
            name: "",
            registerSuccess: false,
            registerError: false,
            registerErrorText: {},
            showPassword: false,
            validationErrors: {},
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

    handleFieldValidation = () => {
        const { email, password, name } = this.state;
        let errors = {};
        let ok = true;

        const emailRegex = /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/;
        if (!emailRegex.test(email)) {
            errors["email"] = "Email is invalid, format must resemble 'something@domain.com'";
            ok = false;
        }

        if (password.length < 3 || password.length > 50) {
            errors["password"] = "Password size must be between 3 and 50 characters";
            ok = false;
        }

        if (name.length < 3 || name.length > 50) {
            errors["name"] = "Name size must be between 3 and 50 characters";
            ok = false;
        }

        this.setState({ validationErrors: errors });
        return ok;
    };

    onSubmitFunction = event => {
        event.preventDefault();
        let user = {
            email: this.state.email,
            password: this.state.password,
            name: this.state.name
        };
        if (!this.handleFieldValidation()) return;

        axiosInstance.get(`/register/checkEmail/${this.state.email}`)
            .then(response => {
                axiosInstance.post("/register", user)
                    .then(res => {
                        this.setState({
                            registerSuccess: true,
                            registerError: false,
                            validationErrors: {}
                        });
                        alert('Register successful! You will now be redirected to the login page.');
                        history.push("/login");
                        window.location.reload();
                    })
                    .catch(error => {
                        console.error("Registration failed:", error.response.data);
                        this.setState({
                            registerSuccess: false,
                            registerError: true,
                            //registerErrorText: error.response.data.errors,
                            validationErrors: error.response.data.errors || {}
                        });
                    });
            })
            .catch(error => {
                if (error.response && error.response.status === 409) {
                    this.setState({
                        registerError: true,
                        //registerErrorText: { email: "Email already exists" },
                        validationErrors: { ...this.state.validationErrors, email: "Email already exists" }
                    });
                } else {
                    console.error("Error checking email:", error);
                }
            });
    };

    render() {
        const { t } = this.props;
        const { registerErrorText, validationErrors } = this.state;
        return (
            <Container maxWidth="sm">
                <div>
                    <Grid>
                        <h2 style={{ textAlign: "center", marginBottom: 20 }}>{t('Register')}</h2>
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
                                error={!!validationErrors.email || !!registerErrorText.email}
                                helperText={validationErrors.email || registerErrorText.email}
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
                                error={!!validationErrors.password || !!registerErrorText.password}
                                helperText={validationErrors.password || registerErrorText.password}
                            />
                            <TextField
                                variant="outlined"
                                margin="normal"
                                required
                                fullWidth
                                id="name"
                                label={t("Name")}
                                name="name"
                                autoComplete="string"
                                onChange={this.handleInput}
                                error={!!validationErrors.name || !!registerErrorText.name}
                                helperText={validationErrors.name || registerErrorText.name}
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
                                {t('Register')}
                            </Button>
                            <Link to="/login" style={{ textDecoration: 'none' }}>
                                <Button
                                    fullWidth
                                    variant="contained"
                                    sx={{
                                        backgroundColor: '#cc00cc',
                                        '&:hover': {
                                            backgroundColor: '#800080',
                                        },
                                        marginTop: 2
                                    }}
                                >
                                    {t('Back to Login')}
                                </Button>
                            </Link>
                        </form>
                        {this.state.registerSuccess && <div style={{ color: "green", marginTop: 10 }}>{t('Registration Successful')}</div>}
                        {this.state.registerError && <div style={{ color: "red", marginTop: 10 }}>{this.state.registerErrorText}</div>}
                    </Grid>
                </div>
            </Container>
        );
    }
}

export default withTranslation()(Register);