const api = "http://localhost:8080";

async function cadastrarSetores(event) {
	event?.preventDefault();
	const nomeSetor = document.getElementById("nomeSetor").value.trim();
	
	try {
		const resp = await fetch(`${api}/setor`, {
			method: "POST",
			headers: {"Content-type":"application/json"},
			body: JSON.stringify({nomeSetor:nomeSetor})
		});
		if (!resp.ok) throw new Error(resp.status);
		alert("Cadastrado com sucesso");
		document.getElementById("cadastroForm").reset();
	} catch(err) {
		alert("Erro ao cadastrar")
		console.error(err)
	}
}

async function cadastrarFuncionario(event) {
  event?.preventDefault();
  
  const nomefunc = document.getElementById("nomeFunc").value.trim();
  const salario = document.getElementById("salario").value;
  const id = document.getElementById("idSetor").value;  
  const setores = { idSet: id };
  try {
	const res = await fetch(`${api}/funcionario`, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ nomefunc,salario, setores })
    });
    if (!res.ok) throw new Error(res.status);
    alert("Funcionário cadastrado com sucesso!");
    document.getElementById("cadastroForm").reset();
  } catch (err) {
    alert("Erro ao cadastrar funcionário!");
    console.error(err);
  }
}