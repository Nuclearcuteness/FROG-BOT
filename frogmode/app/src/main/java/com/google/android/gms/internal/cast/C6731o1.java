package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.o1 */
/* loaded from: classes3.dex */
public final class C6731o1 extends AbstractC6708i2 {
    private static final C6731o1 zzb;
    private int zzd;
    private C6626O0 zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private long zzj;
    private InterfaceC6728n2 zzk = C6604I2.f26828p;

    static {
        C6731o1 c6731o1 = new C6731o1();
        zzb = c6731o1;
        AbstractC6708i2.m12004e(C6731o1.class, c6731o1);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6708i2
    /* renamed from: h */
    public final Object mo11682h(int i8, AbstractC6708i2 abstractC6708i2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new C6608J2(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001ဉ\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004᠌\u0003\u0005᠌\u0004\u0006ဂ\u0005\u0007\u001b", new Object[]{"zzd", "zze", "zzf", C6690e0.f26994l, "zzg", C6690e0.f26993k, "zzh", C6589F.f26793x, "zzi", C6589F.f26783n, "zzj", "zzk", C6626O0.class});
        }
        if (i9 == 3) {
            return new C6731o1();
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
