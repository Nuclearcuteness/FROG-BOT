package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.r0 */
/* loaded from: classes3.dex */
public final class C6742r0 extends AbstractC6708i2 {
    private static final C6742r0 zzb;
    private int zzd;
    private C6626O0 zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private C6727n1 zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        C6742r0 c6742r0 = new C6742r0();
        zzb = c6742r0;
        AbstractC6708i2.m12004e(C6742r0.class, c6742r0);
    }

    /* renamed from: l */
    public static C6738q0 m12026l() {
        return (C6738q0) zzb.m12010j();
    }

    /* renamed from: m */
    public static C6738q0 m12027m(C6742r0 c6742r0) {
        AbstractC6704h2 m12010j = zzb.m12010j();
        AbstractC6708i2 abstractC6708i2 = m12010j.f27050m;
        if (!abstractC6708i2.equals(c6742r0)) {
            if (!m12010j.f27051n.m12008g()) {
                AbstractC6708i2 abstractC6708i22 = (AbstractC6708i2) abstractC6708i2.mo11682h(4, null);
                C6600H2.f26816c.m11818a(abstractC6708i22.getClass()).mo11761f(abstractC6708i22, m12010j.f27051n);
                m12010j.f27051n = abstractC6708i22;
            }
            AbstractC6708i2 abstractC6708i23 = m12010j.f27051n;
            C6600H2.f26816c.m11818a(abstractC6708i23.getClass()).mo11761f(abstractC6708i23, c6742r0);
        }
        return (C6738q0) m12010j;
    }

    /* renamed from: n */
    public static C6742r0 m12028n() {
        return zzb;
    }

    /* renamed from: o */
    public static /* synthetic */ void m12029o(C6742r0 c6742r0, C6626O0 c6626o0) {
        c6742r0.zze = c6626o0;
        c6742r0.zzd |= 1;
    }

    /* renamed from: p */
    public static /* synthetic */ void m12030p(C6742r0 c6742r0, boolean z8) {
        c6742r0.zzd |= 2;
        c6742r0.zzf = z8;
    }

    /* renamed from: q */
    public static /* synthetic */ void m12031q(C6742r0 c6742r0, long j8) {
        c6742r0.zzd |= 4;
        c6742r0.zzg = j8;
    }

    /* renamed from: r */
    public static /* synthetic */ void m12032r(C6742r0 c6742r0, int i8) {
        c6742r0.zzd |= 64;
        c6742r0.zzk = i8;
    }

    /* renamed from: s */
    public static /* synthetic */ void m12033s(C6742r0 c6742r0, int i8) {
        c6742r0.zzd |= 128;
        c6742r0.zzl = i8;
    }

    /* renamed from: t */
    public static /* synthetic */ void m12034t(C6742r0 c6742r0, int i8) {
        c6742r0.zzd |= 1024;
        c6742r0.zzo = i8;
    }

    /* renamed from: u */
    public static /* synthetic */ void m12035u(C6742r0 c6742r0, boolean z8) {
        c6742r0.zzd |= 2048;
        c6742r0.zzp = z8;
    }

    /* renamed from: v */
    public static /* synthetic */ void m12036v(C6742r0 c6742r0, int i8) {
        c6742r0.zzd |= 4096;
        c6742r0.zzq = i8;
    }

    /* renamed from: w */
    public static /* synthetic */ void m12037w(C6742r0 c6742r0, int i8) {
        c6742r0.zzd |= 8192;
        c6742r0.zzr = i8;
    }

    /* renamed from: x */
    public static /* synthetic */ void m12038x(C6742r0 c6742r0, boolean z8) {
        c6742r0.zzd |= 16384;
        c6742r0.zzs = z8;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6708i2
    /* renamed from: h */
    public final Object mo11682h(int i8, AbstractC6708i2 abstractC6708i2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new C6608J2(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", C6589F.f26781l, "zzj", C6589F.f26780k, "zzk", "zzl", "zzm", "zzn", C6589F.f26794y, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i9 == 3) {
            return new C6742r0();
        }
        if (i9 == 4) {
            return new C6738q0(zzb);
        }
        if (i9 != 5) {
            return null;
        }
        return zzb;
    }
}
