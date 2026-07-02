package com.emprestimos.Emprestimos.entity;

import java.math.BigDecimal;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "clientes")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Cliente {
    

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false, unique = true)
    private Long cpf;

    @Column(nullable = false)
    private Integer idade;

    @Column(nullable = false)
    private BigDecimal salario;

    @Column(nullable = false)
    private String localizcao;
}
