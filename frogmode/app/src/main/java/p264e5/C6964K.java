package p264e5;

import androidx.compose.p231ui.focus.C6094b;
import com.anilili.data.model.StudioNode;
import java.util.List;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p186V6.InterfaceC5040a;
import p342n0.InterfaceC10248g;

/* renamed from: e5.K */
/* loaded from: classes3.dex */
public final /* synthetic */ class C6964K implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f27950m;

    /* renamed from: n */
    public final /* synthetic */ C6961I0 f27951n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC10248g f27952o;

    public /* synthetic */ C6964K(C6961I0 c6961i0, InterfaceC10248g interfaceC10248g, int i8) {
        this.f27950m = i8;
        this.f27951n = c6961i0;
        this.f27952o = interfaceC10248g;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f27950m) {
            case 0:
                C6961I0 c6961i0 = this.f27951n;
                StudioNode studioNode = (StudioNode) AbstractC1147p.m2301M0((List) c6961i0.f27911C.getValue());
                if (studioNode != null) {
                    c6961i0.m12269t(studioNode);
                }
                ((C6094b) this.f27952o).m10262d(6);
                break;
            case 1:
                this.f27951n.m12264o();
                ((C6094b) this.f27952o).m10262d(6);
                break;
            default:
                this.f27951n.m12259j();
                ((C6094b) this.f27952o).m10262d(6);
                break;
        }
        return C0900B.f3255a;
    }
}
