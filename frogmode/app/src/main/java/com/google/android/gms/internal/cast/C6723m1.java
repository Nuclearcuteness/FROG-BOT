package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.m1 */
/* loaded from: classes3.dex */
public final class C6723m1 extends AbstractC6708i2 {
    private static final C6723m1 zzb;
    private int zzd;
    private InterfaceC6728n2 zze;
    private InterfaceC6728n2 zzf;
    private C6743r1 zzg;

    static {
        C6723m1 c6723m1 = new C6723m1();
        zzb = c6723m1;
        AbstractC6708i2.m12004e(C6723m1.class, c6723m1);
    }

    public C6723m1() {
        C6604I2 c6604i2 = C6604I2.f26828p;
        this.zze = c6604i2;
        this.zzf = c6604i2;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6708i2
    /* renamed from: h */
    public final Object mo11682h(int i8, AbstractC6708i2 abstractC6708i2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new C6608J2(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000", new Object[]{"zzd", "zze", C6755u1.class, "zzf", C6618M0.class, "zzg"});
        }
        if (i9 == 3) {
            return new C6723m1();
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
