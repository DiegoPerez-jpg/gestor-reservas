package com.reservas.Util;

import com.reservas.Models.Habitacion;
import com.reservas.Models.Hotel;

import jakarta.persistence.EntityManager;

public class DataSeeder {
    

    public static void seedData() {
        EntityManager em = JPAUtil.getEntityManager();
        
        try {
            Long numeroHoteles = em.createQuery("SELECT COUNT(h) FROM Hotel h", Long.class)
                                   .getSingleResult();
            
            if (numeroHoteles == 0) {
                System.out.println("🌱 Base de datos vacía. Insertando datos iniciales en Java...");
                
                em.getTransaction().begin();
                
                Hotel h1 = new Hotel();
                h1.setNombreHotel("Hotel Paraíso Azul");
                h1.urlImagen = "/com/reservas/Images/Hoteles/primerHotel.jpg";
                em.persist(h1);

                Hotel h2 = new Hotel();
                h2.setNombreHotel("Gran Hotel Central");
                h2.urlImagen = "/com/reservas/Images/Hoteles/segundoHotel.jpg";
                em.persist(h2);

                Hotel h3 = new Hotel();
                h3.setNombreHotel("El Motelillo");
                h3.urlImagen = "/com/reservas/Images/Hoteles/motelHotel.jpg";
                em.persist(h3);
                h1.urlImagen = "/com/reservas/Images/Hoteles/primerHotel.jpg";
    h2.urlImagen = "/com/reservas/Images/Hoteles/segundoHotel.jpg";
    h3.urlImagen = "/com/reservas/Images/Hoteles/motelHotel.jpg";
                
                em.flush(); 
                
                Habitacion hab1 = new Habitacion();
                modificarCamposHabitacion(hab1, 85.50f, h1);
                em.persist(hab1);

                Habitacion hab2 = new Habitacion();
                modificarCamposHabitacion(hab2, 120.00f, h1);
                em.persist(hab2);

                Habitacion hab3 = new Habitacion();
                modificarCamposHabitacion(hab3, 150.00f, h2);
                em.persist(hab3);
                
                Habitacion hab4 = new Habitacion();
                modificarCamposHabitacion(hab4, 45.00f, h3);
                em.persist(hab4);
                
                em.getTransaction().commit();
                System.out.println("✅ ¡Datos iniciales e imágenes del proyecto cargados con éxito!");
            } else {
                System.out.println("ℹ️ La base de datos ya contiene información. Se omite el volcado de datos iniciales.");
            }
            
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.err.println("❌ Error al inicializar los datos: " + e.getMessage());
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    private static void modificarCamposHabitacion(Habitacion hab, Float precio, Hotel hotel) throws Exception {
        java.lang.reflect.Field fieldPrecio = Habitacion.class.getDeclaredField("precio");
        fieldPrecio.setAccessible(true);
        fieldPrecio.set(hab, precio);

        java.lang.reflect.Field fieldHotel = Habitacion.class.getDeclaredField("hotel");
        fieldHotel.setAccessible(true);
        fieldHotel.set(hab, hotel);
    }
}