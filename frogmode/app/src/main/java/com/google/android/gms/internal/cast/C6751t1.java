package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.t1 */
/* loaded from: classes3.dex */
public final class C6751t1 extends AbstractC6708i2 {
    private static final C6751t1 zzb;
    private int zzd;
    private String zze = "";

    static {
        C6751t1 c6751t1 = new C6751t1();
        zzb = c6751t1;
        AbstractC6708i2.m12004e(C6751t1.class, c6751t1);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6708i2
    /* renamed from: h */
    public final Object mo11682h(int i8, AbstractC6708i2 abstractC6708i2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new C6608J2(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i9 == 3) {
            return new C6751t1();
        }
        if (i9 == 4) {
            return new C6703h1(zzb);
        }
        if (i9 != 5) {
            return null;
        }
        return zzb;
    }
}
