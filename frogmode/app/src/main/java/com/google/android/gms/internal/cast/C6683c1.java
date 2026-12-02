package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.c1 */
/* loaded from: classes3.dex */
public final class C6683c1 extends AbstractC6708i2 {
    private static final C6683c1 zzb;
    private int zzd;
    private int zze;
    private long zzf;
    private int zzg;

    static {
        C6683c1 c6683c1 = new C6683c1();
        zzb = c6683c1;
        AbstractC6708i2.m12004e(C6683c1.class, c6683c1);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6708i2
    /* renamed from: h */
    public final Object mo11682h(int i8, AbstractC6708i2 abstractC6708i2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new C6608J2(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", C6690e0.f26985c, "zzf", "zzg", C6589F.f26783n});
        }
        if (i9 == 3) {
            return new C6683c1();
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
