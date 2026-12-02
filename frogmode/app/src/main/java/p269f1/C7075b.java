package p269f1;

import java.util.HashMap;
import p041E6.C0900B;
import p062H0.C1351G;
import p062H0.InterfaceC1395m0;
import p070I0.C1627o;
import p070I0.C1660z;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p394t1.AbstractC10914J;

/* renamed from: f1.b */
/* loaded from: classes3.dex */
public final class C7075b extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f28440n;

    /* renamed from: o */
    public final /* synthetic */ AbstractC7080g f28441o;

    /* renamed from: p */
    public final /* synthetic */ C1351G f28442p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7075b(AbstractC7080g abstractC7080g, C1351G c1351g, int i8) {
        super(1);
        this.f28440n = i8;
        this.f28441o = abstractC7080g;
        this.f28442p = c1351g;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f28440n) {
            case 0:
                InterfaceC1395m0 interfaceC1395m0 = (InterfaceC1395m0) obj;
                C1660z c1660z = interfaceC1395m0 instanceof C1660z ? (C1660z) interfaceC1395m0 : null;
                AbstractC7080g abstractC7080g = this.f28441o;
                if (c1660z != null) {
                    HashMap<AbstractC7080g, C1351G> holderToLayoutNode = c1660z.getAndroidViewsHandler$ui_release().getHolderToLayoutNode();
                    C1351G c1351g = this.f28442p;
                    holderToLayoutNode.put(abstractC7080g, c1351g);
                    c1660z.getAndroidViewsHandler$ui_release().addView(abstractC7080g);
                    c1660z.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().put(c1351g, abstractC7080g);
                    abstractC7080g.setImportantForAccessibility(1);
                    AbstractC10914J.m17774h(abstractC7080g, new C1627o(c1660z, c1351g, c1660z));
                }
                if (abstractC7080g.getView().getParent() != abstractC7080g) {
                    abstractC7080g.addView(abstractC7080g.getView());
                }
                break;
            case 1:
                AbstractC7082i.m12405d(this.f28441o, this.f28442p);
                break;
            default:
                AbstractC7080g abstractC7080g2 = this.f28441o;
                AbstractC7082i.m12405d(abstractC7080g2, this.f28442p);
                ((C1660z) abstractC7080g2.f28466o).f5767G = true;
                break;
        }
        return C0900B.f3255a;
    }
}
