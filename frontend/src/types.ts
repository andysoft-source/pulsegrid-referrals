export type Priority = 'LOW' | 'MEDIUM' | 'HIGH'

export type ReferralFormState = {
  patientName: string
  dateOfBirth: string
  reason: string
  priority: Priority
}

export type ReferralResponse = {
  referral: {
    id: string
    patientName: string
    dateOfBirth: string
    reason: string
    priority: Priority
    status: 'CREATED' | 'REVIEWED'
    createdAt: string
  }
  message: string
}

export type ReferralRecord = {
  id: string
  patientName: string
  dateOfBirth: string
  reason: string
  priority: Priority
  status: 'CREATED' | 'REVIEWED'
  createdAt: string
}

export type ApiError = {
  message: string
  details: string[]
}
