package org.example;

import org.entities.*;
import org.exception.CapitalException;
import org.services.FiltroEntrega;

import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) throws CapitalException {

        // === CONTINENTE 1: AMÉRICA DO SUL ===
        Cidade saoPaulo = new Cidade("São Paulo", 1500, 12000000);
        Cidade campinas = new Cidade("Campinas", 800, 1200000);
        Cidade santos = new Cidade("Santos", 400, 430000);
        Set<Cidade> cidadesSP = new HashSet<>(Set.of(saoPaulo, campinas, santos));
        Estado saoPauloEstado = new Estado("São Paulo", cidadesSP, saoPaulo);

        Cidade rio = new Cidade("Rio de Janeiro", 1200, 6700000);
        Cidade niteroi = new Cidade("Niterói", 300, 510000);
        Cidade petropolis = new Cidade("Petrópolis", 500, 300000);
        Set<Cidade> cidadesRJ = new HashSet<>(Set.of(rio, niteroi, petropolis));
        Estado rioEstado = new Estado("Rio de Janeiro", cidadesRJ, rio);

        Cidade bh = new Cidade("Belo Horizonte", 900, 2500000);
        Cidade uberlandia = new Cidade("Uberlândia", 600, 700000);
        Cidade ouroPreto = new Cidade("Ouro Preto", 350, 75000);
        Set<Cidade> cidadesMG = new HashSet<>(Set.of(bh, uberlandia, ouroPreto));
        Estado mgEstado = new Estado("Minas Gerais", cidadesMG, bh);

        Set<Estado> estadosBrasil = new HashSet<>(Set.of(saoPauloEstado, rioEstado, mgEstado));
        Cidade brasilia = new Cidade("Brasília", 1000, 3000000);
        estadosBrasil.iterator().next().getCidades().add(brasilia);
        Pais brasil = new Pais("Brasil", estadosBrasil, saoPaulo);

        // === CONTINENTE 1: PAÍS 2 - ARGENTINA ===
        Cidade buenosAires = new Cidade("Buenos Aires", 1100, 3000000);
        Cidade laPlata = new Cidade("La Plata", 500, 700000);
        Cidade rosario = new Cidade("Rosario", 400, 1200000);
        Set<Cidade> cidadesBA = new HashSet<>(Set.of(buenosAires, laPlata, rosario));
        Estado buenosAiresEstado = new Estado("Buenos Aires", cidadesBA, buenosAires);

        Cidade cordoba = new Cidade("Córdoba", 800, 1400000);
        Cidade vilaMaria = new Cidade("Villa María", 300, 80000);
        Cidade rioCuarto = new Cidade("Río Cuarto", 450, 160000);
        Set<Cidade> cidadesCba = new HashSet<>(Set.of(cordoba, vilaMaria, rioCuarto));
        Estado cordobaEstado = new Estado("Córdoba", cidadesCba, cordoba);

        Cidade mendoza = new Cidade("Mendoza", 700, 1100000);
        Cidade sanRafael = new Cidade("San Rafael", 500, 190000);
        Cidade godoyCruz = new Cidade("Godoy Cruz", 250, 200000);
        Set<Cidade> cidadesMza = new HashSet<>(Set.of(mendoza, sanRafael, godoyCruz));
        Estado mendozaEstado = new Estado("Mendoza", cidadesMza, mendoza);

        Set<Estado> estadosArgentina = new HashSet<>(Set.of(buenosAiresEstado, cordobaEstado, mendozaEstado));
        Pais argentina = new Pais("Argentina", estadosArgentina, buenosAires);

        // === CONTINENTE 1: PAÍS 3 - CHILE ===
        Cidade santiago = new Cidade("Santiago", 1000, 6000000);
        Cidade valparaiso = new Cidade("Valparaíso", 400, 290000);
        Cidade vinaDelMar = new Cidade("Viña del Mar", 300, 330000);
        Set<Cidade> cidadesScl = new HashSet<>(Set.of(santiago, valparaiso, vinaDelMar));
        Estado santiagoEstado = new Estado("Santiago", cidadesScl, santiago);

        Cidade concepcion = new Cidade("Concepción", 600, 220000);
        Cidade talcahuano = new Cidade("Talcahuano", 350, 150000);
        Cidade chiguayante = new Cidade("Chiguayante", 200, 90000);
        Set<Cidade> cidadesConcep = new HashSet<>(Set.of(concepcion, talcahuano, chiguayante));
        Estado concepcionEstado = new Estado("Biobío", cidadesConcep, concepcion);

        Cidade antofagasta = new Cidade("Antofagasta", 500, 370000);
        Cidade calama = new Cidade("Calama", 700, 160000);
        Cidade mejillones = new Cidade("Mejillones", 300, 14000);
        Set<Cidade> cidadesAntof = new HashSet<>(Set.of(antofagasta, calama, mejillones));
        Estado antofagastaEstado = new Estado("Antofagasta", cidadesAntof, antofagasta);

        Set<Estado> estadosChile = new HashSet<>(Set.of(santiagoEstado, concepcionEstado, antofagastaEstado));
        Pais chile = new Pais("Chile", estadosChile, santiago);

        Set<Pais> paisesAmericaSul = new HashSet<>(Set.of(brasil, argentina, chile));
        Continente americaSul = new Continente("América do Sul", paisesAmericaSul);

        // === CONTINENTE 2: EUROPA ===
        // PAÍS 1 - FRANÇA
        Cidade paris = new Cidade("Paris", 900, 2200000);
        Cidade versalhes = new Cidade("Versalhes", 200, 85000);
        Cidade saintDenis = new Cidade("Saint-Denis", 150, 110000);
        Set<Cidade> cidadesParis = new HashSet<>(Set.of(paris, versalhes, saintDenis));
        Estado ileDeFrance = new Estado("Île-de-France", cidadesParis, paris);

        Cidade lyon = new Cidade("Lyon", 700, 520000);
        Cidade villeurbanne = new Cidade("Villeurbanne", 250, 150000);
        Cidade venissieux = new Cidade("Vénissieux", 180, 65000);
        Set<Cidade> cidadesLyon = new HashSet<>(Set.of(lyon, villeurbanne, venissieux));
        Estado auvergneRhone = new Estado("Auvergne-Rhône-Alpes", cidadesLyon, lyon);

        Cidade marselha = new Cidade("Marselha", 600, 870000);
        Cidade aix = new Cidade("Aix-en-Provence", 400, 145000);
        Cidade arles = new Cidade("Arles", 500, 52000);
        Set<Cidade> cidadesMarselha = new HashSet<>(Set.of(marselha, aix, arles));
        Estado paca = new Estado("Provence-Alpes-Côte d'Azur", cidadesMarselha, marselha);

        Set<Estado> estadosFranca = new HashSet<>(Set.of(ileDeFrance, auvergneRhone, paca));
        Pais franca = new Pais("França", estadosFranca, paris);

        // PAÍS 2 - ALEMANHA
        Cidade berlim = new Cidade("Berlim", 1100, 3700000);
        Cidade potsdam = new Cidade("Potsdam", 400, 180000);
        Cidade cottbus = new Cidade("Cottbus", 300, 100000);
        Set<Cidade> cidadesBerlim = new HashSet<>(Set.of(berlim, potsdam, cottbus));
        Estado berlinEstado = new Estado("Berlim-Brandenburg", cidadesBerlim, berlim);

        Cidade munich = new Cidade("Munique", 800, 1500000);
        Cidade augsburg = new Cidade("Augsburg", 350, 300000);
        Cidade ingolstadt = new Cidade("Ingolstadt", 280, 140000);
        Set<Cidade> cidadesMunich = new HashSet<>(Set.of(munich, augsburg, ingolstadt));
        Estado baviera = new Estado("Baviera", cidadesMunich, munich);

        Cidade hamburg = new Cidade("Hamburgo", 700, 1900000);
        Cidade bremen = new Cidade("Bremen", 400, 570000);
        Cidade hannover = new Cidade("Hanover", 500, 540000);
        Set<Cidade> cidadesHamburg = new HashSet<>(Set.of(hamburg, bremen, hannover));
        Estado norteAlemanha = new Estado("Norte da Alemanha", cidadesHamburg, hamburg);

        Set<Estado> estadosAlemanha = new HashSet<>(Set.of(berlinEstado, baviera, norteAlemanha));
        Pais alemanha = new Pais("Alemanha", estadosAlemanha, berlim);

        // PAÍS 3 - ITÁLIA
        Cidade roma = new Cidade("Roma", 1000, 2800000);
        Cidade tivoli = new Cidade("Tivoli", 250, 57000);
        Cidade ostia = new Cidade("Ostia", 200, 70000);
        Set<Cidade> cidadesRoma = new HashSet<>(Set.of(roma, tivoli, ostia));
        Estado lazio = new Estado("Lazio", cidadesRoma, roma);

        Cidade milao = new Cidade("Milão", 600, 1400000);
        Cidade monza = new Cidade("Monza", 200, 120000);
        Cidade brescia = new Cidade("Bréscia", 350, 200000);
        Set<Cidade> cidadesMilao = new HashSet<>(Set.of(milao, monza, brescia));
        Estado lombardia = new Estado("Lombardia", cidadesMilao, milao);

        Cidade napoles = new Cidade("Nápoles", 500, 970000);
        Cidade sorrento = new Cidade("Sorrento", 150, 16000);
        Cidade pompei = new Cidade("Pompeia", 180, 25000);
        Set<Cidade> cidadesNapoles = new HashSet<>(Set.of(napoles, sorrento, pompei));
        Estado campania = new Estado("Campania", cidadesNapoles, napoles);

        Set<Estado> estadosItalia = new HashSet<>(Set.of(lazio, lombardia, campania));
        Pais italia = new Pais("Itália", estadosItalia, roma);

        Set<Pais> paisesEuropa = new HashSet<>(Set.of(franca, alemanha, italia));
        Continente europa = new Continente("Europa", paisesEuropa);

        // === CONTINENTE 3: ÁSIA ===
        // PAÍS 1 - JAPÃO
        Cidade toquio = new Cidade("Tóquio", 1200, 14000000);
        Cidade yokohama = new Cidade("Yokohama", 500, 3700000);
        Cidade chiba = new Cidade("Chiba", 400, 980000);
        Set<Cidade> cidadesToquio = new HashSet<>(Set.of(toquio, yokohama, chiba));
        Estado kanto = new Estado("Kantō", cidadesToquio, toquio);

        Cidade osaka = new Cidade("Osaka", 700, 2700000);
        Cidade kyoto = new Cidade("Kyoto", 450, 1460000);
        Cidade kobe = new Cidade("Kobe", 350, 1520000);
        Set<Cidade> cidadesOsaka = new HashSet<>(Set.of(osaka, kyoto, kobe));
        Estado kansai = new Estado("Kansai", cidadesOsaka, osaka);

        Cidade sapporo = new Cidade("Sapporo", 800, 1970000);
        Cidade hakodate = new Cidade("Hakodate", 300, 260000);
        Cidade asahikawa = new Cidade("Asahikawa", 400, 340000);
        Set<Cidade> cidadesSapporo = new HashSet<>(Set.of(sapporo, hakodate, asahikawa));
        Estado hokkaido = new Estado("Hokkaidō", cidadesSapporo, sapporo);

        Set<Estado> estadosJapao = new HashSet<>(Set.of(kanto, kansai, hokkaido));
        Pais japao = new Pais("Japão", estadosJapao, toquio);

        // PAÍS 2 - CHINA
        Cidade pequim = new Cidade("Pequim", 1500, 21000000);
        Cidade tianjin = new Cidade("Tianjin", 800, 14000000);
        Cidade shijiazhuang = new Cidade("Shijiazhuang", 600, 11000000);
        Set<Cidade> cidadesPequim = new HashSet<>(Set.of(pequim, tianjin, shijiazhuang));
        Estado hebei = new Estado("Hebei", cidadesPequim, pequim);

        Cidade xangai = new Cidade("Xangai", 1000, 25000000);
        Cidade suzhou = new Cidade("Suzhou", 500, 11000000);
        Cidade hangzhou = new Cidade("Hangzhou", 600, 10000000);
        Set<Cidade> cidadesXangai = new HashSet<>(Set.of(xangai, suzhou, hangzhou));
        Estado yangtze = new Estado("Delta do Yangtze", cidadesXangai, xangai);

        Cidade cantao = new Cidade("Cantão", 700, 15000000);
        Cidade shenzhen = new Cidade("Shenzhen", 500, 13000000);
        Cidade dongguan = new Cidade("Dongguan", 400, 8000000);
        Set<Cidade> cidadesCantao = new HashSet<>(Set.of(cantao, shenzhen, dongguan));
        Estado guangdong = new Estado("Guangdong", cidadesCantao, cantao);

        Set<Estado> estadosChina = new HashSet<>(Set.of(hebei, yangtze, guangdong));
        Pais china = new Pais("China", estadosChina, pequim);

        // PAÍS 3 - ÍNDIA
        Cidade novaDeli = new Cidade("Nova Déli", 900, 32000000);
        Cidade gurgaon = new Cidade("Gurgaon", 400, 1200000);
        Cidade noida = new Cidade("Noida", 300, 700000);
        Set<Cidade> cidadesDeli = new HashSet<>(Set.of(novaDeli, gurgaon, noida));
        Estado delhiNCR = new Estado("Delhi NCR", cidadesDeli, novaDeli);

        Cidade mumbai = new Cidade("Mumbai", 800, 21000000);
        Cidade pune = new Cidade("Pune", 500, 6500000);
        Cidade nashik = new Cidade("Nashik", 400, 1500000);
        Set<Cidade> cidadesMumbai = new HashSet<>(Set.of(mumbai, pune, nashik));
        Estado maharashtra = new Estado("Maharashtra", cidadesMumbai, mumbai);

        Cidade bangalore = new Cidade("Bangalore", 600, 12000000);
        Cidade mysore = new Cidade("Mysore", 350, 1000000);
        Cidade mangalore = new Cidade("Mangalore", 280, 600000);
        Set<Cidade> cidadesBangalore = new HashSet<>(Set.of(bangalore, mysore, mangalore));
        Estado karnataka = new Estado("Karnataka", cidadesBangalore, bangalore);

        Set<Estado> estadosIndia = new HashSet<>(Set.of(delhiNCR, maharashtra, karnataka));
        Pais india = new Pais("Índia", estadosIndia, novaDeli);

        Set<Pais> paisesAsia = new HashSet<>(Set.of(japao, china, india));
        Continente asia = new Continente("Ásia", paisesAsia);

        // === TODOS OS CONTINENTES ===
        Set<Continente> continentes = new HashSet<>(Set.of(americaSul, europa, asia));

        // === GERAR RELATÓRIO ===
        FiltroEntrega filtro = new FiltroEntrega();

        System.out.println("========================================");
        System.out.println("   RELATÓRIO DE ENTREGA - PAPAI NOEL DHL");
        System.out.println("========================================\n");

        Set<Continente> continentesValidos = filtro.filtrarEntrega(continentes);

        System.out.println("Total de continentes processados: " + continentesValidos.size());
        System.out.println();

        filtro.relatorio(continentesValidos);

        System.out.println("\n========================================");
        System.out.println("         FIM DO RELATÓRIO");
        System.out.println("========================================");
    }
}
