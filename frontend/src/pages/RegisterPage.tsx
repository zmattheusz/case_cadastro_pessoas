import { useState } from 'react'
import PersonForm from '../components/PersonForm'
import SuccessCard from '../components/SuccessCard'
import { registerPerson } from '../services/api'
import type { PersonRequest, PersonResponse } from '../types/person'
import axios from 'axios'

export default function RegisterPage() {
  const [registered, setRegistered] = useState<PersonResponse | null>(null)
  const [isLoading, setIsLoading] = useState(false)
  const [serverError, setServerError] = useState<string | null>(null)

  async function handleSubmit(data: PersonRequest) {
    setIsLoading(true)
    setServerError(null)
    try {
      const result = await registerPerson(data)
      setRegistered(result)
    } catch (err) {
      if (axios.isAxiosError(err)) {
        const body = err.response?.data
        if (body?.fields) {
          // Erros de campo do servidor — monta mensagem legível
          const messages = Object.values(body.fields as Record<string, string>).join(' | ')
          setServerError(messages)
        } else {
          setServerError(body?.error ?? 'Erro ao realizar cadastro. Tente novamente.')
        }
      } else {
        setServerError('Erro de conexão. Verifique se o servidor está rodando.')
      }
    } finally {
      setIsLoading(false)
    }
  }

  if (registered) {
    return (
      <SuccessCard
        person={registered}
        onNew={() => setRegistered(null)}
      />
    )
  }

  return (
    <PersonForm
      onSubmitForm={handleSubmit}
      isLoading={isLoading}
      serverError={serverError}
    />
  )
}
