package com.evaluaciontecnica.EvaluacionTecnica.beans.pokemon;

public class IndicesDeJuegoDTO {
    private String game_index;
    private Version version;

    public String getGame_index() {
        return game_index;
    }

    public void setGame_index(String game_index) {
        this.game_index = game_index;
    }

    public Version getVersion() {
        return version;
    }

    public void setVersion(Version version) {
        this.version = version;
    }
}
