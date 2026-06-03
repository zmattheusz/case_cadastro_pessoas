import type { PersonResponse } from '../types/person'
import './SuccessCard.css'

interface Props {
  person: PersonResponse
  onNew: () => void
}

export default function SuccessCard({ person, onNew }: Props) {
  const formatted = new Date(person.birthDate + 'T00:00:00').toLocaleDateString('pt-BR')

  return (
    <div className="success-card">
      <div className="success-card__header">
        <div className="success-card__icon">✓</div>
        <h2>Cadastro realizado com sucesso!</h2>
      </div>

      <div className="success-card__login-highlight">
        <span className="success-card__login-label">Login gerado</span>
        <span className="success-card__login-value">{person.login}</span>
      </div>

      <div className="success-card__details">
        <Row label="Nome" value={person.fullName} />
        <Row label="CPF" value={person.cpf} />
        <Row label="E-mail" value={person.email} />
        <Row label="Nascimento" value={formatted} />
        <Row label="Endereço" value={`${person.street}, ${person.number}${person.complement ? ` — ${person.complement}` : ''}`} />
        <Row label="Cidade / UF" value={`${person.city} / ${person.state}`} />
        <Row label="CEP" value={person.zipCode} />
      </div>

      <button className="success-card__btn" onClick={onNew}>
        Novo cadastro
      </button>
    </div>
  )
}

function Row({ label, value }: { label: string; value: string }) {
  return (
    <div className="success-card__row">
      <span className="success-card__row-label">{label}</span>
      <span className="success-card__row-value">{value}</span>
    </div>
  )
}
