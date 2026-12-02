package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.S0 */
/* loaded from: classes3.dex */
public final class C6641S0 extends AbstractC6708i2 {
    private static final InterfaceC6720l2 zzb = new C6620M2();
    private static final C6641S0 zzd;
    private int zze;
    private boolean zzg;
    private boolean zzh;
    private C6771y1 zzi;
    private boolean zzj;
    private long zzl;
    private long zzm;
    private String zzf = "";
    private InterfaceC6716k2 zzk = C6712j2.f27114p;

    static {
        C6641S0 c6641s0 = new C6641S0();
        zzd = c6641s0;
        AbstractC6708i2.m12004e(C6641S0.class, c6641s0);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6708i2
    /* renamed from: h */
    public final Object mo11682h(int i8, AbstractC6708i2 abstractC6708i2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new C6608J2(zzd, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဉ\u0003\u0004ဇ\u0004\u0005ࠬ\u0006ဇ\u0002\u0007ဂ\u0005\bဂ\u0006", new Object[]{"zze", "zzf", "zzg", "zzi", "zzj", "zzk", C6690e0.f27008z, "zzh", "zzl", "zzm"});
        }
        if (i9 == 3) {
            return new C6641S0();
        }
        if (i9 == 4) {
            return new C6673a0(zzd);
        }
        if (i9 != 5) {
            return null;
        }
        return zzd;
    }
}
