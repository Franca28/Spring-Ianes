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
      body: JSON.stringify({ nomefunc, salario, setores })
    });
    if (!res.ok) throw new Error(res.status);
    alert("Funcionário cadastrado com sucesso!");
    document.getElementById("cadastroForm").reset();
  } catch (err) {
    alert("Erro ao cadastrar funcionário!");
    console.error(err);
  }
}

async function cadastrarDependente(event) {
  event?.preventDefault();

  const nomeDep = document.getElementById("nomeDep").value.trim();
  const id = document.getElementById("idFunc").value;  
  const funcionarios = { idFunc: id };

  try {
    const res = await fetch(`${api}/dependente`, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({nomeDep, funcionarios})
    });
    if (!res.ok) throw new Error (res.status);
    alert("Dependente cadastrado com sucesso!");
    document.getElementById("cadastroForm").reset();
  } catch (err) {
    alert("Erro ao cadastrar dependente!");
    console.error(err);
  }
}

async function deletarDependente(event) {
  event?.preventDefault();

  const idDep = document.getElementById("idDep").value;

  try {
    const res = await fetch(`${api}/dependente/${idDep}`, {
      method: "DELETE",
      headers: { "Content-Type": "application/json"}
    });
    if (!res.ok) throw new Error (res.status);
    alert("Dependente deletado com sucesso!");
	document.getElementById("idDep").value = "";
  } catch (err) {
    alert("Erro ao deletar dependente!");
    console.error(err);
  }
}

function pesquisarFuncionarios() {
    fetch('http://localhost:8080/funcionarios/listar')
        .then(response => {
            if (!response.ok) {
                throw new Error(`Erro HTTP: ${response.status}`);
            }
            return response.json();
        })
        .then(data => {
            // Limpa a tabela antes de adicionar novos dados
            const tbody = document.getElementById('funcionarios-tabela').querySelector('tbody');
            tbody.innerHTML = '';

            if (data.length === 0) {
                alert('Nenhum funcionário encontrado.');
                return;
            }

            // Exibe os funcionários na tabela
            data.forEach(funcionario => {
                // Extrair apenas o nome do setor, se existir
                const nomeSetor = funcionario.setores ? funcionario.setores.nomeSet : 'Sem setor';

                const linha = document.createElement('tr');
                linha.innerHTML = `
                    <td>${funcionario.idfunc}</td>
                    <td>${funcionario.nomefunc}</td>
                    <td>R$ ${funcionario.salario.toFixed(2)}</td>
                    <td>${nomeSetor}</td>
                `;
                tbody.appendChild(linha);
            });
        })
        .catch(error => {
            console.error('Erro ao listar funcionários:', error);
            alert('Erro ao carregar a lista de funcionários!');
        });
}