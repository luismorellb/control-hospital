/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 *
 * @author luismorellb
 */
public class Repositorio {
 
    private static final Map<Integer,Paciente> pacientes = new HashMap();
    private static final Map<Integer,Medico> Medicos = new HashMap();
    private static final Map<Integer,EquipoMedico> equipos = new HashMap();
    private static final Map<Integer, Consulta> consultas = new HashMap();
    
    private static int nextPacienteId = 1;
    private static int nextMedicoId = 1;
    private static int nextEquipoId = 1;
    private static int nextConsultaId = 1;
    
    //Pacientes
    public static Paciente agregarPaciente(Paciente p){
        p.setId(nextPacienteId++);
        pacientes.put(p.getId(),p);
        return p;
    }
    
    public static Paciente actualizarPaciente(Paciente p){
        if(pacientes.containsKey(p.getId())) return null;
        pacientes.put(p.getId(), p);
        return p;
    }
    
    public Paciente eliminarPaciente(int id){
        return pacientes.remove(id);
    }
    
    public static Paciente getPaciente(int id){
        return pacientes.get(id);
    }
    
    public static List<Paciente> listarPacientes(){
        return new ArrayList(pacientes.values());
    }
    
    public  static List<Paciente> listarPacientesFiltro(String direccion){
        return pacientes.values().stream()
                .filter(p -> direccion == null || direccion.trim().isEmpty() || p.getDireccion().toLowerCase().contains(direccion.toLowerCase()))
                .collect(Collectors.toList());
    }
    
    //Medicos
    public static Medico agregarMedico(Medico m){
        m.setId(nextMedicoId++);
        medicos.put(m.getId(), m);
        return m;
    }
    
    public static Medico getMedico(int id){
        return medicos.get(id);
    }
    
    public static List<Medico> listarMedicos(){
        return new arrayList(medicos.values());
    }
    
    //Equipos
    public static EquipoMedico agregarEquipo(EquipoMedico e){
        e.setId(nextEquipoId++);
        equipos.put(e.getId(), e);
        return e;
    }
    
    public static EquipoMedico getEquipoMedico(int id){
        return equipos.get(id);
    }
    
    public static List<EquipoMedico> listarEquipos(){
        return new ArrayList(equipos.values());
    }
    
    //Ajustes de stock
    public static EquipoMedico ajustarStock(int idEquipo, int cantidad){
        EquipoMedico e = equipos.get(idEquipo);
        if(e == null)
            return null;
        int nueva = e.getCantidad() + cantidad;
        if (nueva < 0)
            return null;
        e.setCantidad(nueva);
        return e;
    }
    
    //Consultas
    public static  Consulta agregarConsulta(Consulta c){
        c.setId(nextConsultaId++);
        consultas.put(c.getId(), c);
        return c;
    }
    
    public static Consulta getConsulta(int id){
        return consultas.get(id);
    }
    
    public static Consulta actualizarConsulta(Consulta c){
        if(!consultas.containsKey(c.getId())){
            return null;
            consultas.put(c.getId(), c);
            return c;
        }
    }
        
        public static List<Consulta> listarConsultarPorPaciente(int pacienteId){
            return consultas.values().stream()
                    .filter(c -> c.getPacienteID() == pacienteId).collect(Collectors.toList());
        }
        
        public static List<Consulta> listarConsultarPorMedico(int medicoId){
            return consultas.values().stream()
                    .filter(c -> c.getMedicoID() == medicoId).collect(Collectors.toList());
        }
        
        public static List<Consulta> listarConsultarPorPeriodo(LocalDate desde, LocalDate hasta){
            return consultas.values().stream()
                    .filter(c -> c.getFechaID().compareTo(desde) >= 0) && (c.getFecha().compareTo(hasta) <= 0))
                    .collect(Collectors.toList());
        }       
}