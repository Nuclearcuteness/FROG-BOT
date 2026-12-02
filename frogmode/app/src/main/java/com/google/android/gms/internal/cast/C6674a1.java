package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.a1 */
/* loaded from: classes3.dex */
public final class C6674a1 extends AbstractC6708i2 {
    private static final C6674a1 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        C6674a1 c6674a1 = new C6674a1();
        zzb = c6674a1;
        AbstractC6708i2.m12004e(C6674a1.class, c6674a1);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6708i2
    /* renamed from: h */
    public final Object mo11682h(int i8, AbstractC6708i2 abstractC6708i2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i9 == 2) {
            return new C6608J2(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", C6690e0.f26984b, "zzf", "zzg", C6690e0.f26982D});
        }
        if (i9 == 3) {
            return new C6674a1();
        }
        if (i9 == 4) {
            return new C6673a0(zzb);
        }
        if (i9 == 5) {
            return zzb;
        }
        this.zzh = abstractC6708i2 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
