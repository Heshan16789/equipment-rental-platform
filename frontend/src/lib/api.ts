const API_URL = import.meta.env.VITE_API_URL || 'http://localhost:8080/api'
export type User = { id:number; name:string; email:string; role:'CUSTOMER'|'ADMIN' }
export type Equipment = { id:number; name:string; category:string; description:string; pricePerDay:number; imageUrl:string; location:string; available:boolean }
export type Booking = { id:number; customer:User; equipment:Equipment; startDate:string; endDate:string; totalPrice:number; status:string; createdAt:string }
export type AuthResult = { token:string; user:User }
export function token(){return localStorage.getItem('erp_token') || ''}
export function currentUser():User|null { const raw=localStorage.getItem('erp_user'); return raw?JSON.parse(raw) as User:null }
export function saveSession(data:AuthResult){localStorage.setItem('erp_token',data.token);localStorage.setItem('erp_user',JSON.stringify(data.user))}
export function clearSession(){localStorage.removeItem('erp_token');localStorage.removeItem('erp_user')}
export async function api<T>(path:string, options:RequestInit={}) : Promise<T> {
 const headers = new Headers(options.headers || {})
 if(options.body) headers.set('Content-Type','application/json')
 if(token()) headers.set('Authorization',`Bearer ${token()}`)
 const response=await fetch(`${API_URL}${path}`,{...options,headers})
 const body= response.status===204 ? null : await response.json().catch(()=>null)
 if(!response.ok) throw new Error(body?.message || `Request failed (${response.status})`)
 return body as T
}
