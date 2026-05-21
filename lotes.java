void main() {
    int lotes = 0;
    int total = 0;
    double media = 0;
    int continuar = 1;
    while (continuar == 1){
        int quant = Integer.parseInt(IO.readln("Quantas peças foram encontradas no " + (lotes+1) + "º lote? "));
        if (quant < 0){
            break;
        } else {
            lotes++;
        }
        total = total + quant;
        IO.println("Deseja continuar?");
        IO.println("[1]Sim [2]Não");
        continuar = Integer.parseInt(IO.readln("Resposta: "));
    }
    media = total/lotes;
    IO.println("Lotes analisados: " + lotes);
    IO.println("Peças defeituosas encontradas no total: " + total);
    IO.println("Média: " + media);
     if (media <= 2){
        IO.println("Máquina Regulada (Excelente)");
     }
     if ((media >= 2.1) && (media <= 5)){
        IO.println("Alerta: Necessita de Manutenção Preventiva");
     }
     if (media > 5){
        IO.println("Paragem Crítica: Máquina Danificada");
     }
}
