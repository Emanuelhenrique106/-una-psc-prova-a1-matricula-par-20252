// EMANUEL HENRIQUE SIGARI
// RA: 32529998

public class Main {
    public static void main(String[] args) {
    
    // APLICATIVO MENSAGEM INDIANO    
        // INICIALIZAÇAO E ARMAZENAMENTO DE DADOS (ARRAYS)
        // ARRAYS COM DOWLOADS DIARIOS
        // DIAS DE SEMANA EM ARRAYS 
        // ULTILIZAR ARRAYS E VETORES
        //
        

      // RESQUISITO NUMERO 1 ULTILIZAR ARRAY COM O NOME downloadsDiarios
    
        int[] downloadsDiarios = {850000, 1050000, 1100000, 950000, 1200000, 1000000, 850000};
        
        // ULTILIZAR ARRAYS COM STRING E COLOCAR O NOME DE DiasDaSemana
        String[] DiasDaSemana = {"Dom", "Seg", "Ter", "Qua", "Qui", "Sex", "Sab"};

        System.out.println("---- Análise de Crescimento Arattai ----");
        // ANALISE DE CRECIMENTO DO ARRAY 
        

        // REQUISSITOS 2)--- TOTAL DOWLOADS
        int totalDownloads = 0;
        for (int downloads : downloadsDiarios) {
            totalDownloads += downloads;
        }
        System.out.println("Total de downloads da semana: " + totalDownloads + "\n");


        // REQUISITO 3)---INDENTIFICAÇAO DE PICO
        System.out.println ("------ INDENTIFICAÇAO DE PICO -----");
        
        int pico = downloadsDiarios[0]; // PICO DOWLOADS DIARIOS
        
        int minimo = downloadsDiarios[0]; // MINIMO DE DOWLOADS DIARIOS
        
        String diaPico = DiasDaSemana[0]; // DIA DE PICO
        
        String diaMinimo = DiasDaSemana[0]; // DIA MINIMO DA SEMANA 

        for (int i = 0; i < downloadsDiarios.length; i++) { // USO DA FUNÇAO FOR COM LENGTH PARAFACILITAR A LEITURA DOS ARRAYS 
            
            
            // NESSE BLOCO USEI 2 IF, PARA FACILITAR ESSA DIFERENÇA
            
            if (downloadsDiarios[i] > pico) {
                
                pico = downloadsDiarios[i];
                
                diaPico = DiasDaSemana[i];
            }
            if (downloadsDiarios[i] < minimo) {
                
                
                minimo = downloadsDiarios[i];
                
                diaMinimo = DiasDaSemana[i];
            }
        }

        System.out.println("---- RESULTADO FINAL DA ANALISE ----\n");
        System.out.println("DOWNLOADS DE DIAS DE PICO: " + diaPico + " , " + pico + " downloads");
        System.out.println("MINIMO DE DIAS DOWNLOAD: " + diaMinimo + " , " + minimo + " downloads");
        
        

      // REQUISITO 4)---
      
        int meta = 1000000;
        int diasAcimaDaMeta = 0;
        

        System.out.println("Análise de Metas: " + meta + "):");
        for (int i = 0; i < downloadsDiarios.length; i++) {
            
            
            
            int valorDia = downloadsDiarios[i];
            if (valorDia > meta) {
                
                
                System.out.println("- " + DiasDaSemana[i] + "SUCESSO (" + valorDia + " downloads)");
                diasAcimaDaMeta++;
            } else {
                System.out.println("- " + DiasDaSemana[i] + ": Não atingiu (" + valorDia + " downloads)");
                
                
            }
        }

        System.out.println(" [ ANALISE FINAL ] Arattai superou a meta diária em " + diasAcimaDaMeta + " dias esta semana.");
    }
}