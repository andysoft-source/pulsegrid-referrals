import { FormEvent, useEffect, useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { hasSession, saveSession } from '../session'

export function LoginPage() {
  const navigate = useNavigate()
  const [email, setEmail] = useState('john.smith@pulsegrid.local')
  const [password, setPassword] = useState('MedicalPass123!')

  useEffect(() => {
    if (hasSession()) {
      navigate('/dashboard', { replace: true })
    }
  }, [navigate])

  function handleSubmit(event: FormEvent<HTMLFormElement>) {
    event.preventDefault()
    saveSession(email)
    navigate('/dashboard')
  }

  return (
    <main className="shell shell--login">
      <section className="hero-panel">
        <div className="brand-mark">PG</div>
        <p className="eyebrow">Hospital referral intake</p>
        <h1>Streamlined referrals with a calm, clinical interface.</h1>
        <p className="hero-copy">
          PulseGrid gives staff a fast pathway from lightweight sign-in to a clean referral workflow.
        </p>
        <ul className="feature-list">
          <li>Focused intake design</li>
          <li>Simple validation flow</li>
          <li>Realistic referral payloads</li>
        </ul>
      </section>

      <section className="card auth-card">
        <p className="eyebrow">Sign in</p>
        <h2>Welcome back</h2>
        <p className="muted">This screen only establishes the dashboard flow. No real authentication is required.</p>

        <form className="form-grid" onSubmit={handleSubmit}>
          <label>
            <span>Email</span>
            <input required value={email} onChange={(event) => setEmail(event.target.value)} type="email" placeholder="john.smith@example.com" />
          </label>
          <label>
            <span>Password</span>
            <input required value={password} onChange={(event) => setPassword(event.target.value)} type="password" placeholder="Enter password" />
          </label>
          <button className="button button--primary" type="submit">Enter dashboard</button>
        </form>
      </section>
    </main>
  )
}
