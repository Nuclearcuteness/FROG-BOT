package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.p0 */
/* loaded from: classes3.dex */
public final class C6734p0 extends AbstractC6708i2 {
    private static final C6734p0 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        C6734p0 c6734p0 = new C6734p0();
        zzb = c6734p0;
        AbstractC6708i2.m12004e(C6734p0.class, c6734p0);
    }

    /* renamed from: l */
    public static C6730o0 m12019l() {
        return (C6730o0) zzb.m12010j();
    }

    /* renamed from: m */
    public static /* synthetic */ void m12020m(C6734p0 c6734p0, String str) {
        str.getClass();
        c6734p0.zzd |= 1;
        c6734p0.zze = str;
    }

    /* renamed from: n */
    public static /* synthetic */ void m12021n(C6734p0 c6734p0, String str) {
        str.getClass();
        c6734p0.zzd |= 2;
        c6734p0.zzf = str;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6708i2
    /* renamed from: h */
    public final Object mo11682h(int i8, AbstractC6708i2 abstractC6708i2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new C6608J2(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i9 == 3) {
            return new C6734p0();
        }
        if (i9 == 4) {
            return new C6730o0(zzb);
        }
        if (i9 != 5) {
            return null;
        }
        return zzb;
    }
}
