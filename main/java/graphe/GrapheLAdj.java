package graphe;

import java.util.*;

public class GrapheLAdj extends Graphe {
    private HashMap<String, HashMap<String, Integer>> listeAdj;

    public GrapheLAdj() {
        this.listeAdj = new HashMap<>();
    }

    public GrapheLAdj(String str) {
        this();
        this.peupler(str);
    }

    @Override
    public void ajouterSommet(String noeud) {
        if (!listeAdj.containsKey(noeud))
            listeAdj.put(noeud, new HashMap<>());
    }

    @Override
    public void ajouterArc(String source, String destination, Integer valeur) {
        if (listeAdj.containsKey(source) && listeAdj.get(source).containsKey(destination))
            throw new IllegalArgumentException("Un arc existe déjà entre les sommets : " + source + " et " + destination);
        if (valeur < 0)
            throw new IllegalArgumentException("Les valuations ne doivent pas etre negatives " + valeur);

        if (!listeAdj.containsKey(source)) {
            ajouterSommet(source);
        }
        if (!listeAdj.containsKey(destination)) {
            ajouterSommet(destination);
        }
        listeAdj.get(source).put(destination, valeur);
    }

    @Override
    public void oterSommet(String noeud) {
        for (Map.Entry<String, HashMap<String, Integer>> entry : listeAdj.entrySet()) {
            HashMap<String, Integer> arcs = entry.getValue();
            arcs.remove(noeud);
        }

        listeAdj.remove(noeud);
    }


    @Override
    public void oterArc(String source, String destination) {
        if (!listeAdj.containsKey(source) || !listeAdj.containsKey(destination))
            throw new IllegalArgumentException("Sommet source et/ou sommet de destination introuvable : " + source + ", " + destination);

        if (!listeAdj.get(source).containsKey(destination))
            throw new IllegalArgumentException("Aucun arc n'existe entre les sommets : " + source + " et " + destination);

        listeAdj.get(source).remove(destination);
    }

    @Override
    public List<String> getSommets() {
        ArrayList<String> tmpSommets = new ArrayList<>(listeAdj.keySet());
        Collections.sort(tmpSommets);
        return tmpSommets;
    }

    @Override
    public List<String> getSucc(String sommet) {
        ArrayList<String> tmpSucc = new ArrayList<>(listeAdj.get(sommet).keySet());
        Collections.sort(tmpSucc);
        return tmpSucc;
    }

    @Override
    public int getValuation(String src, String dest) {
        if(!listeAdj.get(src).containsKey(dest))
            return -1;
        return listeAdj.get(src).get(dest);
    }

    @Override
    public boolean contientSommet(String sommet) {
        return listeAdj.containsKey(sommet);
    }

    @Override
    public boolean contientArc(String src, String dest) {
        return listeAdj.containsKey(src) && listeAdj.get(src).containsKey(dest);
    }
}