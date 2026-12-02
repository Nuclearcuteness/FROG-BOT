package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.n0 */
/* loaded from: classes3.dex */
public final class C6726n0 extends AbstractC6708i2 {
    private static final C6726n0 zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private int zzg;
    private boolean zzh;
    private InterfaceC6728n2 zzi;
    private InterfaceC6728n2 zzj;
    private String zzk;

    static {
        C6726n0 c6726n0 = new C6726n0();
        zzb = c6726n0;
        AbstractC6708i2.m12004e(C6726n0.class, c6726n0);
    }

    public C6726n0() {
        C6604I2 c6604i2 = C6604I2.f26828p;
        this.zzi = c6604i2;
        this.zzj = c6604i2;
        this.zzk = "";
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6708i2
    /* renamed from: h */
    public final Object mo11682h(int i8, AbstractC6708i2 abstractC6708i2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new C6608J2(zzb, "\u0001\u0007\u0000\u0001\u0001\t\u0007\u0000\u0002\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003᠌\u0002\u0004ဇ\u0003\u0007\u001b\b\u001b\tဈ\u0004", new Object[]{"zzd", "zze", C6589F.f26779j, "zzf", "zzg", C6589F.f26793x, "zzh", "zzi", C6707i1.class, "zzj", C6707i1.class, "zzk"});
        }
        if (i9 == 3) {
            return new C6726n0();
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
