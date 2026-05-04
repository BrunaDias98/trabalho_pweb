package br.edu.ifg.luziania.reserva_salas.model.enums;



public enum HorarioTurno {
    T1("08:00 - 10:00", "MATUTINO"),
    T2("10:00 - 12:00", "MATUTINO"),
    T3("13:00 - 15:00", "VESPERTINO"),
    T4("15:00 - 17:00", "VESPERTINO"),
    T5("18:00 - 20:00", "NOTURNO"),
    T6("20:00 - 22:00", "NOTURNO");

    private final String label;
    private final String periodo;

    HorarioTurno(String label, String periodo) {
        this.label = label;
        this.periodo = periodo;
    }

    public String getLabel() { return label; }
    public String getPeriodo() { return periodo; }
}