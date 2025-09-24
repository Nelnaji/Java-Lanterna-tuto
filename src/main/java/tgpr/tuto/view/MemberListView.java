package tgpr.tuto.view;

import com.googlecode.lanterna.gui2.BasicWindow;
import tgpr.tuto.controller.MemberListController;
import java.util.List;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.gui2.*;
import tgpr.framework.ViewManager;
import tgpr.tuto.model.Member;


import static tgpr.framework.Tools.*;

public class MemberListView extends BasicWindow {

    private final MemberListController controller;
    private final ObjectTable<Member> table;

    public MemberListView(MemberListController controller) {
        this.controller = controller;

        setTitle("Welcome to MSN");
        setHints(List.of(Hint.EXPANDED));

        // Le panel 'root' est le composant racine de la fenêtre (il contiendra tous les autres composants)
        Panel root = new Panel();
        setComponent(root);

        // ajoute une ligne vide
        new EmptySpace().addTo(root);

        // crée un tableau de données pour l'affichage des membres
        table = new ObjectTable<>(
                new ColumnSpec<>("Pseudo", Member::getPseudo),
                new ColumnSpec<>("Profile", m -> ifNull(m.getProfile(), "")),
                new ColumnSpec<Member>("Birth Date", m -> asString(m.getBirthdate())),
                new ColumnSpec<Member>("Role", m -> m.isAdmin() ? "Admin" : "Member")
        );
        // ajoute le tableau au root panel
        root.addComponent(table);
        // spécifie que le tableau doit avoir la même largeur que le terminal et une hauteur de 15 lignes
        table.setPreferredSize(new TerminalSize(ViewManager.getTerminalColumns(), 15));


        new EmptySpace().addTo(root);

        // crée un bouton pour l'ajout d'un membre et lui associe une fonction lambda qui sera appelée
        // quand on clique sur le bouton
        var btnAddMember = new Button("Add Member", () -> {

            Member m = controller.addMember();
            if (m != null)
                reloadData();
        }).addTo(root);




        // charge les données dans la table
        reloadData();




    }

    public void reloadData() {
        // vide le tableau
        table.clear();
        // demande au contrôleur la liste des membres
        var members = controller.getMembers();
        // ajoute l'ensemble des membres au tableau
        table.add(members);
    }


}