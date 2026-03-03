package orville.vaisseau.visitor;

public interface VisitableComposant {
    void accept(ComposantVisitor visitor);
    
}
