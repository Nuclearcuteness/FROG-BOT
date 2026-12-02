package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.n1 */
/* loaded from: classes3.dex */
public final class C6727n1 extends AbstractC6708i2 {
    private static final C6727n1 zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        C6727n1 c6727n1 = new C6727n1();
        zzb = c6727n1;
        AbstractC6708i2.m12004e(C6727n1.class, c6727n1);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6708i2
    /* renamed from: h */
    public final Object mo11682h(int i8, AbstractC6708i2 abstractC6708i2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            C6690e0 c6690e0 = C6690e0.f26992j;
            return new C6608J2(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", c6690e0, "zzf", c6690e0});
        }
        if (i9 == 3) {
            return new C6727n1();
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
