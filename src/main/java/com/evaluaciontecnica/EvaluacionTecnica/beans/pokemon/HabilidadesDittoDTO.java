package com.evaluaciontecnica.EvaluacionTecnica.beans.pokemon;

public class HabilidadesDittoDTO {
    private Habilidad ability;
    private String is_hidden;
    private String slot;

    public Habilidad getAbility() {
        return ability;
    }

    public void setAbility(Habilidad ability) {
        this.ability = ability;
    }

    public String getIs_hidden() {
        return is_hidden;
    }

    public void setIs_hidden(String is_hidden) {
        this.is_hidden = is_hidden;
    }

    public String getSlot() {
        return slot;
    }

    public void setSlot(String slot) {
        this.slot = slot;
    }
}
