package clases;
import java.util.*;
import java.util.Scanner;

public class pelicula{
    private final String nombre, director, genero, duracion, estreno, rating;

    public pelicula(String nombre, String director, String genero, String duracion, String estreno, String rating) {
        this.nombre = nombre;
        this.director = director;
        this.genero = genero;
        this.duracion = duracion;
        this.estreno = estreno;
        this.rating = rating;
    }
    @Override
    public String toString(){
        return "pelicula{" +
                "nombre='" + nombre + '\'' +
                ", director='" + director + '\'' +
                ", genero='" + genero + '\'' +
                ", duracion='" + duracion + '\'' +
                ", estreno= '" + estreno + '\'' +
                ", rating= '" + rating + '\'' +
                "}\n";
    }
    @Override
    public boolean equals(Object o){
        if (o == null || getClass() != o.getClass()) return false;
        pelicula p = (pelicula) o;
        return Objects.equals(nombre, p.nombre) && Objects.equals(director, p.director) && Objects.equals(genero, p.genero) && Objects.equals(duracion, p.duracion);
    }

    @Override
    public int hashCode(){
        return Objects.hash(nombre, director, genero, duracion);
    }

    public String getGenero() {
        return genero ;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDirector() {
        return director;
    }

    public String getDuracion() {
        return duracion;
    }

    public String getEstreno() {
        return estreno;
    }

    public String getRating() {
        return rating;
    }

    static void menu(){
        System.out.println("1.Buscar pelicula\n2.agregar pelicula\n3.salir\nopcion: ");
    }

    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int opcion = 0;
        pelicula peliculaObjeto;
        String peliculaBusqueta;
        List<pelicula> listaPeliculas = new ArrayList<>();

        listaPeliculas.add(new pelicula("sherk", "director1", "comedia", "30", "1", "1"));
        listaPeliculas.add(new pelicula("batman", "director2", "accion", "20", "2", "2"));
        listaPeliculas.add(new pelicula("the warriors", "director3", "accion", "10", "3", "3"));
        Set<pelicula> setPeliculas = new HashSet<>(listaPeliculas);
        Map<String, List<pelicula>> mapGeneroPelicula = new HashMap<>();

        for(pelicula p: setPeliculas){
            String generoActual = p.getGenero();
            if(!mapGeneroPelicula.containsKey(generoActual)){
                mapGeneroPelicula.put(generoActual, new ArrayList<>());
            }
            mapGeneroPelicula.get(generoActual).add(p);
        }

        while(opcion != 3){
            menu();
            opcion = scan.nextInt();
            scan.nextLine();
            if(opcion == 1){
                System.out.println("pelicula: ");
                peliculaBusqueta = scan.nextLine();
                for(pelicula p: listaPeliculas){
                    if(peliculaBusqueta.equals(p.getNombre())){
                        System.out.println("encontrado\n");
                        System.out.printf("%s %s %s %s %s %s%n", p.getNombre(), p.getGenero(), p.getDirector(), p.getRating(), p.getDuracion(), p.getEstreno());
                    }
                }
            }else if(opcion == 2){
                System.out.println("nombre, director, genero, duracion, estreno, rating");
                String nombre = scan.nextLine();
                String director = scan.nextLine();
                String genero = scan.nextLine();
                String duracion = scan.nextLine();
                String estreno = scan.nextLine();
                String rating = scan.nextLine();
                peliculaObjeto = new pelicula(nombre, director, genero, duracion, estreno, rating);
                listaPeliculas.add(peliculaObjeto);
            }
        }
        listaPeliculas.sort(
                Comparator.comparingInt(
                        p -> Integer.parseInt(p.getDuracion())
                )
        );
        for(pelicula p : listaPeliculas){
            System.out.println(p);
        }
        System.out.println("__________________________________");
        Set<pelicula> peliculasOrdenadas = new TreeSet<>(
                Comparator.comparing(pelicula::getNombre)
        );
        peliculasOrdenadas.addAll(listaPeliculas);
        for(pelicula p : peliculasOrdenadas){
            System.out.println(p);
        }
    }
}