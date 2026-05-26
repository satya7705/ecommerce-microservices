export default function Home() {
  return (
    <main style={{fontFamily:'sans-serif',maxWidth:'900px',margin:'40px auto',padding:'0 20px'}}>
      <h1 style={{fontSize:'28px',marginBottom:'8px'}}>eCommerce Microservices</h1>
      <p style={{color:'#666',marginBottom:'32px'}}>Enterprise DevOps Project — satya7705</p>
      <div style={{display:'grid',gridTemplateColumns:'repeat(3,1fr)',gap:'16px'}}>
        {[
          {name:'Auth Service',port:8081,color:'#e3f2fd'},
          {name:'User Service',port:8082,color:'#e8f5e9'},
          {name:'Product Service',port:8083,color:'#fff3e0'},
          {name:'Cart Service',port:8084,color:'#fce4ec'},
          {name:'Order Service',port:8085,color:'#f3e5f5'},
          {name:'Payment Service',port:8086,color:'#e0f2f1'},
          {name:'Inventory Service',port:8087,color:'#fff8e1'},
          {name:'Notification Service',port:8088,color:'#e8eaf6'},
          {name:'Shipping Service',port:8089,color:'#e0f7fa'},
        ].map(s=>(
          <div key={s.name} style={{background:s.color,borderRadius:'8px',padding:'16px',border:'1px solid rgba(0,0,0,0.08)'}}>
            <h3 style={{margin:'0 0 4px',fontSize:'14px',fontWeight:'600'}}>{s.name}</h3>
            <p style={{margin:0,fontSize:'12px',color:'#666'}}>Port {s.port}</p>
            <p style={{margin:'4px 0 0',fontSize:'11px',color:'#999'}}>Spring Boot 3 · Java 21</p>
          </div>
        ))}
      </div>
    </main>
  )
}
