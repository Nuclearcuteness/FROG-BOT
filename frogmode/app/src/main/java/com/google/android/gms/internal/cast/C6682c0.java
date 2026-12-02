package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.c0 */
/* loaded from: classes3.dex */
public final class C6682c0 extends AbstractC6708i2 {
    private static final C6682c0 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private C6678b0 zzi;
    private int zzj;

    static {
        C6682c0 c6682c0 = new C6682c0();
        zzb = c6682c0;
        AbstractC6708i2.m12004e(C6682c0.class, c6682c0);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6708i2
    /* renamed from: h */
    public final Object mo11682h(int i8, AbstractC6708i2 abstractC6708i2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new C6608J2(zzb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002᠌\u0001\u0003င\u0002\u0004င\u0003\u0005ဉ\u0004\u0006᠌\u0005", new Object[]{"zzd", "zze", "zzf", C6589F.f26778i, "zzg", "zzh", "zzi", "zzj", C6589F.f26777h});
        }
        if (i9 == 3) {
            return new C6682c0();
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
