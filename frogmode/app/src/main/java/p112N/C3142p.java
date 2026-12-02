package p112N;

import p003A2.C0061c;
import p078J.AbstractC1852d0;
import p129P.AbstractC3489c;
import p137Q0.C3613I;

/* renamed from: N.p */
/* loaded from: classes3.dex */
public final class C3142p implements InterfaceC3136j {

    /* renamed from: b */
    public static final C3142p f11251b = new C3142p(0);

    /* renamed from: c */
    public static final C3142p f11252c = new C3142p(1);

    /* renamed from: d */
    public static final C0061c f11253d = new C0061c(11);

    /* renamed from: e */
    public static final C0061c f11254e = new C0061c(12);

    /* renamed from: f */
    public static final C0061c f11255f = new C0061c(13);

    /* renamed from: g */
    public static final C0061c f11256g = new C0061c(14);

    /* renamed from: a */
    public final /* synthetic */ int f11257a;

    public /* synthetic */ C3142p(int i8) {
        this.f11257a = i8;
    }

    @Override // p112N.InterfaceC3136j
    /* renamed from: a */
    public long mo5527a(C3139m c3139m, int i8) {
        switch (this.f11257a) {
            case 0:
                String str = ((C3613I) c3139m.f11244e).f13105a.f13095a.f13147m;
                return AbstractC3489c.m6471m(AbstractC1852d0.m3909l(str, i8), AbstractC1852d0.m3908k(str, i8));
            default:
                return ((C3613I) c3139m.f11244e).m6709l(i8);
        }
    }
}
