package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.E0 */
/* loaded from: classes3.dex */
public final class C6586E0 extends AbstractC6708i2 {
    private static final C6586E0 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        C6586E0 c6586e0 = new C6586E0();
        zzb = c6586e0;
        AbstractC6708i2.m12004e(C6586E0.class, c6586e0);
    }

    /* renamed from: l */
    public static C6582D0 m11803l() {
        return (C6582D0) zzb.m12010j();
    }

    /* renamed from: m */
    public static /* synthetic */ void m11804m(C6586E0 c6586e0, int i8) {
        c6586e0.zzd |= 2;
        c6586e0.zzf = i8;
    }

    /* renamed from: n */
    public static /* synthetic */ void m11805n(C6586E0 c6586e0, int i8) {
        c6586e0.zzd |= 4;
        c6586e0.zzg = i8;
    }

    /* renamed from: o */
    public static /* synthetic */ void m11806o(C6586E0 c6586e0, int i8) {
        c6586e0.zzd |= 8;
        c6586e0.zzh = i8;
    }

    /* renamed from: p */
    public static /* synthetic */ void m11807p(C6586E0 c6586e0, int i8) {
        c6586e0.zze = i8 - 1;
        c6586e0.zzd |= 1;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6708i2
    /* renamed from: h */
    public final Object mo11682h(int i8, AbstractC6708i2 abstractC6708i2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new C6608J2(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", C6690e0.f27001s, "zzf", "zzg", "zzh"});
        }
        if (i9 == 3) {
            return new C6586E0();
        }
        if (i9 == 4) {
            return new C6582D0(zzb);
        }
        if (i9 != 5) {
            return null;
        }
        return zzb;
    }
}
