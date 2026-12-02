package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.w1 */
/* loaded from: classes3.dex */
public final class C6763w1 extends AbstractC6708i2 {
    private static final C6763w1 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private InterfaceC6728n2 zzg;
    private InterfaceC6728n2 zzh;
    private int zzi;

    static {
        C6763w1 c6763w1 = new C6763w1();
        zzb = c6763w1;
        AbstractC6708i2.m12004e(C6763w1.class, c6763w1);
    }

    public C6763w1() {
        C6604I2 c6604i2 = C6604I2.f26828p;
        this.zzg = c6604i2;
        this.zzh = c6604i2;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6708i2
    /* renamed from: h */
    public final Object mo11682h(int i8, AbstractC6708i2 abstractC6708i2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new C6608J2(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003\u001b\u0004\u001b\u0005᠌\u0002", new Object[]{"zzd", "zze", C6690e0.f27006x, "zzf", C6690e0.f27007y, "zzg", C6626O0.class, "zzh", C6626O0.class, "zzi", C6589F.f26793x});
        }
        if (i9 == 3) {
            return new C6763w1();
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
