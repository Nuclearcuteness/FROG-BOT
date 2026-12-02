package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.z1 */
/* loaded from: classes3.dex */
public final class C6775z1 extends AbstractC6708i2 {
    private static final C6775z1 zzb;
    private int zzd;
    private String zze = "";
    private long zzf;
    private long zzg;
    private C6571A1 zzh;

    static {
        C6775z1 c6775z1 = new C6775z1();
        zzb = c6775z1;
        AbstractC6708i2.m12004e(C6775z1.class, c6775z1);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6708i2
    /* renamed from: h */
    public final Object mo11682h(int i8, AbstractC6708i2 abstractC6708i2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new C6608J2(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဉ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i9 == 3) {
            return new C6775z1();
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
