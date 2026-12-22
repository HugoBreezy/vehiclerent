import { useEffect, useState } from 'react';
import { companyApi } from '../api/services';
import { useAuth } from '../contexts/AuthContext';
import type { Company } from '../types/api';
export function CompanyScope({ value,onChange,allOption=false,required=false }: { value:number|null; onChange:(id:number|null)=>void; allOption?:boolean; required?:boolean }) {
 const {user}=useAuth(); const [companies,setCompanies]=useState<Company[]>([]); const [error,setError]=useState('');
 useEffect(()=>{if(user?.role==='SYSTEM_ADMIN'){companyApi.list().then(setCompanies).catch(e=>setError(e instanceof Error?e.message:'Could not load companies'));}},[user]);
 if(user?.role!=='SYSTEM_ADMIN')return null;
 return <div className="scope-control"><label className="form-label mb-1">Company scope</label><select className="form-select" value={value??''} required={required&&!allOption} onChange={e=>onChange(e.target.value?Number(e.target.value):null)}><option value="">{allOption?'All companies':companies.length?'Select a company':'No companies registered'}</option>{companies.map(c=><option key={c.id} value={c.id}>{c.name}{c.active?'':' (inactive)'}</option>)}</select>{error&&<small className="text-danger">{error}</small>}{!error&&!companies.length&&<small className="scope-help">Register a company first from the Companies page.</small>}</div>;
}
