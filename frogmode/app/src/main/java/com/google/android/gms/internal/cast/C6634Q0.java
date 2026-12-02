package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.Q0 */
/* loaded from: classes3.dex */
public final class C6634Q0 extends AbstractC6708i2 {
    private static final C6634Q0 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private InterfaceC6728n2 zzh = C6604I2.f26828p;

    static {
        C6634Q0 c6634q0 = new C6634Q0();
        zzb = c6634q0;
        AbstractC6708i2.m12004e(C6634Q0.class, c6634q0);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6708i2
    /* renamed from: h */
    public final Object mo11682h(int i8, AbstractC6708i2 abstractC6708i2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new C6608J2(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", C6630P0.class});
        }
        if (i9 == 3) {
            return new C6634Q0();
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
