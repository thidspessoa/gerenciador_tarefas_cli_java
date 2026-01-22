package br.com.taskmanager.model;
import br.com.taskmanager.util.Constants;

public class Task {
    private int id;
    private String descricao;
    private Boolean completed;

    public Task(int id, String descricao, Boolean completed) {
        this.id = id;
        this.descricao = descricao;
        this.completed = completed;
    }

    @Override
    public String toString(){
        // Representação textual do objeto
        String status = completed
                ? Constants.STATUS_DONE
                : Constants.STATUS_PENDING;
        return "[" + id + "]" + descricao + " - " + status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Boolean getCompleted() { return completed; };

    public void setCompleted(Boolean completed) { this.completed = completed; }
}
