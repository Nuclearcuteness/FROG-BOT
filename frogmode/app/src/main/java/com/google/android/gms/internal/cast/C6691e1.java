package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.e1 */
/* loaded from: classes3.dex */
public final class C6691e1 extends AbstractC6708i2 {
    private static final C6691e1 zzb;
    private int zzd;
    private long zze;
    private InterfaceC6724m2 zzf;
    private InterfaceC6724m2 zzg;

    static {
        C6691e1 c6691e1 = new C6691e1();
        zzb = c6691e1;
        AbstractC6708i2.m12004e(C6691e1.class, c6691e1);
    }

    public C6691e1() {
        C6760v2 c6760v2 = C6760v2.f27179p;
        this.zzf = c6760v2;
        this.zzg = c6760v2;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6708i2
    /* renamed from: h */
    public final Object mo11682h(int i8, AbstractC6708i2 abstractC6708i2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new C6608J2(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001စ\u0000\u0002\u0017\u0003\u0017", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i9 == 3) {
            return new C6691e1();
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
