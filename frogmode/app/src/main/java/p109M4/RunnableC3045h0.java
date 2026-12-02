package p109M4;

import android.view.View;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p174U3.C4749k;
import p183V3.C4898d;
import p218Z3.C5790a;
import p227a4.AbstractC5914g;
import p251d.AbstractActivityC6803m;
import p251d.C6786J;
import p251d.C6796f;

/* renamed from: M4.h0 */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC3045h0 implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f10971m;

    /* renamed from: n */
    public final /* synthetic */ Object f10972n;

    /* renamed from: o */
    public final /* synthetic */ Object f10973o;

    public /* synthetic */ RunnableC3045h0(Object obj, int i8, Object obj2) {
        this.f10971m = i8;
        this.f10972n = obj;
        this.f10973o = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f10973o;
        Object obj2 = this.f10972n;
        switch (this.f10971m) {
            case 0:
                if (!((AtomicBoolean) obj2).get()) {
                    C3057n0.m5402f(C3057n0.f11008a, "render", "first.pre_draw.timeout", AbstractC1125G.m2229h0(C3057n0.m5413u((View) obj), AbstractC1125G.m2226e0(new C0911j("label", "MainActivity"), new C0911j("timeoutMs", 5000L))), 8);
                    break;
                }
                break;
            case 1:
                ((C4898d) obj2).f19604b.m11329s((C4749k) obj, 3);
                break;
            case 2:
                Iterator it = ((List) obj2).iterator();
                while (it.hasNext()) {
                    ((C5790a) it.next()).m9612a(((AbstractC5914g) obj).f23365d);
                }
                break;
            default:
                AbstractActivityC6803m abstractActivityC6803m = (AbstractActivityC6803m) obj2;
                int i8 = AbstractActivityC6803m.f27263F;
                abstractActivityC6803m.f37197m.mo5282a(new C6796f((C6786J) obj, abstractActivityC6803m));
                break;
        }
    }
}
