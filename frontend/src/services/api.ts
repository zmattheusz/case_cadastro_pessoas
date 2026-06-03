import axios from 'axios';
import type { PersonRequest, PersonResponse } from '../types/person';

const api = axios.create({
  baseURL: '/api',
  headers: { 'Content-Type': 'application/json' },
});

export async function registerPerson(data: PersonRequest): Promise<PersonResponse> {
  const response = await api.post<PersonResponse>('/persons', data);
  return response.data;
}

