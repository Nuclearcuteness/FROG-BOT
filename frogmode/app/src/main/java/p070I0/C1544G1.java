package p070I0;

import android.view.View;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import com.frogmode.skeleton.R;
import java.util.Set;
import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5080D0;
import p188W.C5084F0;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p204X6.InterfaceC5668a;
import p204X6.InterfaceC5673f;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p286h0.AbstractC7526b;

/* renamed from: I0.G1 */
/* loaded from: classes.dex */
public final class C1544G1 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f5423n;

    /* renamed from: o */
    public final /* synthetic */ C1547H1 f5424o;

    /* renamed from: p */
    public final /* synthetic */ C6928a f5425p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1544G1(C1547H1 c1547h1, C6928a c6928a, int i8) {
        super(2);
        this.f5423n = i8;
        this.f5424o = c1547h1;
        this.f5425p = c6928a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f5423n) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AndroidCompositionLocals_androidKt.m10277a(this.f5424o.f5434m, this.f5425p, c5155q, 0);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    C1547H1 c1547h1 = this.f5424o;
                    Object tag = c1547h1.f5434m.getTag(R.id.inspection_slot_table_set);
                    Set set = (tag instanceof Set) && (!(tag instanceof InterfaceC5668a) || (tag instanceof InterfaceC5673f)) ? (Set) tag : null;
                    C1660z c1660z = c1547h1.f5434m;
                    if (set == null) {
                        Object parent = c1660z.getParent();
                        View view = parent instanceof View ? (View) parent : null;
                        Object tag2 = view != null ? view.getTag(R.id.inspection_slot_table_set) : null;
                        set = (!(tag2 instanceof Set) || ((tag2 instanceof InterfaceC5668a) && !(tag2 instanceof InterfaceC5673f))) ? null : (Set) tag2;
                    }
                    if (set != null) {
                        set.add(c5155q2.f20743c);
                        c5155q2.f20756p = true;
                        c5155q2.f20726B = true;
                        c5155q2.f20743c.m8327h();
                        c5155q2.f20731G.m8327h();
                        C5084F0 c5084f0 = c5155q2.f20732H;
                        C5080D0 c5080d0 = c5084f0.f20557a;
                        c5084f0.f20561e = c5080d0.f20543u;
                        c5084f0.f20562f = c5080d0.f20544v;
                    }
                    boolean m8524i = c5155q2.m8524i(c1547h1);
                    Object m8497O = c5155q2.m8497O();
                    C5112U c5112u = C5145l.f20694a;
                    if (m8524i || m8497O == c5112u) {
                        m8497O = new C1538E1(c1547h1, null);
                        c5155q2.m8525i0(m8497O);
                    }
                    AbstractC5157r.m8584g((InterfaceC5044e) m8497O, c5155q2, c1660z);
                    boolean m8524i2 = c5155q2.m8524i(c1547h1);
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8524i2 || m8497O2 == c5112u) {
                        m8497O2 = new C1541F1(c1547h1, null);
                        c5155q2.m8525i0(m8497O2);
                    }
                    AbstractC5157r.m8584g((InterfaceC5044e) m8497O2, c5155q2, c1660z);
                    AbstractC5157r.m8572a(AbstractC7526b.f30996a.mo8381a(set), AbstractC6929b.m12224b(-1193460702, new C1544G1(c1547h1, this.f5425p, 0), c5155q2), c5155q2, 56);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
