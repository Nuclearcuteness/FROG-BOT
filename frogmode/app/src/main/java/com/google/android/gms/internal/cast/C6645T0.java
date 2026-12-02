package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.T0 */
/* loaded from: classes3.dex */
public final class C6645T0 extends AbstractC6708i2 {
    private static final C6645T0 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private InterfaceC6716k2 zzg;
    private InterfaceC6716k2 zzh;
    private InterfaceC6728n2 zzi;
    private InterfaceC6728n2 zzj;
    private int zzk;

    static {
        C6645T0 c6645t0 = new C6645T0();
        zzb = c6645t0;
        AbstractC6708i2.m12004e(C6645T0.class, c6645t0);
    }

    public C6645T0() {
        C6712j2 c6712j2 = C6712j2.f27114p;
        this.zzg = c6712j2;
        this.zzh = c6712j2;
        C6604I2 c6604i2 = C6604I2.f26828p;
        this.zzi = c6604i2;
        this.zzj = c6604i2;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6708i2
    /* renamed from: h */
    public final Object mo11682h(int i8, AbstractC6708i2 abstractC6708i2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new C6608J2(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001င\u0000\u0002᠌\u0001\u0003\u0016\u0004\u0016\u0005\u001a\u0006\u001a\u0007᠌\u0002", new Object[]{"zzd", "zze", "zzf", C6589F.f26767B, "zzg", "zzh", "zzi", "zzj", "zzk", C6589F.f26793x});
        }
        if (i9 == 3) {
            return new C6645T0();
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
