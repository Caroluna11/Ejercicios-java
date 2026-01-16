import java.util.Scanner;

public class Sistema_Nomina {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        double salarioBase,bonificaciones=0,impuestos,seguroMedico,subtotal, salarioEmpleado;
        int antiguedad,rendimiento=0,proyectosCompletados,cantidadEmpleados;
        double totalPagadoEmpresa=0, bonificacionesTotales=0, impuestosTotales=0;
        double netoTotalPromedio=0;
        int empleadosExcepcional=0,exentosSeguro=0;
        final String MENSAJE_ERROR="Por favor ingresa un valor valido ✖️✖️✖️";

        try {

            System.out.println("Bienvenido a nuestro sistema de nómina aquitepago");
            System.out.println("Ingresa la cantidad de empleados a los cuales les deseas calcular la nómina");
            cantidadEmpleados=sc.nextInt();
            if (cantidadEmpleados<=0){
                System.out.println(MENSAJE_ERROR);
                return;
            }

            for (int i = 0; i < cantidadEmpleados ; i++) {
                bonificaciones=0;
                impuestos=0;
                seguroMedico=0;
                subtotal=0;
                salarioEmpleado=0;
                System.out.println("Empleado " + (i+1));

                System.out.println("Para comenzar ingresa tu salario mensual");
                salarioBase=sc.nextDouble();
                if (salarioBase<=0){
                    System.out.println(MENSAJE_ERROR);
                    return;
                }
                System.out.println("Ahora ingresa los años que tienes actualmente trabajando con nosotros");
                antiguedad=sc.nextInt();
                if (antiguedad<=0 ) {
                    System.out.println(MENSAJE_ERROR);
                    return;
                }
                System.out.println("Ahora ingresa el resultado de tu evalución de rendimiento (debe ser un número entre 0 a 100)");
                rendimiento=sc.nextInt();
                if (rendimiento<=0 || rendimiento> 100) {
                    System.out.println(MENSAJE_ERROR);
                    return;
                }
                System.out.println("Para finalizar ingresa la cantidad de proyectos completados en el mes");
                proyectosCompletados=sc.nextInt();
                if (proyectosCompletados <0){
                    System.out.println(MENSAJE_ERROR);
                    return;
                }


                if (rendimiento>=80 && rendimiento<=89){
                    bonificaciones+=200;
                    System.out.println("Por tu buen rendimiento tienes una bonificación de: $" + bonificaciones);
                } else if (rendimiento>=90) {
                    bonificaciones+=500;
                    System.out.println("Por tu buen rendimiento tienes una bonificación de: $" + bonificaciones);
                }  else {
                    System.out.println("Lo sentimos este mes no tienes bonificacion por tu rendimiento");
                }

                if (antiguedad>=5 && rendimiento>=90) {
                    bonificaciones+=300;
                    System.out.println("Genial por tu antiguedad y desempeño tienes una bonificación de: $" + bonificaciones);
                }
                if (proyectosCompletados>=3) {
                    bonificaciones+=salarioBase*0.05;
                    System.out.println("Tienes una bonificación de: $" + (salarioBase*0.05) + " por la cantidad de proyectos que desarrollaste");
                }
                if (antiguedad>=10 && proyectosCompletados>=5 && rendimiento==100){
                    bonificaciones+=1000;
                    empleadosExcepcional++;
                    System.out.println("Por ser un empleado exepcional este mes tiene una bonificación de: $1000" );
                }
                subtotal=salarioBase+bonificaciones;
                bonificacionesTotales+=bonificaciones;


                if (subtotal>=4000){
                    impuestos=subtotal*0.12;
                    System.out.println("Pago de impuestos: $" + impuestos);
                }else {
                    impuestos=subtotal*0.07;
                    System.out.println("Pago de impuestos: $" + impuestos);
                }
                if (antiguedad>=20){
                    seguroMedico=0;
                    exentosSeguro++;
                    System.out.println("Por tu cantidad de años vendiendo el alma estas exento del seguro medico");
                }else {
                    seguroMedico=95;
                    System.out.println("Seguro medico: $" + seguroMedico);
                }
                salarioEmpleado=subtotal-seguroMedico-impuestos;
                totalPagadoEmpresa+=salarioEmpleado;
                impuestosTotales+=impuestos;


                System.out.println("🕷️🕷️🕷️🕷️🕷️🕷️Resumen de salario🕷️🕷️🕷️🕷️🕷️🕷️");
                System.out.println("Tu salario de este mes es: $" + salarioEmpleado);
                System.out.println("");

            }
            netoTotalPromedio=totalPagadoEmpresa/cantidadEmpleados;

            System.out.println("😒 Reporte final de nómina 😒");
            System.out.println("Monto total pagado por la empresa: $" + totalPagadoEmpresa );
            System.out.println("Monto total pagado de bonificaciones: $" + bonificacionesTotales);
            System.out.println("Monto total recaudado por impuestos: $" + impuestosTotales);
            System.out.println("Número de empleados con el bono excepcional: " + empleadosExcepcional) ;
            System.out.println("Número de empleados exentos del seguro medico: " + exentosSeguro);
            System.out.println("Pago neto final promedio por todos los empleados: $" + netoTotalPromedio);
        }catch (RuntimeException e) {
            System.out.println("Valor invalido. Programa finalizado 👽");

        }
    }
    }
