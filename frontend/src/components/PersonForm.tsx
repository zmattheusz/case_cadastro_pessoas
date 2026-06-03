import { useForm } from 'react-hook-form'
import { useState } from 'react'
import type { PersonRequest } from '../types/person'
import { fetchAddressByCep } from '../services/cep'
import { maskCPF, maskCEP } from '../utils/masks'
import { validateCPF, validateName, validateBirthDate } from '../utils/validators'
import './PersonForm.css'

interface Props {
  onSubmitForm: (data: PersonRequest) => Promise<void>
  isLoading: boolean
  serverError: string | null
}

export default function PersonForm({ onSubmitForm, isLoading, serverError }: Props) {
  const [cepLoading, setCepLoading] = useState(false)
  const [cepError, setCepError] = useState<string | null>(null)

  const {
    register,
    handleSubmit,
    setValue,
    formState: { errors },
  } = useForm<PersonRequest>({ mode: 'onBlur' })

  async function handleCepBlur(cep: string) {
    const digits = cep.replace(/\D/g, '')
    if (digits.length !== 8) return
    setCepLoading(true)
    setCepError(null)
    try {
      const address = await fetchAddressByCep(cep)
      setValue('street', address.logradouro, { shouldValidate: true })
      setValue('neighborhood', address.bairro, { shouldValidate: true })
      setValue('city', address.localidade, { shouldValidate: true })
      setValue('state', address.uf, { shouldValidate: true })
    } catch {
      setCepError('CEP não encontrado. Verifique e tente novamente.')
    } finally {
      setCepLoading(false)
    }
  }

  const today = new Date().toISOString().split('T')[0]

  return (
    <form className="person-form" onSubmit={handleSubmit(onSubmitForm)} noValidate>
      <h1 className="person-form__title">Cadastro de Pessoa</h1>
      <p className="person-form__subtitle">Preencha os dados abaixo. Todos os campos são obrigatórios, exceto o complemento.</p>

      {serverError && (
        <div className="person-form__server-error">{serverError}</div>
      )}

      {/* ── Dados pessoais ── */}
      <fieldset className="person-form__fieldset">
        <legend>Dados pessoais</legend>

        <div className="form-group">
          <label htmlFor="fullName">Nome completo</label>
          <input
            id="fullName"
            type="text"
            placeholder="Ex: Maria Silva Souza"
            className={errors.fullName ? 'error' : ''}
            {...register('fullName', {
              required: 'Nome é obrigatório',
              validate: (v) => validateName(v) || 'Informe nome e sobrenome, sem caracteres especiais',
            })}
          />
          {errors.fullName && <span className="form-error">{errors.fullName.message}</span>}
        </div>

        <div className="form-row">
          <div className="form-group">
            <label htmlFor="cpf">CPF</label>
            <input
              id="cpf"
              type="text"
              inputMode="numeric"
              placeholder="000.000.000-00"
              maxLength={14}
              className={errors.cpf ? 'error' : ''}
              {...register('cpf', {
                required: 'CPF é obrigatório',
                validate: (v) => validateCPF(v) || 'CPF inválido',
                onChange: (e) => { e.target.value = maskCPF(e.target.value) },
              })}
            />
            {errors.cpf && <span className="form-error">{errors.cpf.message}</span>}
          </div>

          <div className="form-group">
            <label htmlFor="birthDate">Data de nascimento</label>
            <input
              id="birthDate"
              type="date"
              max={today}
              className={errors.birthDate ? 'error' : ''}
              {...register('birthDate', {
                required: 'Data de nascimento é obrigatória',
                validate: (v) => validateBirthDate(v) || 'Data inválida ou futura',
              })}
            />
            {errors.birthDate && <span className="form-error">{errors.birthDate.message}</span>}
          </div>
        </div>

        <div className="form-group">
          <label htmlFor="email">E-mail</label>
          <input
            id="email"
            type="email"
            placeholder="exemplo@email.com"
            className={errors.email ? 'error' : ''}
            {...register('email', {
              required: 'E-mail é obrigatório',
              pattern: { value: /^[^\s@]+@[^\s@]+\.[^\s@]+$/, message: 'E-mail inválido' },
            })}
          />
          {errors.email && <span className="form-error">{errors.email.message}</span>}
        </div>
      </fieldset>

      {/* ── Endereço ── */}
      <fieldset className="person-form__fieldset">
        <legend>Endereço</legend>

        <div className="form-row">
          <div className="form-group form-group--cep">
            <label htmlFor="zipCode">CEP</label>
            <input
              id="zipCode"
              type="text"
              inputMode="numeric"
              placeholder="00000-000"
              maxLength={9}
              className={errors.zipCode ? 'error' : ''}
              {...register('zipCode', {
                required: 'CEP é obrigatório',
                pattern: { value: /^\d{5}-\d{3}$/, message: 'CEP inválido' },
                onChange: (e) => { e.target.value = maskCEP(e.target.value) },
                onBlur: (e) => handleCepBlur(e.target.value),
              })}
            />
            {cepLoading && <span className="form-hint">Buscando endereço...</span>}
            {cepError && <span className="form-error">{cepError}</span>}
            {errors.zipCode && !cepError && <span className="form-error">{errors.zipCode.message}</span>}
          </div>
          <div className="form-group">
            <label htmlFor="state">UF</label>
            <input
              id="state"
              type="text"
              maxLength={2}
              placeholder="SP"
              className={errors.state ? 'error' : ''}
              {...register('state', { required: 'UF é obrigatória' })}
            />
            {errors.state && <span className="form-error">{errors.state.message}</span>}
          </div>
        </div>

        <div className="form-group">
          <label htmlFor="street">Logradouro</label>
          <input
            id="street"
            type="text"
            placeholder="Preenchido automaticamente pelo CEP"
            className={errors.street ? 'error' : ''}
            {...register('street', { required: 'Logradouro é obrigatório' })}
          />
          {errors.street && <span className="form-error">{errors.street.message}</span>}
        </div>

        <div className="form-row">
          <div className="form-group">
            <label htmlFor="number">Número</label>
            <input
              id="number"
              type="text"
              placeholder="123"
              className={errors.number ? 'error' : ''}
              {...register('number', { required: 'Número é obrigatório' })}
            />
            {errors.number && <span className="form-error">{errors.number.message}</span>}
          </div>
          <div className="form-group">
            <label htmlFor="complement">Complemento <span className="form-optional">(opcional)</span></label>
            <input
              id="complement"
              type="text"
              placeholder="Apto 42, Bloco B..."
              {...register('complement')}
            />
          </div>
        </div>

        <div className="form-row">
          <div className="form-group">
            <label htmlFor="neighborhood">Bairro</label>
            <input
              id="neighborhood"
              type="text"
              className={errors.neighborhood ? 'error' : ''}
              {...register('neighborhood', { required: 'Bairro é obrigatório' })}
            />
            {errors.neighborhood && <span className="form-error">{errors.neighborhood.message}</span>}
          </div>
          <div className="form-group">
            <label htmlFor="city">Cidade</label>
            <input
              id="city"
              type="text"
              className={errors.city ? 'error' : ''}
              {...register('city', { required: 'Cidade é obrigatória' })}
            />
            {errors.city && <span className="form-error">{errors.city.message}</span>}
          </div>
        </div>
      </fieldset>

      <button
        type="submit"
        className="person-form__submit"
        disabled={isLoading}
      >
        {isLoading ? 'Cadastrando...' : 'Cadastrar'}
      </button>
    </form>
  )
}
