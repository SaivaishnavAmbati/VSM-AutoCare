import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import { Provider } from 'react-redux'
import { store } from './store'
import './index.css'
import App from './App.jsx'

// Clear legacy storage keys to ensure no credentials or admin details persist in browser storage
localStorage.removeItem('token');
localStorage.removeItem('username');
localStorage.removeItem('role');
localStorage.removeItem('userId');
sessionStorage.clear();

createRoot(document.getElementById('root')).render(
  <StrictMode>
    <Provider store={store}>
      <App />
    </Provider>
  </StrictMode>,
)
