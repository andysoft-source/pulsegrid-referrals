import { FormEvent, useEffect, useMemo, useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { createReferral, fetchReferrals } from '../api'
import { clearSession, hasSession } from '../session'
import type { Priority, ReferralFormState, ReferralRecord } from '../types'

const emptyForm: ReferralFormState = {
  patientName: 'Emily Carter',
  dateOfBirth: '1987-05-14',
  reason: 'Specialist consultation for persistent knee pain and mobility limitation.',
  priority: 'MEDIUM',
}

const priorityCopy: Record<Priority, string> = {
  LOW: 'Routine',
  MEDIUM: 'Standard',
  HIGH: 'Urgent',
}

export function DashboardPage() {
  const navigate = useNavigate()
  const [form, setForm] = useState<ReferralFormState>(emptyForm)
  const [submitting, setSubmitting] = useState(false)
  const [loadingReferrals, setLoadingReferrals] = useState(false)
  const [referrals, setReferrals] = useState<ReferralRecord[]>([])
  const [lastSyncedAt, setLastSyncedAt] = useState<string | null>(null)
  const [message, setMessage] = useState<string | null>(null)
  const [error, setError] = useState<string | null>(null)

  const initials = useMemo(() => form.patientName.trim().split(/\s+/).filter(Boolean).slice(0, 2).map((part) => part[0]?.toUpperCase()).join(''), [form.patientName])
  const referralStats = useMemo(() => {
    const urgentCount = referrals.filter((item) => item.priority === 'HIGH').length
    const routineCount = referrals.filter((item) => item.priority === 'LOW').length
    return {
      total: referrals.length,
      urgentCount,
      routineCount,
    }
  }, [referrals])

  useEffect(() => {
    if (!hasSession()) {
      navigate('/login', { replace: true })
    }
  }, [navigate])

  useEffect(() => {
    let cancelled = false

    async function loadReferrals() {
      setLoadingReferrals(true)

      try {
        const items = await fetchReferrals()
        if (!cancelled) {
          setReferrals(items)
          setLastSyncedAt(new Date().toLocaleTimeString('en-US'))
        }
      } catch (err) {
        if (!cancelled) {
          setError(err instanceof Error ? err.message : 'Unable to load referrals.')
        }
      } finally {
        if (!cancelled) {
          setLoadingReferrals(false)
        }
      }
    }

    void loadReferrals()

    return () => {
      cancelled = true
    }
  }, [])

  function updateField<K extends keyof ReferralFormState>(key: K, value: ReferralFormState[K]) {
    setForm((current) => ({ ...current, [key]: value }))
  }

  async function handleSubmit(event: FormEvent<HTMLFormElement>) {
    event.preventDefault()
    setSubmitting(true)
    setError(null)
    setMessage(null)

    try {
      const response = await createReferral(form)
      setMessage(`Referral ${response.referral.id} created for ${response.referral.patientName}.`)
      setForm((current) => ({ ...current, reason: '', priority: current.priority }))
      const items = await fetchReferrals()
      setReferrals(items)
      setLastSyncedAt(new Date().toLocaleTimeString('en-US'))
    } catch (err) {
      setError(err instanceof Error ? err.message : 'Unable to create referral.')
    } finally {
      setSubmitting(false)
    }
  }

  return (
    <main className="shell shell--dashboard">
      <aside className="sidebar card">
        <div className="sidebar__brand">
          <div className="brand-mark brand-mark--small">PG</div>
          <div>
            <p className="eyebrow">Operations hub</p>
            <h1>Referral dashboard</h1>
          </div>
        </div>
        <div className="metric">
          <span>Current patient</span>
          <strong>{form.patientName || 'Not set'}</strong>
        </div>
        <div className="metric">
          <span>Priority</span>
          <strong>{priorityCopy[form.priority]}</strong>
        </div>
        <div className="metric">
          <span>Session</span>
          <strong>Active</strong>
        </div>
        <div className="metric">
          <span>Backend</span>
          <strong>Connected</strong>
        </div>
        <button
          className="button button--ghost"
          type="button"
          onClick={() => {
            clearSession()
            navigate('/login')
          }}
        >
          Sign out
        </button>
      </aside>

      <section className="content">
        <header className="dashboard-header card">
          <div>
            <p className="eyebrow">Referral creation</p>
            <h2>Capture the referral in a clear, structured way.</h2>
            <p className="muted">Designed to feel calm, clinical, and direct. The payload is normalized before it reaches the backend.</p>
          </div>
          <div className="avatar-badge" aria-label="Current user initials">
            {initials || 'PG'}
          </div>
        </header>

        <section className="stats-row">
          <article className="card stat-card">
            <span>Total referrals</span>
            <strong>{referralStats.total}</strong>
          </article>
          <article className="card stat-card">
            <span>Urgent items</span>
            <strong>{referralStats.urgentCount}</strong>
          </article>
          <article className="card stat-card">
            <span>Routine items</span>
            <strong>{referralStats.routineCount}</strong>
          </article>
        </section>

        <div className="dashboard-grid">
          <section className="card form-card">
            <h3>Create referral</h3>
            <form className="form-grid" onSubmit={handleSubmit}>
              <label>
                <span>Patient name</span>
                <input required value={form.patientName} onChange={(event) => updateField('patientName', event.target.value)} placeholder="John Smith" />
              </label>
              <label>
                <span>Date of birth</span>
                <input required value={form.dateOfBirth} onChange={(event) => updateField('dateOfBirth', event.target.value)} type="date" />
              </label>
              <label className="full-span">
                <span>Referral reason</span>
                <textarea required value={form.reason} onChange={(event) => updateField('reason', event.target.value)} rows={5} placeholder="Describe the reason for referral" />
              </label>
              <label>
                <span>Priority</span>
                <select required value={form.priority} onChange={(event) => updateField('priority', event.target.value as Priority)}>
                  <option value="LOW">Low</option>
                  <option value="MEDIUM">Medium</option>
                  <option value="HIGH">High</option>
                </select>
              </label>
              <button className="button button--primary full-span" type="submit" disabled={submitting}>
                {submitting ? 'Submitting...' : 'Submit referral'}
              </button>
            </form>
          </section>

          <section className="card preview-card">
            <h3>Payload preview</h3>
            <pre className="code-block">{JSON.stringify(form, null, 2)}</pre>
            <div className="callout">
              <strong>Structure note</strong>
              <p>The backend stores a realistic referral object with ID, status, and timestamps to keep the model close to a practical healthcare workflow.</p>
            </div>
          </section>
        </div>

        <section className="card referral-list">
          <div className="referral-list__header">
            <div>
              <p className="eyebrow">Recent activity</p>
              <h3>Current referrals</h3>
              <p className="muted">Seeded samples are included so the dashboard feels populated from the first load.</p>
            </div>
            <span className="pill">{loadingReferrals ? 'Loading' : `${referrals.length} records`}</span>
          </div>

          <div className="referral-stack">
            {referrals.length === 0 && !loadingReferrals ? (
              <div className="empty-state">
                <strong>No referrals yet.</strong>
                <p>Create the first one using the form above.</p>
              </div>
            ) : loadingReferrals ? (
              <div className="empty-state">
                <strong>Loading referrals.</strong>
                <p>Fetching the latest patient list now.</p>
              </div>
            ) : (
              referrals.map((item) => (
                <article className="referral-item" key={item.id}>
                  <div className="referral-item__top">
                    <div>
                      <h4>{item.patientName}</h4>
                      <p>{item.reason}</p>
                    </div>
                    <span className={`priority-badge priority-badge--${item.priority.toLowerCase()}`}>{priorityCopy[item.priority]}</span>
                  </div>
                  <div className="referral-item__meta">
                    <span>{item.id}</span>
                    <span>{item.status}</span>
                    <span>{new Date(item.createdAt).toLocaleString('en-US')}</span>
                  </div>
                </article>
              ))
            )}
          </div>

          <div className="list-footer">
            <span className="muted">{lastSyncedAt ? `Last synced at ${lastSyncedAt}` : 'Not synced yet'}</span>
          </div>
        </section>

        {message && (
          <div className="toast toast--success" role="status" aria-live="polite">
            {message}
          </div>
        )}
        {error && (
          <div className="toast toast--error" role="alert" aria-live="assertive">
            {error}
          </div>
        )}
      </section>
    </main>
  )
}
