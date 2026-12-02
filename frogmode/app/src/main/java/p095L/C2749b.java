package p095L;

import android.content.Context;
import android.os.Build;
import android.view.View;
import com.anilili.MainActivity;
import com.anilili.playback.PlaybackService;
import java.util.List;
import java.util.Set;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p109M4.C3057n0;
import p117N4.C3173d;
import p125O4.C3283I0;
import p125O4.C3333V;
import p125O4.C3355a1;
import p125O4.C3374e0;
import p125O4.C3467y0;
import p133P4.C3531v;
import p184V4.C4954X0;
import p195W6.AbstractC5444k;
import p195W6.C5457x;
import p219Z4.C5841y;
import p259d7.AbstractC6904o;
import p259d7.C6897h;
import p279g2.C7402D;
import p300i5.C7851F6;
import p300i5.C7893J8;
import p322k7.C9528m0;
import p322k7.InterfaceC9519i;
import p331l7.C10069a;

/* renamed from: L.b */
/* loaded from: classes3.dex */
public final class C2749b implements InterfaceC9519i {

    /* renamed from: m */
    public final /* synthetic */ int f9758m;

    /* renamed from: n */
    public final /* synthetic */ Object f9759n;

    public /* synthetic */ C2749b(int i8, Object obj) {
        this.f9758m = i8;
        this.f9759n = obj;
    }

    @Override // p322k7.InterfaceC9519i
    /* renamed from: j */
    public final Object mo2j(Object obj, InterfaceC2717d interfaceC2717d) {
        C7851F6 c7851f6;
        C0900B c0900b = C0900B.f3255a;
        Object obj2 = this.f9759n;
        switch (this.f9758m) {
            case 0:
                C2770w c2770w = (C2770w) obj2;
                if (Build.VERSION.SDK_INT >= 34) {
                    C2758k.f9784a.m4963a(c2770w.m5057o(), (View) c2770w.f9798n);
                }
                return c0900b;
            case 1:
                if (!((Boolean) obj).booleanValue()) {
                    C3355a1 c3355a1 = C3355a1.f12085a;
                    Context context = (Context) obj2;
                    AbstractC5444k.m9025e(context);
                    Set m5975h = C3355a1.m5975h(context);
                    if (!m5975h.isEmpty()) {
                        C6897h c6897h = new C6897h(AbstractC6904o.m12205r0(AbstractC6904o.m12205r0(AbstractC1147p.m2292D0((Iterable) ((C9528m0) C3467y0.f12539a.m6270k(context).f40064m).getValue()), new C3283I0(0, m5975h)), new C3173d(11)));
                        while (c6897h.hasNext()) {
                            C3333V.m5901a(context, ((C3374e0) c6897h.next()).f12175a, true);
                        }
                    }
                }
                return c0900b;
            case 2:
                float floatValue = ((Number) obj).floatValue();
                C7402D c7402d = ((PlaybackService) obj2).f26582s;
                if (c7402d != null) {
                    c7402d.mo5662H0(floatValue);
                    return c0900b;
                }
                AbstractC5444k.m9032l("player");
                throw null;
            case 3:
                C4954X0 c4954x0 = (C4954X0) obj2;
                if (c4954x0.f19909c.getValue() instanceof C3531v) {
                    c4954x0.m8205h(true);
                }
                return c0900b;
            case 4:
                ((C5841y) obj2).f23043j.m15772i((List) obj);
                return c0900b;
            case 5:
                String str = (String) obj;
                C9528m0 c9528m0 = ((C7893J8) obj2).f32587c;
                Object value = c9528m0.getValue();
                C3531v c3531v = value instanceof C3531v ? (C3531v) value : null;
                if (c3531v != null && (c7851f6 = (C7851F6) c3531v.f12820a) != null) {
                    C3057n0.f11008a.m5415e("Watch cast notice shown provider=" + c7851f6.f32265c + " episode=" + c7851f6.m13462g().getDisplayNumber());
                    C3531v c3531v2 = new C3531v(C7851F6.m13456b(c7851f6, null, 0, null, null, null, null, null, 0L, null, 0, null, false, false, false, null, str, 201326591));
                    c9528m0.getClass();
                    c9528m0.m15773k(null, c3531v2);
                }
                return c0900b;
            case 6:
                ((C5457x) obj2).f22113m = obj;
                throw new C10069a(this);
            default:
                ((Boolean) obj).booleanValue();
                int i8 = MainActivity.f26527Q;
                ((MainActivity) obj2).m11527l();
                return c0900b;
        }
    }
}
