// Valida CPF pelo algoritmo dos dígitos verificadores
export function validateCPF(cpf: string): boolean {
  const digits = cpf.replace(/\D/g, '');
  if (digits.length !== 11) return false;
  if (/^(\d)\1+$/.test(digits)) return false; // ex: 111.111.111-11

  const calc = (length: number): number => {
    let sum = 0;
    for (let i = 0; i < length - 1; i++) {
      sum += parseInt(digits[i]) * (length - i);
    }
    const rem = (sum * 10) % 11;
    return rem >= 10 ? 0 : rem;
  };

  return calc(10) === parseInt(digits[9]) && calc(11) === parseInt(digits[10]);
}

// Nome sem acentos, cedilha ou especiais — mínimo nome e sobrenome
export function validateName(name: string): boolean {
  return /^[a-zA-Z\s]{2,}$/.test(name.trim()) && name.trim().split(/\s+/).length >= 2;
}

// Não pode ser data futura
export function validateBirthDate(date: string): boolean {
  if (!date) return false;
  const parsed = new Date(date);
  if (isNaN(parsed.getTime())) return false;
  return parsed < new Date();
}
