package p264e5;

import androidx.compose.p231ui.focus.C6094b;
import com.anilili.data.model.StudioNode;
import java.util.List;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p070I0.C1655x0;
import p070I0.InterfaceC1599e1;
import p078J.C1854e0;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;
import p342n0.InterfaceC10248g;

/* renamed from: e5.L */
/* loaded from: classes3.dex */
public final /* synthetic */ class C6966L implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f27955m;

    /* renamed from: n */
    public final /* synthetic */ C6961I0 f27956n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC1599e1 f27957o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC10248g f27958p;

    public /* synthetic */ C6966L(C6961I0 c6961i0, InterfaceC1599e1 interfaceC1599e1, InterfaceC10248g interfaceC10248g, int i8) {
        this.f27955m = i8;
        this.f27956n = c6961i0;
        this.f27957o = interfaceC1599e1;
        this.f27958p = interfaceC10248g;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f27955m) {
            case 0:
                AbstractC5444k.m9028h((C1854e0) obj, "$this$KeyboardActions");
                C6961I0 c6961i0 = this.f27956n;
                StudioNode studioNode = (StudioNode) AbstractC1147p.m2301M0((List) c6961i0.f27911C.getValue());
                if (studioNode != null) {
                    c6961i0.m12269t(studioNode);
                }
                InterfaceC1599e1 interfaceC1599e1 = this.f27957o;
                if (interfaceC1599e1 != null) {
                    ((C1655x0) interfaceC1599e1).m3563a();
                }
                ((C6094b) this.f27958p).m10262d(6);
                break;
            case 1:
                AbstractC5444k.m9028h((C1854e0) obj, "$this$KeyboardActions");
                this.f27956n.m12264o();
                InterfaceC1599e1 interfaceC1599e12 = this.f27957o;
                if (interfaceC1599e12 != null) {
                    ((C1655x0) interfaceC1599e12).m3563a();
                }
                ((C6094b) this.f27958p).m10262d(6);
                break;
            default:
                String str = (String) obj;
                AbstractC5444k.m9028h(str, "term");
                this.f27956n.m12255f(str);
                InterfaceC1599e1 interfaceC1599e13 = this.f27957o;
                if (interfaceC1599e13 != null) {
                    ((C1655x0) interfaceC1599e13).m3563a();
                }
                AbstractC7166j.m12510d(this.f27958p);
                break;
        }
        return C0900B.f3255a;
    }
}
