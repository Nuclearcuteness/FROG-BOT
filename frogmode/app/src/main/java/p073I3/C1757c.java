package p073I3;

import androidx.lifecycle.EnumC6222o;
import androidx.lifecycle.InterfaceC6228u;
import androidx.lifecycle.InterfaceC6230w;
import com.anilili.MiruroApp;
import java.util.ArrayList;
import p050F6.AbstractC1147p;
import p100L4.C2897h;
import p195W6.AbstractC5444k;
import p320k5.C9058H0;
import p445z3.C12363D;
import p445z3.C12391m;

/* renamed from: I3.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C1757c implements InterfaceC6228u {

    /* renamed from: m */
    public final /* synthetic */ int f6280m;

    /* renamed from: n */
    public final /* synthetic */ Object f6281n;

    public /* synthetic */ C1757c(int i8, Object obj) {
        this.f6280m = i8;
        this.f6281n = obj;
    }

    @Override // androidx.lifecycle.InterfaceC6228u
    /* renamed from: i */
    public final void mo368i(InterfaceC6230w interfaceC6230w, EnumC6222o enumC6222o) {
        int i8 = 0;
        Object obj = this.f6281n;
        switch (this.f6280m) {
            case 0:
                C1760f c1760f = (C1760f) obj;
                AbstractC5444k.m9028h(c1760f, "this$0");
                if (enumC6222o != EnumC6222o.ON_START) {
                    if (enumC6222o == EnumC6222o.ON_STOP) {
                        c1760f.f6287f = false;
                        break;
                    }
                } else {
                    c1760f.f6287f = true;
                    break;
                }
                break;
            case 1:
                int i9 = MiruroApp.f26538n;
                MiruroApp miruroApp = (MiruroApp) obj;
                if (enumC6222o == EnumC6222o.ON_START) {
                    C9058H0 c9058h0 = C9058H0.f37912a;
                    C9058H0.m15197b(miruroApp);
                }
                if (enumC6222o == EnumC6222o.ON_STOP) {
                    C2897h.m5209b(miruroApp);
                    break;
                }
                break;
            default:
                C12363D c12363d = (C12363D) obj;
                AbstractC5444k.m9028h(c12363d, "this$0");
                c12363d.f52215r = enumC6222o.m10599a();
                if (c12363d.f52200c != null) {
                    ArrayList m2334t1 = AbstractC1147p.m2334t1(c12363d.f52204g);
                    int size = m2334t1.size();
                    while (i8 < size) {
                        Object obj2 = m2334t1.get(i8);
                        i8++;
                        C12391m c12391m = (C12391m) obj2;
                        c12391m.getClass();
                        c12391m.f52292p = enumC6222o.m10599a();
                        c12391m.m19632i();
                    }
                    break;
                }
                break;
        }
    }
}
