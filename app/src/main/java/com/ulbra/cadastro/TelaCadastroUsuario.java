package com.ulbra.cadastro;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.widget.Button;
import android.widget.EditText;

public class TelaCadastroUsuario {
    MainActivity act;
    EditText ednome, edtelefone, edendereco;
    Button btcadastrar, btcancelar_cadastro;
    TelaPrincipal tela_principal;

    public TelaCadastroUsuario(MainActivity act, TelaPrincipal tela_principal) {
        this.act = act;
        this.tela_principal = tela_principal;
    }

    public void CarregarTela() {
        act.setContentView(R.layout.cadastro_de_usuarios);

        ednome = act.findViewById(R.id.ednome);
        edtelefone = act.findViewById(R.id.edtelefone);
        edendereco = act.findViewById(R.id.edendereco);
        btcadastrar = act.findViewById(R.id.btcadastrar);
        btcancelar_cadastro = act.findViewById(R.id.btcancelar_cadastro);

        btcadastrar.setOnClickListener(v -> {
            AlertDialog.Builder dialogo = new AlertDialog.Builder(act);
            dialogo.setTitle("Aviso");
            dialogo.setMessage("Cadastrar usuário?");
            dialogo.setNegativeButton("Não", null);
            dialogo.setPositiveButton("Sim", (dialog, which) -> {
                String nome = ednome.getText().toString();
                String telefone = edtelefone.getText().toString();
                String endereco = edendereco.getText().toString();

                act.getRegistros().add(new Registro(nome, endereco, telefone));
                act.ExibirMensagem("Cadastro efetuado com sucesso.");
                tela_principal.CarregarTela();
            });
            dialogo.show();
        });

        btcancelar_cadastro.setOnClickListener(v -> {
            AlertDialog.Builder dialogo = new AlertDialog.Builder(act);
            dialogo.setTitle("Aviso");
            dialogo.setMessage("Cancelar cadastro?");
            dialogo.setNegativeButton("Não", null);
            dialogo.setPositiveButton("Sim", (dialog, which) -> tela_principal.CarregarTela());
            dialogo.show();
        });
    }
}
