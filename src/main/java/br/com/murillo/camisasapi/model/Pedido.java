package br.com.murillo.camisasapi.model;

import java.time.LocalDate;
import java.util.List;

public class Pedido {

    private Long id;

    private Cliente cliente;

    private LocalDate dataPedido;

    private StatusPedido status;

    private List<ItemPedido> itens;

    private Double valorTotal;

}