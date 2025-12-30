package com.evaluaciontecnica.EvaluacionTecnica.beans.pokemon;

import java.util.List;

public class RespuestaDittoDTO {
    private List<HabilidadesDittoDTO> abilities;
    private String base_experience;
    private CriasDTO cries;
    private List<FormasDTO> forms;
    private List<IndicesDeJuegoDTO> game_indices;

    public List<HabilidadesDittoDTO> getAbilities() {
        return abilities;
    }

    public void setAbilities(List<HabilidadesDittoDTO> abilities) {
        this.abilities = abilities;
    }

    public String getBase_experience() {
        return base_experience;
    }

    public void setBase_experience(String base_experience) {
        this.base_experience = base_experience;
    }

    public CriasDTO getCries() {
        return cries;
    }

    public void setCries(CriasDTO cries) {
        this.cries = cries;
    }

    public List<FormasDTO> getForms() {
        return forms;
    }

    public void setForms(List<FormasDTO> forms) {
        this.forms = forms;
    }

    public List<IndicesDeJuegoDTO> getGame_indices() {
        return game_indices;
    }

    public void setGame_indices(List<IndicesDeJuegoDTO> game_indices) {
        this.game_indices = game_indices;
    }
}
