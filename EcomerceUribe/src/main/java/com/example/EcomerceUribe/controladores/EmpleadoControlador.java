package com.example.EcomerceUribe.controladores;

import com.example.EcomerceUribe.modelos.Empleado;
import com.example.EcomerceUribe.modelos.DTOS.EmpleadoDTO;
import com.example.EcomerceUribe.servicios.EmpleadoServicio;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/empleados")
public class EmpleadoControlador {

    private final EmpleadoServicio empleadoServicio;

    public EmpleadoControlador(EmpleadoServicio empleadoServicio) {
        this.empleadoServicio = empleadoServicio;
    }

    @GetMapping
    public List<EmpleadoDTO> listarEmpleados() {
        return empleadoServicio.listarEmpleados();
    }

    @GetMapping("/{id}")
    public EmpleadoDTO buscarPorId(@PathVariable Integer id) {
        return empleadoServicio.buscarPorId(id);
    }

    @PostMapping
    public Empleado guardarEmpleado(@RequestBody Empleado empleado) {
        return empleadoServicio.guardarEmpleado(empleado);
    }

    @DeleteMapping("/{id}")
    public void eliminarEmpleado(@PathVariable Integer id) {
        empleadoServicio.eliminarEmpleado(id);
    }

    @GetMapping("/cargo/{cargo}")
    public List<EmpleadoDTO> buscarPorCargo(@PathVariable String cargo) {
        return empleadoServicio.buscarPorCargo(cargo);
    }
}
