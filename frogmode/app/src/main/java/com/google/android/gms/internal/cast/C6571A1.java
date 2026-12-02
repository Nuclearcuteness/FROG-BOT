package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.A1 */
/* loaded from: classes3.dex */
public final class C6571A1 extends AbstractC6708i2 {
    private static final C6571A1 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private long zzg;

    static {
        C6571A1 c6571a1 = new C6571A1();
        zzb = c6571a1;
        AbstractC6708i2.m12004e(C6571A1.class, c6571a1);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6708i2
    /* renamed from: h */
    public final Object mo11682h(int i8, AbstractC6708i2 abstractC6708i2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new C6608J2(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003ဂ\u0002", new Object[]{"zzd", "zze", C6690e0.f26981C, "zzf", "zzg"});
        }
        if (i9 == 3) {
            return new C6571A1();
        }
        if (i9 == 4) {
            return new C6703h1(zzb);
        }
        if (i9 != 5) {
            return null;
        }
        return zzb;
    }
}
