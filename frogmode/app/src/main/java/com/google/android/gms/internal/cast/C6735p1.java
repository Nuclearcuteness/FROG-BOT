package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.p1 */
/* loaded from: classes3.dex */
public final class C6735p1 extends AbstractC6708i2 {
    private static final C6735p1 zzb;
    private int zzd;
    private long zze;
    private long zzf;
    private InterfaceC6728n2 zzg = C6604I2.f26828p;

    static {
        C6735p1 c6735p1 = new C6735p1();
        zzb = c6735p1;
        AbstractC6708i2.m12004e(C6735p1.class, c6735p1);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6708i2
    /* renamed from: h */
    public final Object mo11682h(int i8, AbstractC6708i2 abstractC6708i2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new C6608J2(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", C6739q1.class});
        }
        if (i9 == 3) {
            return new C6735p1();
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
