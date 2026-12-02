package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.f1 */
/* loaded from: classes3.dex */
public final class C6695f1 extends AbstractC6708i2 {
    private static final C6695f1 zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private int zzi;
    private int zzj;
    private boolean zzk;

    static {
        C6695f1 c6695f1 = new C6695f1();
        zzb = c6695f1;
        AbstractC6708i2.m12004e(C6695f1.class, c6695f1);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6708i2
    /* renamed from: h */
    public final Object mo11682h(int i8, AbstractC6708i2 abstractC6708i2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            C6690e0 c6690e0 = C6690e0.f26987e;
            return new C6608J2(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007ဇ\u0006", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", c6690e0, "zzj", c6690e0, "zzk"});
        }
        if (i9 == 3) {
            return new C6695f1();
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
