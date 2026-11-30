import org.example.API;
import org.example.Pokemon;

import static java.lang.IO.println;
import static java.lang.IO.readln;

void main(){

    API api = new API();
    try {
        println(api.getPokemonByName(readln("Inserisci pokemon: ")));
        /*//Pokemon pokemon = new Pokemon(1, "ciao");
        pokemon.id();
        pokemon.name();
        pokemon.name() = "salve"  non si puo modificare l'oggetto dopo averlo costruito*/
    } catch (Exception e) {
        System.err.println(e.getMessage());
    }

}