package p424x;

import com.google.android.gms.internal.cast.AbstractC6773z;
import p129P.AbstractC3489c;
import p244c1.C6455j;
import p244c1.EnumC6458m;
import p278g1.InterfaceC7395v;

/* renamed from: x.f */
/* loaded from: classes3.dex */
public final class C11875f implements InterfaceC7395v {

    /* renamed from: a */
    public final long f50200a;

    public C11875f(long j8) {
        this.f50200a = j8;
    }

    @Override // p278g1.InterfaceC7395v
    /* renamed from: a */
    public final long mo5528a(C6455j c6455j, long j8, EnumC6458m enumC6458m, long j9) {
        int i8 = c6455j.f25994a;
        long j10 = this.f50200a;
        return AbstractC3489c.m6465j(AbstractC6773z.m12087h(i8 + ((int) (j10 >> 32)), (int) (j9 >> 32), (int) (j8 >> 32), enumC6458m == EnumC6458m.f25999m), AbstractC6773z.m12087h(c6455j.f25995b + ((int) (j10 & 4294967295L)), (int) (j9 & 4294967295L), (int) (j8 & 4294967295L), true));
    }
}
