package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.M0 */
/* loaded from: classes3.dex */
public final class C6618M0 extends AbstractC6708i2 {
    private static final C6618M0 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private C6722m0 zzg;

    static {
        C6618M0 c6618m0 = new C6618M0();
        zzb = c6618m0;
        AbstractC6708i2.m12004e(C6618M0.class, c6618m0);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6708i2
    /* renamed from: h */
    public final Object mo11682h(int i8, AbstractC6708i2 abstractC6708i2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new C6608J2(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဋ\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", C6589F.f26791v, "zzf", "zzg"});
        }
        if (i9 == 3) {
            return new C6618M0();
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
