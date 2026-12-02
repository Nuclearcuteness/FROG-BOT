package p150R4;

import android.content.Context;
import java.util.List;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p100L4.EnumC2932r;
import p100L4.EnumC2935s;
import p109M4.C3057n0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p340m7.C10207e;
import p446z4.EnumC12436d;

/* renamed from: R4.r3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3946r3 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f14457m = 1;

    /* renamed from: n */
    public final /* synthetic */ boolean f14458n;

    /* renamed from: o */
    public final /* synthetic */ int f14459o;

    /* renamed from: p */
    public final /* synthetic */ Object f14460p;

    /* renamed from: q */
    public final /* synthetic */ Object f14461q;

    /* renamed from: r */
    public final /* synthetic */ Object f14462r;

    /* renamed from: s */
    public final /* synthetic */ Object f14463s;

    /* renamed from: t */
    public final /* synthetic */ Object f14464t;

    public /* synthetic */ C3946r3(boolean z8, List list, InterfaceC5044e interfaceC5044e, int i8, EnumC2935s enumC2935s, InterfaceC5044e interfaceC5044e2, EnumC2932r enumC2932r) {
        this.f14458n = z8;
        this.f14460p = list;
        this.f14461q = interfaceC5044e;
        this.f14459o = i8;
        this.f14462r = enumC2935s;
        this.f14463s = interfaceC5044e2;
        this.f14464t = enumC2932r;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f14457m) {
            case 0:
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) this.f14462r;
                if (!((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                    interfaceC5122Z.setValue(Boolean.TRUE);
                    boolean z8 = !this.f14458n;
                    C3057n0 c3057n0 = C3057n0.f11008a;
                    EnumC12436d enumC12436d = (EnumC12436d) this.f14460p;
                    StringBuilder m8452w = AbstractC5147m.m8452w("Detail watched toggle requested service=", enumC12436d.f52431m, " id=");
                    int i8 = this.f14459o;
                    m8452w.append(i8);
                    m8452w.append(" watched=");
                    m8452w.append(z8);
                    c3057n0.m5415e(m8452w.toString());
                    AbstractC7635F.m13243x((C10207e) this.f14461q, null, null, new C3976x3(i8, z8, (Integer) this.f14463s, enumC12436d, (Context) this.f14464t, interfaceC5122Z, null), 3);
                }
                break;
            default:
                boolean z9 = this.f14458n;
                EnumC2935s enumC2935s = (EnumC2935s) this.f14462r;
                if (z9) {
                    List list = (List) this.f14460p;
                    if (!list.isEmpty()) {
                        List list2 = list;
                        int i9 = this.f14459o;
                        if (i9 < 1) {
                            i9 = 1;
                        }
                        ((InterfaceC5044e) this.f14461q).mo3i(AbstractC1147p.m2326l1(list2, i9), enumC2935s);
                        break;
                    }
                }
                ((InterfaceC5044e) this.f14463s).mo3i(enumC2935s, (EnumC2932r) this.f14464t);
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C3946r3(boolean z8, EnumC12436d enumC12436d, int i8, C10207e c10207e, InterfaceC5122Z interfaceC5122Z, Integer num, Context context) {
        this.f14458n = z8;
        this.f14460p = enumC12436d;
        this.f14459o = i8;
        this.f14461q = c10207e;
        this.f14462r = interfaceC5122Z;
        this.f14463s = num;
        this.f14464t = context;
    }
}
