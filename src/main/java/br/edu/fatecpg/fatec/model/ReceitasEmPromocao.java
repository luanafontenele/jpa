package br.edu.fatecpg.fatec.model;

import jakarta.persistence.*;

@Entity
@Table(name = "tb_receita")
public class ReceitasEmPromocao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nm_receita", nullable = false)
    private String nome;

    @Column(name = "ds_categoria")
    private String categoria;

    @Column(name = "vl_preco")
    private Double preco;

    @Column(name = "st_promocao")
    private boolean emPromocao;

    public ReceitasEmPromocao() {}

    public ReceitasEmPromocao(String nome, String categoria, Double preco, boolean emPromocao) {
        this.nome = nome;
        this.categoria = categoria;
        this.preco = preco;
        this.emPromocao = emPromocao;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public Double getPreco() { return preco; }
    public void setPreco(Double preco) { this.preco = preco; }

    public boolean isEmPromocao() { return emPromocao; }
    public void setEmPromocao(boolean emPromocao) { this.emPromocao = emPromocao; }

    @Override
    public String toString() {
        return String.format("Receita: %-20s | Categoria: %-10s | Preço: R$ %6.2f | Promoção: %s",
                nome, categoria, preco, (emPromocao ? "Sim" : "Não"));
    }
}