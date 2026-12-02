package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.u0 */
/* loaded from: classes3.dex */
public final class C6754u0 extends AbstractC6708i2 {
    private static final C6754u0 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;
    private int zzi;

    static {
        C6754u0 c6754u0 = new C6754u0();
        zzb = c6754u0;
        AbstractC6708i2.m12004e(C6754u0.class, c6754u0);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6708i2
    /* renamed from: h */
    public final Object mo11682h(int i8, AbstractC6708i2 abstractC6708i2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new C6608J2(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", C6690e0.f26992j, "zzf", C6690e0.f26990h, "zzg", C6690e0.f26991i, "zzh", "zzi"});
        }
        if (i9 == 3) {
            return new C6754u0();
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
