package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.L0 */
/* loaded from: classes3.dex */
public final class C6614L0 extends AbstractC6708i2 {
    private static final C6614L0 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private long zzg;

    static {
        C6614L0 c6614l0 = new C6614L0();
        zzb = c6614l0;
        AbstractC6708i2.m12004e(C6614L0.class, c6614l0);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6708i2
    /* renamed from: h */
    public final Object mo11682h(int i8, AbstractC6708i2 abstractC6708i2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new C6608J2(zzb, "\u0001\u0004\u0001\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001စ\u0000\u0002:\u0000\u00035\u0000\u00048\u0000", new Object[]{"zzf", "zze", "zzd", "zzg"});
        }
        if (i9 == 3) {
            return new C6614L0();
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
