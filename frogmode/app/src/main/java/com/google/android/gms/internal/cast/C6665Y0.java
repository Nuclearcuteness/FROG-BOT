package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.Y0 */
/* loaded from: classes3.dex */
public final class C6665Y0 extends AbstractC6708i2 {
    private static final C6665Y0 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private C6653V0 zzg;

    static {
        C6665Y0 c6665y0 = new C6665Y0();
        zzb = c6665y0;
        AbstractC6708i2.m12004e(C6665Y0.class, c6665y0);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6708i2
    /* renamed from: h */
    public final Object mo11682h(int i8, AbstractC6708i2 abstractC6708i2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new C6608J2(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i9 == 3) {
            return new C6665Y0();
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
