import type { ApiError, ReferralFormState, ReferralRecord, ReferralResponse } from './types'

const API_BASE = '/api'

async function readApiError(response: Response): Promise<string> {
  const body = await response.text()

  try {
    const error = JSON.parse(body) as Partial<ApiError>
    return [error.message, ...(error.details ?? [])].filter(Boolean).join(' | ') || 'Request failed.'
  } catch {
    return body.trim() || 'Request failed.'
  }
}

export async function createReferral(payload: ReferralFormState): Promise<ReferralResponse> {
  const response = await fetch(`${API_BASE}/referrals`, {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
    body: JSON.stringify(payload),
  })

  if (!response.ok) {
    throw new Error(await readApiError(response))
  }

  return (await response.json()) as ReferralResponse
}

export async function fetchReferrals(): Promise<ReferralRecord[]> {
  const response = await fetch(`${API_BASE}/referrals`)

  if (!response.ok) {
    throw new Error(await readApiError(response))
  }

  return (await response.json()) as ReferralRecord[]
}
