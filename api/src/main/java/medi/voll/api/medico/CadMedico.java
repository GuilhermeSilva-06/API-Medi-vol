package medi.voll.api.medico;

import medi.voll.api.endereco.DadosEndereco;

public record CadMedico(String nome, String email, String crm, Especialidade especialidade, DadosEndereco endereco) {
}
