import { configureStore, createSlice, PayloadAction } from '@reduxjs/toolkit';

export interface AuthUser {
  id: number;
  fullName: string;
  email: string;
  roles: string[];
  active: boolean;
  organizationName: string;
  city: string;
}

interface AuthState {
  user: AuthUser | null;
  darkMode: boolean;
}

const initialState: AuthState = {
  user: (() => {
    const raw = localStorage.getItem('es_user');
    return raw ? JSON.parse(raw) : null;
  })(),
  darkMode: false
};

const authSlice = createSlice({
  name: 'auth',
  initialState,
  reducers: {
    setCredentials(state, action: PayloadAction<{ token: string; user: AuthUser }>) {
      localStorage.setItem('es_token', action.payload.token);
      localStorage.setItem('es_user', JSON.stringify(action.payload.user));
      state.user = action.payload.user;
    },
    logout(state) {
      localStorage.removeItem('es_token');
      localStorage.removeItem('es_user');
      state.user = null;
    },
    toggleTheme(state) {
      state.darkMode = !state.darkMode;
    }
  }
});

export const { setCredentials, logout, toggleTheme } = authSlice.actions;
export const store = configureStore({ reducer: { auth: authSlice.reducer } });
export type RootState = ReturnType<typeof store.getState>;
