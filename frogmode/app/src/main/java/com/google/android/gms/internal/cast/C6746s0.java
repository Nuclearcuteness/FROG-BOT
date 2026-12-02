package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.s0 */
/* loaded from: classes3.dex */
public final class C6746s0 extends AbstractC6708i2 {
    private static final C6746s0 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        C6746s0 c6746s0 = new C6746s0();
        zzb = c6746s0;
        AbstractC6708i2.m12004e(C6746s0.class, c6746s0);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6708i2
    /* renamed from: h */
    public final Object mo11682h(int i8, AbstractC6708i2 abstractC6708i2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new C6608J2(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဋ\u0000\u0002ဋ\u0001\u0003᠌\u0002\u0004င\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", C6690e0.f26983a, "zzh"});
        }
        if (i9 == 3) {
            return new C6746s0();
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
