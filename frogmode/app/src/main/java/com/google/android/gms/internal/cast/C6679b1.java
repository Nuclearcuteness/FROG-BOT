package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.b1 */
/* loaded from: classes3.dex */
public final class C6679b1 extends AbstractC6708i2 {
    private static final C6679b1 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        C6679b1 c6679b1 = new C6679b1();
        zzb = c6679b1;
        AbstractC6708i2.m12004e(C6679b1.class, c6679b1);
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
            return new C6679b1();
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
