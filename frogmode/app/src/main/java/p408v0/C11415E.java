package p408v0;

import p009B0.C0307x;
import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p247c4.C6491A;
import p349o.AbstractC10303E;
import p377r0.InterfaceC10742d;

/* renamed from: v0.E */
/* loaded from: classes.dex */
public final class C11415E extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f48436n;

    /* renamed from: o */
    public final /* synthetic */ C11416F f48437o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11415E(C11416F c11416f, int i8) {
        super(1);
        this.f48436n = i8;
        this.f48437o = c11416f;
    }

    /* JADX WARN: Type inference failed for: r10v3, types: [V6.a, W6.l] */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f48436n) {
            case 0:
                C11416F c11416f = this.f48437o;
                c11416f.f48440d = true;
                c11416f.f48442f.mo15a();
                return C0900B.f3255a;
            default:
                InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj;
                C11416F c11416f2 = this.f48437o;
                C11425d c11425d = c11416f2.f48438b;
                float f8 = c11416f2.f48447k;
                float f9 = c11416f2.f48448l;
                C6491A mo2890C = interfaceC10742d.mo2890C();
                long m11270B = mo2890C.m11270B();
                mo2890C.m11306w().mo17011m();
                try {
                    ((C0307x) mo2890C.f26214n).m722N(f8, f9, 0L);
                    c11425d.mo18642a(interfaceC10742d);
                    AbstractC10303E.m16438B(mo2890C, m11270B);
                    return C0900B.f3255a;
                } catch (Throwable th) {
                    AbstractC10303E.m16438B(mo2890C, m11270B);
                    throw th;
                }
        }
    }
}
