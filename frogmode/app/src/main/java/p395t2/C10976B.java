package p395t2;

import p199X1.AbstractRunnableFutureC5643z;
import p236b2.C6320f;
import p236b2.C6327m;

/* renamed from: t2.B */
/* loaded from: classes3.dex */
public final class C10976B extends AbstractRunnableFutureC5643z {

    /* renamed from: t */
    public final C6320f f46616t;

    /* renamed from: u */
    public final C11003z f46617u;

    /* renamed from: v */
    public final byte[] f46618v;

    /* renamed from: w */
    public final C6327m f46619w;

    public C10976B(C10975A c10975a, C6320f c6320f, C11003z c11003z, byte[] bArr) {
        this.f46616t = c6320f;
        this.f46617u = c11003z;
        this.f46618v = bArr;
        this.f46619w = new C6327m(c6320f, c10975a.f46615n, bArr, c11003z);
    }

    @Override // p199X1.AbstractRunnableFutureC5643z
    /* renamed from: b */
    public final void mo9434b() {
        this.f46619w.f25561j = true;
    }

    @Override // p199X1.AbstractRunnableFutureC5643z
    /* renamed from: d */
    public final Object mo9435d() {
        this.f46619w.m10894a();
        C11003z c11003z = this.f46617u;
        if (c11003z == null) {
            return null;
        }
        c11003z.f46766q++;
        c11003z.f46762m.m17962f(c11003z.f46763n, c11003z.f46765p, c11003z.m17981a());
        return null;
    }
}
