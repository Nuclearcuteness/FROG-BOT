package p070I0;

import android.content.Context;
import com.anilili.MainActivity;
import java.util.List;
import p000A.C0005f;
import p000A.C0006g;
import p000A.C0009j;
import p000A.C0010k;
import p000A.C0014o;
import p000A.C0015p;
import p000A.C0016q;
import p000A.InterfaceC0011l;
import p013B4.C0340b;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p091K4.C2679x7;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p125O4.C3333V;
import p125O4.C3355a1;
import p125O4.C3374e0;
import p188W.C5146l0;
import p195W6.AbstractC5444k;
import p195W6.C5457x;
import p259d7.AbstractC6904o;
import p259d7.C6897h;
import p277g0.C7365r;
import p322k7.InterfaceC9519i;
import p331l7.C10069a;
import p443z1.C12309L;
import p443z1.C12319W;

/* renamed from: I0.x1 */
/* loaded from: classes.dex */
public final class C1656x1 implements InterfaceC9519i {

    /* renamed from: m */
    public final /* synthetic */ int f5745m;

    /* renamed from: n */
    public final /* synthetic */ Object f5746n;

    public /* synthetic */ C1656x1(int i8, Object obj) {
        this.f5745m = i8;
        this.f5746n = obj;
    }

    @Override // p322k7.InterfaceC9519i
    /* renamed from: j */
    public final Object mo2j(Object obj, InterfaceC2717d interfaceC2717d) {
        Object m19553e;
        C0900B c0900b = C0900B.f3255a;
        Object obj2 = this.f5746n;
        switch (this.f5745m) {
            case 0:
                ((C1559M0) obj2).f5502m.m8387g(((Number) obj).floatValue());
                return c0900b;
            case 1:
                C3355a1 c3355a1 = C3355a1.f12085a;
                Context context = (Context) obj2;
                AbstractC5444k.m9025e(context);
                C6897h c6897h = new C6897h(AbstractC6904o.m12205r0(AbstractC6904o.m12205r0(AbstractC1147p.m2292D0((List) obj), new C2679x7(2, C3355a1.m5975h(context))), new C0340b(18)));
                while (c6897h.hasNext()) {
                    C3333V.m5901a(context, ((C3374e0) c6897h.next()).m6058c(), false);
                }
                return c0900b;
            case 2:
                InterfaceC0011l interfaceC0011l = (InterfaceC0011l) obj;
                C7365r c7365r = (C7365r) obj2;
                if (interfaceC0011l instanceof C0009j) {
                    c7365r.add(interfaceC0011l);
                } else if (interfaceC0011l instanceof C0010k) {
                    c7365r.remove(((C0010k) interfaceC0011l).f15a);
                } else if (interfaceC0011l instanceof C0005f) {
                    c7365r.add(interfaceC0011l);
                } else if (interfaceC0011l instanceof C0006g) {
                    c7365r.remove(((C0006g) interfaceC0011l).f8a);
                } else if (interfaceC0011l instanceof C0015p) {
                    c7365r.add(interfaceC0011l);
                } else if (interfaceC0011l instanceof C0016q) {
                    c7365r.remove(((C0016q) interfaceC0011l).f19a);
                } else if (interfaceC0011l instanceof C0014o) {
                    c7365r.remove(((C0014o) interfaceC0011l).m9a());
                }
                return c0900b;
            case 3:
                ((C5146l0) obj2).setValue(obj);
                return c0900b;
            case 4:
                ((C5457x) obj2).f22113m = obj;
                throw new C10069a(this);
            case 5:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                C3057n0.f11008a.m5415e("PlaybackStatus.isPlaying=" + booleanValue);
                MainActivity mainActivity = (MainActivity) obj2;
                if (booleanValue) {
                    mainActivity.getWindow().addFlags(128);
                } else {
                    mainActivity.getWindow().clearFlags(128);
                }
                return c0900b;
            default:
                C12309L c12309l = (C12309L) obj2;
                return ((c12309l.f52025t.m19565b() instanceof C12319W) || (m19553e = C12309L.m19553e(c12309l, true, interfaceC2717d)) != EnumC2975a.f10724m) ? c0900b : m19553e;
        }
    }
}
