package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.y0 */
/* loaded from: classes3.dex */
public final class C6770y0 extends AbstractC6708i2 {
    private static final C6770y0 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        C6770y0 c6770y0 = new C6770y0();
        zzb = c6770y0;
        AbstractC6708i2.m12004e(C6770y0.class, c6770y0);
    }

    /* renamed from: l */
    public static C6766x0 m12069l() {
        return (C6766x0) zzb.m12010j();
    }

    /* renamed from: m */
    public static /* synthetic */ void m12070m(C6770y0 c6770y0, int i8) {
        c6770y0.zzd |= 2;
        c6770y0.zzf = i8;
    }

    /* renamed from: n */
    public static /* synthetic */ void m12071n(C6770y0 c6770y0, int i8) {
        c6770y0.zzd |= 4;
        c6770y0.zzg = i8;
    }

    /* renamed from: o */
    public static /* synthetic */ void m12072o(C6770y0 c6770y0, int i8) {
        c6770y0.zzd |= 8;
        c6770y0.zzh = i8;
    }

    /* renamed from: p */
    public static /* synthetic */ void m12073p(C6770y0 c6770y0, int i8) {
        c6770y0.zzd |= 16;
        c6770y0.zzi = i8;
    }

    /* renamed from: q */
    public static /* synthetic */ void m12074q(C6770y0 c6770y0, int i8) {
        c6770y0.zze = i8 - 1;
        c6770y0.zzd |= 1;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6708i2
    /* renamed from: h */
    public final Object mo11682h(int i8, AbstractC6708i2 abstractC6708i2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new C6608J2(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", C6690e0.f26999q, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i9 == 3) {
            return new C6770y0();
        }
        if (i9 == 4) {
            return new C6766x0(zzb);
        }
        if (i9 != 5) {
            return null;
        }
        return zzb;
    }
}
