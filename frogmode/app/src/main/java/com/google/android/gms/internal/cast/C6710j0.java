package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.j0 */
/* loaded from: classes3.dex */
public final class C6710j0 extends AbstractC6708i2 {
    private static final InterfaceC6720l2 zzb = new C6620M2();
    private static final C6710j0 zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private InterfaceC6716k2 zzh = C6712j2.f27114p;

    static {
        C6710j0 c6710j0 = new C6710j0();
        zzd = c6710j0;
        AbstractC6708i2.m12004e(C6710j0.class, c6710j0);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6708i2
    /* renamed from: h */
    public final Object mo11682h(int i8, AbstractC6708i2 abstractC6708i2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new C6608J2(zzd, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", C6690e0.f26980B});
        }
        if (i9 == 3) {
            return new C6710j0();
        }
        if (i9 == 4) {
            return new C6673a0(zzd);
        }
        if (i9 != 5) {
            return null;
        }
        return zzd;
    }
}
