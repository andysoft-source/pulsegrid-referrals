const sessionKey = 'pulsegrid-session'

type SessionRecord = {
  email: string
  loggedInAt: string
}

export function hasSession(): boolean {
  return localStorage.getItem(sessionKey) !== null
}

export function saveSession(email: string) {
  const record: SessionRecord = {
    email,
    loggedInAt: new Date().toISOString(),
  }
  localStorage.setItem(sessionKey, JSON.stringify(record))
}

export function clearSession() {
  localStorage.removeItem(sessionKey)
}
