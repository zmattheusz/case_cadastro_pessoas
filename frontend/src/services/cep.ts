import axios from 'axios';
import type { ViaCepResponse } from '../types/person';

export async function fetchAddressByCep(cep: string): Promise<ViaCepResponse> {
  const digits = cep.replace(/\D/g, '');
  const response = await axios.get<ViaCepResponse>(
    `https://viacep.com.br/ws/${digits}/json/`
  );
  if (response.data.erro) {
    throw new Error('CEP não encontrado');
  }
  return response.data;
}
