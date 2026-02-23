package com.SistemBarbearia.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "tb_adm")
@Getter
@Setter

public class Adm extends Pessoa {

    private String nivelAcesso;

    public void deletarFuncionario() {

    }
}
