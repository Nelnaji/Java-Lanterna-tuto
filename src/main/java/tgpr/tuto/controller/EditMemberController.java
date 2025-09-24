package tgpr.tuto.controller;

import tgpr.framework.Controller;
import tgpr.tuto.model.Member;
import tgpr.tuto.view.EditMemberView;

public class EditMemberController extends Controller<EditMemberView> {
    private final EditMemberView view;
    private Member member;
    private final boolean isNew;

    public EditMemberController() {
        this(null);
    }

    public EditMemberController(Member member) {
        this.member = member;
        isNew = member == null;
        view = new EditMemberView(this, member);
    }

    @Override
    public EditMemberView getView() {
        return view;
    }

    public Member getMember() {
        return member;
    }
}
