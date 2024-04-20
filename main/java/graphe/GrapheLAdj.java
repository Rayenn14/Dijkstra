package graphe;

import java.util.*;

public class GrapheLAdj extends Graphe {
    private record ArcAdjacence(String destination, int valuation) {}
    private Map<String, ArrayList<ArcAdjacence>> indices;
    public GrapheLAdj() {
        indices = new HashMap<>();
    }

    @Override
    public void ajouterSommet(String noeud) {
        if(!indices.containsKey(noeud)) {
            indices.put(noeud, new ArrayList<>());
        }
    }

    @Override
    public void ajouterArc(String source, String destination, Integer valeur) {
        ArrayList<ArcAdjacence> successeurs = indices.get(source);

        for(ArcAdjacence arc : successeurs) {
            if(arc.destination().equals(destination))
                throw new IllegalArgumentException("Un arc existe déjà entre les sommets : " + source + " et " + destination);
        }

        if (valeur < 0)
            throw new IllegalArgumentException("Les valuations ne doivent pas etre negatives " + valeur);
        if (!indices.containsKey(source)) {
            ajouterSommet(source);
        }
        if (!indices.containsKey(destination)) {
            ajouterSommet(destination);
        }
        indices.get(source).add(new ArcAdjacence(destination, valeur));
    }

    @Override
    public void oterSommet(String noeud) {
        indices.remove(noeud);
    }

    @Override
    public void oterArc(String source, String destination) {
        if(!indices.containsKey(source) || ! indices.containsKey(destination))
            throw new IllegalArgumentException("Sommet source et/ou sommet de destination introuvable : " + source + ", " + destination);

        boolean trouve = false;
        ArrayList<ArcAdjacence> succ = indices.get(source);
        for(int i = 0; i < succ.size(); ++i) {
            String dest = succ.get(i).destination();
            if(destination.equals(dest)) {
                succ.remove(i);
                trouve = true;
            }
        }
        if(!trouve)
            throw new IllegalArgumentException("Aucun arc n'existe entre les sommets : " + source + " et " + destination);
    }

    @Override
    public List<String> getSommets() {
        List<String> sommets = new ArrayList<>(indices.keySet());
        Collections.sort(sommets);
        return sommets;
    }

    @Override
    public List<String> getSucc(String sommet) {
        List<String> successors = new ArrayList<>();
        if (indices.containsKey(sommet)) {
            for (ArcAdjacence arc : indices.get(sommet)) {
                successors.add(arc.destination());
            }
        }
        return successors;
    }

    @Override
    public int getValuation(String src, String dest) {
        for(ArcAdjacence arc : indices.get(src)) {
            if(arc.destination().equals(dest))
                return arc.valuation();
        }
        return -1;
    }

    @Override
    public boolean contientSommet(String sommet) {
        return indices.containsKey(sommet);
    }

    @Override
    public boolean contientArc(String src, String dest) {
        if(indices.containsKey(src)) {
            for (ArcAdjacence arc : indices.get(src)) {
                if (arc.destination().equals(dest))
                    return true;
            }
        }
        return false;
    }
}


