package com.SistemBarbearia.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "tb_cliente")
@Getter
@Setter

public class Cliente extends Pessoa {

    public void reservaHorario() {

    }
}
