import { createSlice } from '@reduxjs/toolkit';

const initialState = {
  token: null,
  username: null,
  role: null,
  userId: null,
  customerProfile: null,
};

const authSlice = createSlice({
  name: 'auth',
  initialState,
  reducers: {
    setCredentials: (state, action) => {
      const { token, username, role, userId } = action.payload;
      state.token = token;
      state.username = username;
      state.role = role;
      state.userId = userId;
    },
    clearCredentials: (state) => {
      state.token = null;
      state.username = null;
      state.role = null;
      state.userId = null;
      state.customerProfile = null;
    },
    setCustomerProfile: (state, action) => {
      state.customerProfile = action.payload;
    },
  },
});

export const { setCredentials, clearCredentials, setCustomerProfile } = authSlice.actions;

export default authSlice.reducer;
