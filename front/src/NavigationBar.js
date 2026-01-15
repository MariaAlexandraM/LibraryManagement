import React from 'react';
import AppBar from "@mui/material/AppBar";
import Toolbar from "@mui/material/Toolbar";
import Button from "@mui/material/Button";
import history from './history';
import { useTranslation } from 'react-i18next';

const NavigationBar = () => {

    const { t } = useTranslation();

    const handleDashboard = () => {
        history.push("/dashboard");
        window.location.reload();
    };

    const handleLogout = () => {
        history.push("/log-in");
        window.location.reload();
    };

    return (
        <AppBar position="static">
            <Toolbar style={{ justifyContent: 'space-between' }} sx={{ backgroundColor: '#cc00cc' }}>
                <Button color="inherit" onClick={handleDashboard} sx={{
                    backgroundColor: '#cc00cc',
                    '&:hover': {
                        backgroundColor: '#800080',
                    }
                }}>
                    {t('Dashboard')}
                </Button>
                <Button color="inherit" onClick={handleLogout} sx={{
                    backgroundColor: '#cc00cc',
                    '&:hover': {
                        backgroundColor: '#800080',
                    }
                }}>
                    {t('Log out')}
                </Button>
            </Toolbar>
        </AppBar>
    );
};

export default NavigationBar;