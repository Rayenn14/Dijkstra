package graphe;

import java.util.*;

public class GrapheHHAdj extends Graphe {
    private final Map<String, Map<String, Integer>> map;

    public GrapheHHAdj() {
        this.map = new HashMap<>();
    }

    @Override
    public void ajouterSommet(String noeud) {
        map.putIfAbsent(noeud, new HashMap<>());
    }

    @Override
    public void ajouterArc(String source, String destination, Integer valeur) {
        if (valeur < 0)
            throw new IllegalArgumentException("Les valuations ne doivent pas être négatives: " + valeur);

        ajouterSommet(source);
        ajouterSommet(destination);

        Map<String, Integer> arcs = map.get(source);
        if (arcs.containsKey(destination))
            throw new IllegalArgumentException("Un arc existe déjà entre les sommets: " + source + " et " + destination);

        arcs.put(destination, valeur);
    }

    @Override
    public void oterSommet(String noeud) {
        map.values().forEach(arc -> arc.remove(noeud));
        map.remove(noeud);
    }

    @Override
    public void oterArc(String source, String destination) {
        Map<String, Integer> arcs = map.get(source);
        if (arcs == null || !arcs.containsKey(destination))
            throw new IllegalArgumentException("Aucun arc n'existe entre les sommets: " + source + " et " + destination);

        arcs.remove(destination);
    }

    @Override
    public List<String> getSommets() {
        return new ArrayList<>(map.keySet());
    }

    @Override
    public List<String> getSucc(String sommet) {
        Map<String, Integer> arcs = map.get(sommet);
        return arcs != null ? new ArrayList<>(arcs.keySet()) : Collections.emptyList();
    }

    @Override
    public int getValuation(String src, String dest) {
        Map<String, Integer> arcs = map.get(src);
        if (arcs != null && arcs.containsKey(dest)) {
            return arcs.get(dest);
        }
        throw new IllegalArgumentException("Aucun arc n'existe entre les sommets: " + src + " et " + dest);
    }

    @Override
    public boolean contientSommet(String sommet) {
        return map.containsKey(sommet);
    }

    @Override
    public boolean contientArc(String src, String dest) {
        Map<String, Integer> arcs = map.get(src);
        return arcs != null && arcs.containsKey(dest);
    }
}
