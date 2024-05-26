package graphe;

import java.util.*;

public class GrapheLAdj extends Graphe {
    private Map<String, List<Arc>> adjacencyList;

    public GrapheLAdj() {
        super();
        this.adjacencyList = new HashMap<>();
    }

    @Override
    public void ajouterSommet(String sommet) {
        if (!this.adjacencyList.containsKey(sommet)) {
            this.adjacencyList.put(sommet, new ArrayList<>());
        }
    }

    @Override
    public void ajouterArc(String source, String destination, Integer valeur) {
        if (valeur < 0)
            throw new IllegalArgumentException("Les valuations ne doivent pas être négatives: " + valeur);

        ajouterSommet(source);
        ajouterSommet(destination);

        List<Arc> arcs = adjacencyList.get(source);
        for (Arc arc : arcs) {
            if (arc.getDestination().equals(destination)) {
                throw new IllegalArgumentException("Un arc existe déjà entre les sommets: " + source + " et " + destination);
            }
        }
        Arc arc = new Arc(source, destination, valeur);
        arcs.add(arc);
    }


    @Override
    public void oterSommet(String sommet) {
        if (this.adjacencyList.containsKey(sommet)) {
            this.adjacencyList.remove(sommet);
            for (List<Arc> arcs : this.adjacencyList.values()) {
                arcs.removeIf(arc -> arc.getDestination().equals(sommet));
            }
        }
    }

    @Override
    public void oterArc(String source, String destination) {
        if (!adjacencyList.containsKey(source))
            throw new IllegalArgumentException("Sommet source et/ou sommet de destination introuvable : " + source + ", " + destination);

        List<Arc> arcs = adjacencyList.get(source);
        boolean arcFind = false;
        for (Arc arc : arcs)
            if (arc.getDestination().equals(destination)) {
                arcs.remove(arc);
                arcFind = true;
            }

        if (!arcFind)
            throw new IllegalArgumentException("Aucun arc n'existe entre les sommets: " + source + " et " + destination);
    }

    @Override
    public List<String> getSommets() {
        return new ArrayList<>(this.adjacencyList.keySet());
    }

    @Override
    public List<String> getSucc(String sommet) {
        if (this.adjacencyList.containsKey(sommet)) {
            List<String> successeurs = new ArrayList<>();
            for (Arc arc : this.adjacencyList.get(sommet)) {
                successeurs.add(arc.getDestination());
            }
            return successeurs;
        } else {
            throw new IllegalArgumentException("Le sommet n'existe pas.");
        }
    }

    @Override
    public int getValuation(String src, String dest) {
        for (Arc arc : this.adjacencyList.get(src)) {
            if (arc.getDestination().equals(dest)) {
                return arc.getValuation();
            }
        }
        throw new IllegalArgumentException("Aucun arc n'existe entre les sommets: " + src + " et " + dest);
    }

    @Override
    public boolean contientSommet(String sommet) {
        return this.adjacencyList.containsKey(sommet);
    }

    @Override
    public boolean contientArc(String src, String dest) {
        if (this.adjacencyList.containsKey(src)) {
            for (Arc arc : this.adjacencyList.get(src)) {
                if (arc.getDestination().equals(dest)) {
                    return true;
                }
            }
        }
        return false;
    }
}