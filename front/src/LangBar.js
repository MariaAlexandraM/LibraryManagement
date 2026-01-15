import React from 'react';
import { useTranslation } from 'react-i18next';
import { AppBar, Toolbar, Button } from '@mui/material';

const LangBar = () => {
    const { i18n, t } = useTranslation();

    const changeLanguage = (language) => {
        i18n.changeLanguage(language);
        localStorage.setItem('language', language);
    };

    return (
        <AppBar position="static">
            <Toolbar style={{ justifyContent: 'space-between' }} sx={{ backgroundColor: '#cc00cc' }}>
                <Button color="inherit" onClick={() => changeLanguage('en')} sx={{
                    backgroundColor: '#cc00cc',
                    '&:hover': {
                        backgroundColor: '#800080',
                    }
                }}>
                    {t('English')}
                </Button>
                <Button color="inherit" onClick={() => changeLanguage('ko')} sx={{
                    backgroundColor: '#cc00cc',
                    '&:hover': {
                        backgroundColor: '#800080',
                    }
                }}>
                    {t('Korean')}
                </Button>
            </Toolbar>
        </AppBar>
    );
};

export default LangBar;