package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.d1 */
/* loaded from: classes3.dex */
public final class C6687d1 extends AbstractC6708i2 {
    private static final C6687d1 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private int zzi;
    private int zzj;

    static {
        C6687d1 c6687d1 = new C6687d1();
        zzb = c6687d1;
        AbstractC6708i2.m12004e(C6687d1.class, c6687d1);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6708i2
    /* renamed from: h */
    public final Object mo11682h(int i8, AbstractC6708i2 abstractC6708i2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new C6608J2(zzb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002᠌\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005᠌\u0004\u0006ဆ\u0005", new Object[]{"zzd", "zze", "zzf", C6690e0.f26986d, "zzg", "zzh", "zzi", C6589F.f26790u, "zzj"});
        }
        if (i9 == 3) {
            return new C6687d1();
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
