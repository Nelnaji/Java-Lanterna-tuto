package tgpr.tuto.controller;

import tgpr.framework.Controller;
import tgpr.tuto.model.Member;
import tgpr.tuto.view.MemberListView;

import java.util.List;

public class MemberListController extends Controller<MemberListView> {

    public Member addMember() {
        var controller = new EditMemberController();
        navigateTo(controller);
        return controller.getMember();
    }
    private List<Member> members;

    @Override
    public MemberListView getView() {
        return new MemberListView(this);
    }

    public List<Member> getMembers() {
        return Member.getAll();
    }
}
