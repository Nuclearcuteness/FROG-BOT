package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.q1 */
/* loaded from: classes3.dex */
public final class C6739q1 extends AbstractC6708i2 {
    private static final C6739q1 zzb;
    private int zzd;
    private String zze = "";
    private InterfaceC6728n2 zzf;
    private InterfaceC6728n2 zzg;
    private boolean zzh;

    static {
        C6739q1 c6739q1 = new C6739q1();
        zzb = c6739q1;
        AbstractC6708i2.m12004e(C6739q1.class, c6739q1);
    }

    public C6739q1() {
        C6604I2 c6604i2 = C6604I2.f26828p;
        this.zzf = c6604i2;
        this.zzg = c6604i2;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6708i2
    /* renamed from: h */
    public final Object mo11682h(int i8, AbstractC6708i2 abstractC6708i2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new C6608J2(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001", new Object[]{"zzd", "zze", "zzf", C6653V0.class, "zzg", C6626O0.class, "zzh"});
        }
        if (i9 == 3) {
            return new C6739q1();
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
