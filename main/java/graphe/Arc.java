package graphe;

import java.util.Objects;

public class Arc {
    private String source, destination;
    private int valuation;
    public Arc(String source, String destination, int valuation) {
        this.source = source;
        this.destination = destination;
        this.valuation = valuation;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public Integer getValuation() {
        return valuation;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        Arc arc = (Arc) obj;
        return source.equals(arc.source) &&
                destination.equals(arc.destination);
    }

    @Override
    public int hashCode() {
        return Objects.hash(source, destination, valuation);
    }
}
