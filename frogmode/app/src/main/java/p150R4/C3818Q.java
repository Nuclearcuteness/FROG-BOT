package p150R4;

import java.util.List;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p186V6.InterfaceC5040a;
import p188W.InterfaceC5122Z;
import p193W4.C5399s2;
import p193W4.C5411w;
import p320k5.C9101L7;
import p320k5.C9181U7;
import p320k5.C9295g7;
import p340m7.C10207e;
import p446z4.EnumC12436d;

/* renamed from: R4.Q */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3818Q implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f13854m = 0;

    /* renamed from: n */
    public final /* synthetic */ boolean f13855n;

    /* renamed from: o */
    public final /* synthetic */ int f13856o;

    /* renamed from: p */
    public final /* synthetic */ int f13857p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f13858q;

    /* renamed from: r */
    public final /* synthetic */ Number f13859r;

    /* renamed from: s */
    public final /* synthetic */ Object f13860s;

    /* renamed from: t */
    public final /* synthetic */ Object f13861t;

    /* renamed from: u */
    public final /* synthetic */ Object f13862u;

    /* renamed from: v */
    public final /* synthetic */ Object f13863v;

    public /* synthetic */ C3818Q(int i8, int i9, InterfaceC5040a interfaceC5040a, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, Double d8, C10207e c10207e, EnumC12436d enumC12436d, boolean z8) {
        this.f13856o = i8;
        this.f13855n = z8;
        this.f13859r = d8;
        this.f13860s = enumC12436d;
        this.f13857p = i9;
        this.f13861t = c10207e;
        this.f13858q = interfaceC5122Z;
        this.f13862u = interfaceC5122Z2;
        this.f13863v = interfaceC5040a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0047, code lost:
    
        if (r0 == null) goto L19;
     */
    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo15a() {
        Integer valueOf;
        C5411w c5411w;
        switch (this.f13854m) {
            case 0:
                EnumC12436d enumC12436d = (EnumC12436d) this.f13860s;
                C10207e c10207e = (C10207e) this.f13861t;
                AbstractC3780G1.m7009Y(this.f13857p, this.f13856o, (InterfaceC5040a) this.f13863v, this.f13858q, (InterfaceC5122Z) this.f13862u, (Double) this.f13859r, c10207e, enumC12436d, this.f13855n);
                break;
            default:
                Integer num = (Integer) this.f13859r;
                boolean z8 = this.f13855n;
                if (!z8 || num == null) {
                    C9295g7 c9295g7 = (C9295g7) this.f13860s;
                    valueOf = c9295g7 != null ? Integer.valueOf(c9295g7.f39192a) : (Integer) this.f13861t;
                } else {
                    valueOf = Integer.valueOf(num.intValue() + 1);
                }
                if (valueOf != null) {
                    C9181U7 c9181u7 = (C9181U7) this.f13863v;
                    if (z8) {
                        InterfaceC5122Z interfaceC5122Z = this.f13858q;
                        if (num != null) {
                            c5411w = (C5411w) AbstractC1147p.m2302N0(num.intValue(), (List) interfaceC5122Z.getValue());
                            break;
                        }
                        C5399s2 c5399s2 = (C5399s2) this.f13862u;
                        c5411w = c5399s2 != null ? c5399s2.f21975c : (C5411w) AbstractC1147p.m2302N0(valueOf.intValue() - 1, (List) interfaceC5122Z.getValue());
                        if (c5411w != null) {
                            c9181u7.f38647i.put(Integer.valueOf(this.f13856o), c5411w);
                        }
                    }
                    c9181u7.m15318o(new C9101L7(this.f13857p, valueOf.intValue()));
                }
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C3818Q(Integer num, boolean z8, C9295g7 c9295g7, Integer num2, C5399s2 c5399s2, C9181U7 c9181u7, int i8, int i9, InterfaceC5122Z interfaceC5122Z) {
        this.f13859r = num;
        this.f13855n = z8;
        this.f13860s = c9295g7;
        this.f13861t = num2;
        this.f13862u = c5399s2;
        this.f13863v = c9181u7;
        this.f13856o = i8;
        this.f13857p = i9;
        this.f13858q = interfaceC5122Z;
    }
}
