async function go(){
const out = document.getElementById('out');
const base = (location.origin.replace(/:\d+$/, ':30092')); // gateway NodePort
const [health, products] = await Promise.all([
fetch(base + '/api/healthz').then(r=>r.text()),
fetch(base + '/api/products').then(r=>r.json())
]);
out.innerHTML = `<pre>Gateway: ${health}\nProducts: ${JSON.stringify(products,null,2)}</pre>`;
}
go();
