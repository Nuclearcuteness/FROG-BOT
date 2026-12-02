package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.G0 */
/* loaded from: classes3.dex */
public final class C6594G0 extends AbstractC6708i2 {
    private static final C6594G0 zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        C6594G0 c6594g0 = new C6594G0();
        zzb = c6594g0;
        AbstractC6708i2.m12004e(C6594G0.class, c6594g0);
    }

    /* renamed from: l */
    public static C6590F0 m11808l() {
        return (C6590F0) zzb.m12010j();
    }

    /* renamed from: m */
    public static /* synthetic */ void m11809m(C6594G0 c6594g0, int i8) {
        c6594g0.zzd |= 2;
        c6594g0.zzf = i8;
    }

    /* renamed from: n */
    public static /* synthetic */ void m11810n(C6594G0 c6594g0, int i8) {
        c6594g0.zze = i8 - 1;
        c6594g0.zzd |= 1;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6708i2
    /* renamed from: h */
    public final Object mo11682h(int i8, AbstractC6708i2 abstractC6708i2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new C6608J2(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", C6690e0.f27004v, "zzf"});
        }
        if (i9 == 3) {
            return new C6594G0();
        }
        if (i9 == 4) {
            return new C6590F0(zzb);
        }
        if (i9 != 5) {
            return null;
        }
        return zzb;
    }
}
