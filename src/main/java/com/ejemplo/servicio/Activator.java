package com.ejemplo.servicio;

import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;

import java.util.Hashtable;

public class Activator implements BundleActivator {

    @Override
    public void start(BundleContext context) throws Exception {
        SaludoService servicio = new SaludoServiceImpl();
        context.registerService(
                SaludoService.class.getName(),
                servicio,
                new Hashtable<>()
        );
        System.out.println("SaludoService registrado.");
    }

    @Override
    public void stop(BundleContext context) throws Exception {
        System.out.println("Bundle ejemplo-servicio detenido.");
    }
}
