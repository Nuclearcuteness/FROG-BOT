package p326l2;

import p011B2.C0321e;
import p011B2.C0327k;
import p072I2.C1739k;
import p072I2.InterfaceC1718C;
import p072I2.InterfaceC1743o;
import p172U1.C4711s;
import p194W5.C5429g;
import p199X1.AbstractRunnableFutureC5643z;
import p226a3.C5906d;
import p236b2.C6320f;
import p246c3.C6479i;
import p247c4.AbstractC6513v;
import p271f3.InterfaceC7167k;
import p301i6.AbstractC8318Q;
import p317k2.AbstractC8984m;
import p317k2.C8973b;
import p317k2.C8981j;

/* renamed from: l2.a */
/* loaded from: classes3.dex */
public final class C9565a extends AbstractRunnableFutureC5643z {

    /* renamed from: t */
    public final /* synthetic */ C6320f f40309t;

    /* renamed from: u */
    public final /* synthetic */ int f40310u;

    /* renamed from: v */
    public final /* synthetic */ AbstractC8984m f40311v;

    public C9565a(C6320f c6320f, int i8, AbstractC8984m abstractC8984m) {
        this.f40309t = c6320f;
        this.f40310u = i8;
        this.f40311v = abstractC8984m;
    }

    @Override // p199X1.AbstractRunnableFutureC5643z
    /* renamed from: d */
    public final Object mo9435d() {
        AbstractC8984m abstractC8984m = this.f40311v;
        C6320f c6320f = this.f40309t;
        int i8 = this.f40310u;
        AbstractC8318Q abstractC8318Q = abstractC8984m.f37616n;
        C8981j c8981j = abstractC8984m.f37619q;
        if (c8981j == null) {
            return null;
        }
        C4711s c4711s = abstractC8984m.f37615m;
        String str = c4711s.f18563m;
        C5429g c5429g = InterfaceC7167k.f28844h;
        InterfaceC1743o c6479i = (str == null || !(str.startsWith("video/webm") || str.startsWith("audio/webm"))) ? new C6479i(c5429g, 32) : new C5906d(c5429g, 2);
        C0321e c0321e = new C0321e(c6479i, i8, c4711s);
        try {
            c8981j.getClass();
            C8981j mo15076d = abstractC8984m.mo15076d();
            if (mo15076d != null) {
                C8981j m15073a = c8981j.m15073a(mo15076d, ((C8973b) abstractC8318Q.get(0)).f37563a);
                if (m15073a == null) {
                    new C0327k(c6320f, AbstractC6513v.m11427v(abstractC8984m, ((C8973b) abstractC8318Q.get(0)).f37563a, c8981j, 0), abstractC8984m.f37615m, 0, null, c0321e).mo175d();
                } else {
                    mo15076d = m15073a;
                }
                new C0327k(c6320f, AbstractC6513v.m11427v(abstractC8984m, ((C8973b) abstractC8318Q.get(0)).f37563a, mo15076d, 0), abstractC8984m.f37615m, 0, null, c0321e).mo175d();
            }
            c6479i.mo327a();
            InterfaceC1718C interfaceC1718C = c0321e.f1032t;
            if (interfaceC1718C instanceof C1739k) {
                return (C1739k) interfaceC1718C;
            }
            return null;
        } catch (Throwable th) {
            c0321e.f1025m.mo327a();
            throw th;
        }
    }
}
