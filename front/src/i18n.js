import i18n from "i18next";
import { initReactI18next } from "react-i18next";

i18n
    .use(initReactI18next)
    .init({
        resources: {
            en: {
                translation: {
                    // Login
                    "Welcome": "Welcome!",
                    "Email": "Email",
                    "Password": "Password",
                    "Log in": "Log in",
                    "New here? Register by clicking this ": "New here? Register by clicking this ",
                    "link": "link",
                    "Login Successful": "Login Successful",
                    "Login Failed": "Login Failed",

                    "English": "English",
                    "Korean": "Korean",

                    // Register
                    "Name": "Name",
                    "Register": "Register",
                    "Back to Login": "Back to Login",
                    "Registration Successful": "Registration Successful",
                    "Register successful! You will now be redirected to the login page.": "Register successful! You will now be redirected to the login page.",


                    // Dashboard 
                    "Dashboard": "Dashboard",
                    "Hello, user!": "Hello, user!",
                    "Borrow Book": "Borrow Book",
                    "Return Book": "Return Book",
                    "Search for a book by its title": "Search for a book by its title",
                    "Books": "Books",
                    "Log out": "Log out",

                    // Borrow book
                    "Select a user": "Select a user",
                    "Select a book": "Select a book",
                    "User": "User",
                    "Book": "Book",
                    "Borrow Date": "Borrow Date",
                    "Due Date": "Due Date",
                    "Borrow": "Borrow",
                    "is out of stock": "is out of stock",

                    // Return book 
                    "Return": "Return",
                    "Return Date": "Return Date",
                    "Title": "Title",
                    "Late Return Fee": "Late Return Fee",

                    // Search book
                    "Search": "Search",
                    "Search Book": "Search Book",
                    "Title containing:": "Title containing:",
                    "Genre": "Genre",
                    "Genre:": "Genre:",
                    "Stock": "Stock",
                    "Show available books": "Show available books",

                    // Export 
                    "Export to .xml": "Export to .xml",
                    "Export to .txt": "Export to .txt"
                }
            },
            ko: {
                translation: {
                    // Login
                    "Welcome": "환영합니다!",
                    "Email": "이메일",
                    "Password": "번호",
                    "Log in": "로그인",
                    "New here? Register by clicking this ": "여기가 처음이신가요? 이 ",
                    "link": "링크를 클릭하여 등록하세요.",
                    "Login Successful": "로그인 성공",
                    "Login Failed": "로그인 실패",

                    "English": "영어",
                    "Korean": "한국어",

                    // Register
                    "Name": "이름",
                    "Register": "등록",
                    "Back to Login": "로그인으로 돌아가기",
                    "Registration Successful": "등록 성공",
                    "Register successful! You will now be redirected to the login page.": "등록 성공! 로그인 페이지로 리디렉션됩니다.",

                    // Dashboard 
                    "Dashboard": "대시보드",
                    "Hello, user!": "안녕하세요, 사용자님!",
                    "Borrow Book": "책 대여",
                    "Return Book": "책 반납",
                    "Search for a book by its title": "제목으로 책 검색",
                    "Log out": "로그아웃",
                    "Books": "책",

                    // Borrow book
                    "Select a user": "사용자 선택",
                    "Select a book": "책 선택",
                    "User": "사용자",
                    "Book": "책",
                    "Borrow Date": "대여 날짜",
                    "Due Date": "반납 날짜",
                    "Borrow": "대여",
                    "is out of stock": "재고 없음",

                    // Return book 
                    "Return": "반납",
                    "Return Date": "반납 날짜",
                    "Title": "제목",
                    "Late Return Fee": "지연 반환 수수료",

                    // Search book
                    "Search": "검색",
                    "Search Book": "책 검색",
                    "Title containing:": "제목 포함:",
                    "Genre": "장르",
                    "Genre:": "장르:",
                    "Stock": "재고",
                    "Show available books": "사용 가능한 책 표시",

                    // Export
                    "Export to .xml": ".xml로 내보내기",
                    "Export to .txt": ".txt로 내보내기"
                }
            }
        },
        lng: localStorage.getItem('language') || "en",
        fallbackLng: "en",

        interpolation: {
            escapeValue: false
        }
    });

export default i18n;