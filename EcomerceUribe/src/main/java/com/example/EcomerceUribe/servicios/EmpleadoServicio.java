package com.example.EcomerceUribe.servicios;

import com.example.EcomerceUribe.modelos.Empleado;
import com.example.EcomerceUribe.modelos.DTOS.EmpleadoDTO;
import com.example.EcomerceUribe.modelos.mapas.IEmpleadoMapa;
import com.example.EcomerceUribe.repositorios.IEmpleadoRepositorio;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class EmpleadoServicio {

    private final IEmpleadoRepositorio empleadoRepositorio;
    private final IEmpleadoMapa empleadoMapa;

    public EmpleadoServicio(IEmpleadoRepositorio empleadoRepositorio, IEmpleadoMapa empleadoMapa) {
        this.empleadoRepositorio = empleadoRepositorio;
        this.empleadoMapa = empleadoMapa;
    }

    public List<EmpleadoDTO> listarEmpleados() {
        List<Empleado> empleados = empleadoRepositorio.findAll();
        return empleadoMapa.empleadosToEmpleadoDTOs(empleados);
    }

    public EmpleadoDTO buscarPorId(Integer id) {
        Optional<Empleado> empleado = empleadoRepositorio.findById(id);
        return empleado.map(empleadoMapa::empleadoToEmpleadoDTO).orElse(null);
    }

    public Empleado guardarEmpleado(Empleado empleado) {
        return empleadoRepositorio.save(empleado);
    }

    public void eliminarEmpleado(Integer id) {
        empleadoRepositorio.deleteById(id);
    }

    public List<EmpleadoDTO> buscarPorCargo(String cargo) {
        List<Empleado> empleados = empleadoRepositorio.findByCargo(Enum.valueOf(com.example.EcomerceUribe.ayudas.Cargos.class, cargo));
        return empleadoMapa.empleadosToEmpleadoDTOs(empleados);
    }
}
