package com.example.EventYunks.service;

import com.example.EventYunks.model.Ticket;
import com.example.EventYunks.model.enums.EstadoEvento;
import com.example.EventYunks.model.enums.EstadoPago;
import com.example.EventYunks.model.enums.EstadoTicket;
import com.example.EventYunks.repository.TicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class TicketService {
    @Autowired
    private TicketRepository ticketRepository;

    public long boletosVendidos(Long organizadorId) {
        return ticketRepository.contarVendidosPorOrganizador(organizadorId, EstadoTicket.CANCELADO, EstadoPago.APROBADO);
    }

    public BigDecimal ingresosTotales(Long organizadorId) {
        BigDecimal total = ticketRepository.sumarIngresosPorOrganizador(organizadorId, EstadoTicket.CANCELADO, EstadoPago.APROBADO);
        //si no se ha vendido nada, pues
        if (total == null) {
            return BigDecimal.ZERO;
        }
        return total;
    }

    public long boletosVendidosGlobales() {
        return ticketRepository.contarBoletosVendidos(EstadoTicket.CANCELADO, EstadoPago.APROBADO);
    }

    public BigDecimal ingresosUltimos30Dias() {
        LocalDateTime fin = LocalDateTime.now();
        LocalDateTime inicio = fin.minusDays(30);
        BigDecimal total = ticketRepository.sumarIngresosPorPeriodo(inicio, fin, EstadoTicket.CANCELADO, EstadoPago.APROBADO);
        if (total == null) {
            return BigDecimal.ZERO;
        }
        return total;
    }

    /**
     * Método que calida que un ticket pueda ser escaneado
     * @param codigoQr el código qr del ticket
     * @param organizadorId el id del organizador del evento del ticket
     */
    @Transactional
    public void validarTicket(String codigoQr, Long organizadorId) {
        Ticket ticket = ticketRepository.findByCodigoQr(codigoQr).orElseThrow(() -> new IllegalArgumentException("El ticket no existe"));

        if (!ticket.getBoleto().getEvento().getOrganizador().getId().equals(organizadorId)) {
            throw new IllegalArgumentException("El ticket no pertenece a uno de tus eventos");
        }

        if (ticket.getEstado() == EstadoTicket.USADO) {
            throw new IllegalArgumentException("El ticket ya fue utilizado");
        }

        if (ticket.getEstado() == EstadoTicket.CANCELADO) {
            throw new IllegalArgumentException("El ticket fue cancelado");
        }

        if (ticket.getCompra().getPago() == null || ticket.getCompra().getPago().getEstado() != EstadoPago.APROBADO) {
            throw new IllegalArgumentException("El pago del ticket no está aprobado");
        }

        EstadoEvento estado = ticket.getBoleto().getEvento().getEstado();

        if (estado == EstadoEvento.CANCELADO || estado == EstadoEvento.FINALIZADO || estado == EstadoEvento.BORRADOR) {
            throw new IllegalArgumentException("El evento no permite el acceso");
        }
        ticket.setEstado(EstadoTicket.USADO);
        ticketRepository.save(ticket);
    }



}
