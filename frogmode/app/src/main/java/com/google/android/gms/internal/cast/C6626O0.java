package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.O0 */
/* loaded from: classes3.dex */
public final class C6626O0 extends AbstractC6708i2 {
    private static final C6626O0 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        C6626O0 c6626o0 = new C6626O0();
        zzb = c6626o0;
        AbstractC6708i2.m12004e(C6626O0.class, c6626o0);
    }

    /* renamed from: l */
    public static C6622N0 m11871l() {
        return (C6622N0) zzb.m12010j();
    }

    /* renamed from: m */
    public static /* synthetic */ void m11872m(C6626O0 c6626o0, String str) {
        str.getClass();
        c6626o0.zzd |= 1;
        c6626o0.zze = str;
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
            return new C6626O0();
        }
        if (i9 == 4) {
            return new C6622N0(zzb);
        }
        if (i9 != 5) {
            return null;
        }
        return zzb;
    }
}
