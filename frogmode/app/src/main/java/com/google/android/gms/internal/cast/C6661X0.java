package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.X0 */
/* loaded from: classes3.dex */
public final class C6661X0 extends AbstractC6708i2 {
    private static final C6661X0 zzb;
    private int zzd;
    private InterfaceC6728n2 zze = C6604I2.f26828p;
    private boolean zzf;
    private boolean zzg;
    private long zzh;
    private long zzi;
    private long zzj;

    static {
        C6661X0 c6661x0 = new C6661X0();
        zzb = c6661x0;
        AbstractC6708i2.m12004e(C6661X0.class, c6661x0);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6708i2
    /* renamed from: h */
    public final Object mo11682h(int i8, AbstractC6708i2 abstractC6708i2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new C6608J2(zzb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001\u001b\u0002ဇ\u0000\u0003ဇ\u0001\u0004ဂ\u0002\u0005ဂ\u0003\u0006ဂ\u0004", new Object[]{"zzd", "zze", C6641S0.class, "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i9 == 3) {
            return new C6661X0();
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
