/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.time.LocalDate;
import java.util.List;
import modelo.Consulta;
import modelo.EquipoMedico;
import modelo.Medico;
import modelo.Paciente;
import modelo.Repositorio;

/**
 *
 * @author luismorellb
 */
public class HospitalFachada {
    
    public Paciente agregarPaciente(String nombre, int edad, String direccion, String telefono){
        Paciente p = new Paciente(nombre, edad, direccion, telefono);
        return Repositorio.agregarPaciente(p);
    }
    
    public Paciente consultarPaciente(int id){
        return Repositorio.getPaciente(id);
    }
    
    public Paciente actualizarPaciente(Paciente p){
        return Repositorio.actualizarPaciente(p);
    }
    
    public Paciente eliminarPaciente(int id){
        return Repositorio.eliminarPaciente(id);
    }
    
    public List<Paciente> listarPacientes(String direccionFiltro){
        return Repositorio.listarPacientesFiltro(direccionFiltro);
    }
    
    //Medicos
    public Medico sgregarMedico(String nombre, String especialidad, String telefono){
        Medico m = new Medico(0, nombre, especialidad, telefono);
        return Repositorio.getMedico(id);
    }
    
    //Equipos Medicos
    public EquipoMedico agregarEquipoMedico(String nombre, int cantidadInicial){
        EquipoMedico e = new EquipoMedico(cantidadInicial, nombre, cantidadInicial);
        return Repositoio.agregarEquipo(e);
    }
    
    public EquipoMedico consultarEquipoPorId(int id){
        return Repositorio.getEquipoMedico(id);
    }
    
    public List<EquipoMedico> consultarInventario (Integer idEquipo){
        if(idEquipo == null)
            return Repositorio.listarEquipos();
        EquipoMedico e = Repositorio.getEquipoMedico(idEquipo);
        return e == null ? Collections.emptyList() : Arrays.asList(e);
    }
    
    public EquipoMedico inventariarEquipo(int idEquipo, int cantidad){
        return Repositorio.ajustarStock(idEquipo, cantidad);
    }
    
    public EquipoMedico desinventariarEquipo(int idEquipo, int cantidad){
        return Repositorio.ajustarStock(idEquipo, -cantidad);
    }
    
    //Consultas
    public Consulta agendarConsulta(int pacienteId, int medicoId, LocalDate fecha){
        Consulta c = new Consulta(0,pacienteId,medicoId,fecha,"Programada");
        return Repositorio.agregarConsulta(c);
    }
    
    public Consulta cancelarConsulta(int consultaId){
        Consulta c = Repositorio.getConsulta(consultaId);
        if (c == null) {
            return false;
        }
        c.setEstado("Cancelada");
        Repositorio.actualizarConsulta(c);
        return true;
    }
    
    public List<Consulta> consultasPorPaciente(int pacienteId){
        return Repositorio.listarConsultarPorPaciente(pacienteId);
    }
    
    public List<Consulta> consultasPorMedico(int medicoId){
        return Repositorio.listarConsultarPorMedico(medicoId);
    }
    
    public List<Consulta> consultasPorPeriodo(int periodoId){
        return Repositorio.listarConsultarPorPeriodo(periodoId);
    }
    
}
