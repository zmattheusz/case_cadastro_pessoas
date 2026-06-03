export interface PersonRequest {
  fullName: string;
  cpf: string;
  email: string;
  birthDate: string;
  zipCode: string;
  street: string;
  number: string;
  complement?: string;
  neighborhood: string;
  city: string;
  state: string;
}

export interface PersonResponse {
  id: string;
  fullName: string;
  cpf: string;
  email: string;
  birthDate: string;
  zipCode: string;
  street: string;
  number: string;
  complement?: string;
  neighborhood: string;
  city: string;
  state: string;
  login: string;
  createdAt: string;
}

export interface ApiError {
  status: number;
  error: string;
  fields?: Record<string, string>;
}

export interface ViaCepResponse {
  logradouro: string;
  bairro: string;
  localidade: string;
  uf: string;
  erro?: boolean;
}
