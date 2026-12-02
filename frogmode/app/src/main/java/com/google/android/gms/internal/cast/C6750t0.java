package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.t0 */
/* loaded from: classes3.dex */
public final class C6750t0 extends AbstractC6708i2 {
    private static final C6750t0 zzb;
    private int zzd;
    private int zze;

    static {
        C6750t0 c6750t0 = new C6750t0();
        zzb = c6750t0;
        AbstractC6708i2.m12004e(C6750t0.class, c6750t0);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6708i2
    /* renamed from: h */
    public final Object mo11682h(int i8, AbstractC6708i2 abstractC6708i2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new C6608J2(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", C6589F.f26784o});
        }
        if (i9 == 3) {
            return new C6750t0();
        }
        if (i9 == 4) {
            return new C6673a0(zzb);
        }
        if (i9 != 5) {
            return null;
        }
        return zzb;
    }
}
