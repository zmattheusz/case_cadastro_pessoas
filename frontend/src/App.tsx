import RegisterPage from './pages/RegisterPage'
import './App.css'

export default function App() {
  return (
    <div className="app">
      <header className="app-header">
        <div className="app-header__inner">
          <span className="app-header__logo">itaú</span>
          <span className="app-header__subtitle">Gestão de Acessos — IAM</span>
        </div>
      </header>
      <main className="app-main">
        <RegisterPage />
      </main>
    </div>
  )
}
