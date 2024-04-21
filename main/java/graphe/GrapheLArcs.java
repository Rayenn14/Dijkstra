package graphe;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

public class GrapheLArcs extends Graphe {
    private List<String> sommets;
    private List<Arc> arcs;

    public GrapheLArcs() {
        this.sommets = new ArrayList<>();
        this.arcs = new ArrayList<>();
    }

    public GrapheLArcs(String str) {
        this();
        this.peupler(str);
    }

    @Override
    public void ajouterSommet(String noeud) {
        if(!sommets.contains(noeud))
            sommets.add(noeud);
    }
    @Override
    public void ajouterArc(String source, String destination, Integer valeur) {
        if (!sommets.contains(source)) {
            ajouterSommet(source);
        }
        if (!sommets.contains(destination)) {
            ajouterSommet(destination);
        }
        for(Arc arc : arcs)
            if(arc.getSource().equals(source) && arc.getDestination().equals(destination))
                throw new IllegalArgumentException("Un arc existe déjà entre les sommets : " + source + " et " + destination);
        if(valeur < 0)
            throw new IllegalArgumentException("Les valuations ne doivent pas etre negatives " + valeur);

        arcs.add(new Arc(source, destination, valeur));
    }
    public List<String> getSommets() {
        List<String> listSommet = new ArrayList<>(sommets);
        Collections.sort(listSommet);
        return listSommet;
    }

    @Override
    public boolean contientSommet(String sommet) {
        return sommets.contains(sommet);
    }

    @Override
    public boolean contientArc(String src, String dest) {

        for(Arc arc : arcs) {
            if(arc.getSource().equals(src)
                && arc.getDestination().equals(dest))
                return true;
        }
        return false;
    }

    @Override
    public int getValuation(String src, String dest) {
        for(Arc arc : arcs) {
            if(arc.getSource().equals(src)
                    && arc.getDestination().equals(dest))
                return arc.getValuation();
        }
        return -1;
    }


    @Override
    public List<String> getSucc(String sommet) {
        List<String> successeurs = new ArrayList<>();
        for (Arc arc : arcs) {
            if(arc.getSource().equals(sommet))
                successeurs.add(arc.getDestination());
        }
        return successeurs;
    }

    @Override
    public void oterSommet(String noeud) {
        if (sommets.contains(noeud)) {
            sommets.remove(noeud);

            for (int i = 0; i < arcs.size(); ++i) {
                String src = arcs.get(i).getSource();
                String dest = arcs.get(i).getDestination();
                if(src.equals(noeud) || dest.equals(noeud))
                    arcs.remove(i);
            }
        }
    }

    @Override
    public void oterArc(String source, String destination) {
        if (sommets.contains(source) && sommets.contains(destination)) {
            boolean trouve = false;
            for(int i = 0; i < arcs.size(); ++i) {
                String src = arcs.get(i).getSource();
                String dest = arcs.get(i).getDestination();
                if(source.equals(src) && destination.equals(dest)) {
                    arcs.remove(i);
                    trouve = true;
                }
            }
            if(!trouve)
                throw new IllegalArgumentException("Aucun arc n'existe entre les sommets : " + source + " et " + destination);
        } else {
            throw new IllegalArgumentException("Sommet source et/ou sommet de destination introuvable : " + source + ", " + destination);
        }
    }
}
