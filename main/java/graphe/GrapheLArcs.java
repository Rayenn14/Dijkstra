package graphe;

import java.util.*;

public class GrapheLArcs extends Graphe {
    private Set<String> sommets;
    private List<Arc> arcs;

    public GrapheLArcs() {
        this.sommets = new HashSet<>();
        this.arcs = new ArrayList<>();
    }

    @Override
    public void ajouterSommet(String noeud) {
        sommets.add(noeud);
    }

    @Override
    public void ajouterArc(String source, String destination, Integer valeur) {
        ajouterSommet(source);
        ajouterSommet(destination);

        for (Arc arc : arcs) {
            if (arc.getSource().equals(source) && arc.getDestination().equals(destination)) {
                throw new IllegalArgumentException("Un arc existe déjà entre les sommets : " + source + " et " + destination);
            }
        }

        if (valeur < 0) {
            throw new IllegalArgumentException("Les valuations ne doivent pas être négatives : " + valeur);
        }

        arcs.add(new Arc(source, destination, valeur));
    }

    @Override
    public List<String> getSommets() {
        List<String> sortedSommets = new ArrayList<>(sommets);
        Collections.sort(sortedSommets);
        return sortedSommets;
    }

    @Override
    public boolean contientSommet(String sommet) {
        return sommets.contains(sommet);
    }

    @Override
    public boolean contientArc(String src, String dest) {
        for (Arc arc : arcs) {
            if (arc.getSource().equals(src) && arc.getDestination().equals(dest)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public int getValuation(String src, String dest) {
        for (Arc arc : arcs) {
            if (arc.getSource().equals(src) && arc.getDestination().equals(dest)) {
                return arc.getValuation();
            }
        }
        return -1;
    }

    @Override
    public List<String> getSucc(String sommet) {
        List<String> successeurs = new ArrayList<>();
        for (Arc arc : arcs) {
            if (arc.getSource().equals(sommet)) {
                successeurs.add(arc.getDestination());
            }
        }
        return successeurs;
    }

    @Override
    public void oterSommet(String noeud) {
        sommets.remove(noeud);
        arcs.removeIf(arc -> arc.getSource().equals(noeud) || arc.getDestination().equals(noeud));
    }


    @Override
    public void oterArc(String source, String destination) {
        boolean arcRemoved = arcs.removeIf(arc -> arc.getSource().equals(source) && arc.getDestination().equals(destination));
        if (!arcRemoved) {
            throw new IllegalArgumentException("Aucun arc n'existe entre les sommets : " + source + " et " + destination);
        }
    }

}
