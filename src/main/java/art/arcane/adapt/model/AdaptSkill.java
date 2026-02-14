package art.arcane.adapt.model;

public class AdaptSkill {
    public transient final String id;
    public transient final String name;
    public XPContainer xpContainer = new XPContainer();
    
    public AdaptSkill(String id, String name) {
        this.id = id;
        this.name = name;
    }
}
