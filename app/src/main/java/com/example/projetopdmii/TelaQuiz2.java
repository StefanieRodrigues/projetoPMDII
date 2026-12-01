package com.example.projetopdmii;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class TelaQuiz2 extends AppCompatActivity {
    private ArrayList<Pergunta> lista;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_tela_quiz3);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        lista = new ArrayList<Pergunta>();
        carregarPerguntas();
    }
    public void carregarPerguntas (){
        lista.add(new Pergunta("Em que ano Michael Jackson nasceu?",  "1955", "1958", "1960","1962", "1950", "B"));
        lista.add(new Pergunta("Qual era o apelido mundialmente conhecido de Michael Jackson?",  "Rei do Rock", "Rei da Música", "Rei do Pop","Príncipe do Pop", "Rei do Soul", "C"));
        lista.add(new Pergunta("Em qual cidade Michael Jackson nasceu?",  "Los Angeles", "Nova York", "Chicago","Gary", "Miami", "D"));
        lista.add(new Pergunta("Qual era o nome do grupo musical em que Michael começou sua carreira?",  "The Beatles", "Jackson 5", "Bonde do Tigrão","The Supremes", "O Bonde das Maravilhas", "B"));
        lista.add(new Pergunta("Qual foi o álbum mais vendido de Michael Jackson?",  "Bad", "Dangerous", "Te Ensinei Certinho","Thriller", "Vampiro de Madureira", "D"));
        lista.add(new Pergunta("Em que ano foi lançado o álbum Thriller?",  "1979", "1980", "1982","1985", "1987", "C"));
        lista.add(new Pergunta("Qual música começa com o famoso videoclipe em que Michael Jackson aparece em um cemitério e se transforma em zumbi?",  "Bad", "Thriller", "Beat it","Smooth Criminal", "Ghosts", "B"));
        lista.add(new Pergunta("Qual era o nome do famoso passo de dança em que Michael Jackson parecia deslizar para trás?",  "Moonwalk", "Passinho do Romano", "Breakdance","Quadradinho de 8", "Passinho do Jamal", "A"));
        lista.add(new Pergunta("Qual música de Michael Jackson apresenta o famoso videoclipe com gangues rivais?",  "Billie Jean", "Earth Song", "Beat It","Black or White", "Remember the Time", "C"));
        lista.add(new Pergunta("Qual era o nome do rancho onde Michael Jackson morava?",  "Dreamland", "Neverland", "Wonderland","Crackolandia", "Disneyland", "B"));
        lista.add(new Pergunta("Qual cantora participou da música 'Say Say Say' com Michael Jackson?",  "Madonna", "Whitney Houston", "Mariah Carey","Nenhuma das alternativas", "MC Carol", "D"));
        lista.add(new Pergunta("Qual era o nome do pai de Michael Jackson?",  "Joseph Jackson", "John Jackson", "James Jackson","Batman Jacson", "Edward Jackson", "A"));
        lista.add(new Pergunta("Qual música de Michael Jackson fala sobre a preservação do meio ambiente?",  "Dirty Diana", "Earth Song", "Bad","You Are Not Alone", "The Way You Make Me Feel", "B"));
        lista.add(new Pergunta("Em qual ano Michael Jackson faleceu?",  "2007", "2008", "2009","2010", "2011", "C"));
        lista.add(new Pergunta("Qual era o nome do último álbum de estúdio lançado enquanto Michael Jackson ainda estava vivo?",  " Invincible", "Cry Baby", "Thriller","Off the Wall", "Bad", "A"));
    }
}