package com.ulbra.cadastro;

import android.app.AlertDialog;
import android.widget.Button;
import android.widget.TextView;

public class TelaListagemUsuarios {
    MainActivity act;
    TelaPrincipal tela_principal;
    Button btanterior, btproximo, btfechar;
    TextView txtnome, txttelefone, txtendereco, txtstatus;
    int index;

    public TelaListagemUsuarios(MainActivity act, TelaPrincipal tela_principal) {
        this.act = act;
        this.tela_principal = tela_principal;
    }

    public void CarregarTela() {
        if (act.getRegistros().size() == 0) {
            new AlertDialog.Builder(act)
                    .setTitle("Aviso")
                    .setMessage("Nenhum usuário cadastrado.")
                    .setNeutralButton("OK", null)
                    .show();
            return;
        }

        index = 0;
        act.setContentView(R.layout.listagem_usuarios_cadastrados);

        btanterior = act.findViewById(R.id.btanterior);
        btproximo = act.findViewById(R.id.btproximo);
        btfechar = act.findViewById(R.id.btfechar);
        txtnome = act.findViewById(R.id.txtnome);
        txttelefone = act.findViewById(R.id.txttelefone);
        txtendereco = act.findViewById(R.id.txtendereco);
        txtstatus = act.findViewById(R.id.txtstatus);

        PreencheCampos(index);
        AtualizaStatus(index);

        btanterior.setOnClickListener(v -> {
            if (index > 0) {
                index--;
                PreencheCampos(index);
                AtualizaStatus(index);
            }
        });

        btproximo.setOnClickListener(v -> {
            if (index < act.getRegistros().size() - 1) {
                index++;
                PreencheCampos(index);
                AtualizaStatus(index);
            }
        });

        btfechar.setOnClickListener(v -> tela_principal.CarregarTela());
    }

    private void PreencheCampos(int idx) {
        Registro r = act.getRegistros().get(idx);
        txtnome.setText("Nome: " + r.getNome());
        txttelefone.setText("Telefone: " + r.getTelefone());
        txtendereco.setText("Endereço: " + r.getEndereco());
    }

    private void AtualizaStatus(int idx) {
        int total = act.getRegistros().size();
        txtstatus.setText("Registro " + (idx + 1) + "/" + total);
    }
}
