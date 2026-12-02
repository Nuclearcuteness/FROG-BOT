package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.x1 */
/* loaded from: classes3.dex */
public final class C6767x1 extends AbstractC6708i2 {
    private static final C6767x1 zzb;
    private int zzd;
    private int zze;
    private long zzf;
    private long zzg;

    static {
        C6767x1 c6767x1 = new C6767x1();
        zzb = c6767x1;
        AbstractC6708i2.m12004e(C6767x1.class, c6767x1);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6708i2
    /* renamed from: h */
    public final Object mo11682h(int i8, AbstractC6708i2 abstractC6708i2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new C6608J2(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001\u0003ဂ\u0002", new Object[]{"zzd", "zze", C6690e0.f26979A, "zzf", "zzg"});
        }
        if (i9 == 3) {
            return new C6767x1();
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
