package com.google.android.gms.internal.cast;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.google.android.gms.internal.cast.l0 */
/* loaded from: classes3.dex */
public final class C6718l0 extends AbstractC6708i2 {
    private static final InterfaceC6720l2 zzb = new C6620M2();
    private static final C6718l0 zzd;
    private int zze;
    private C6734p0 zzf;
    private C6679b1 zzg;
    private InterfaceC6728n2 zzh = C6604I2.f26828p;
    private InterfaceC6716k2 zzi = C6712j2.f27114p;

    static {
        C6718l0 c6718l0 = new C6718l0();
        zzd = c6718l0;
        AbstractC6708i2.m12004e(C6718l0.class, c6718l0);
    }

    /* renamed from: l */
    public static C6714k0 m12013l() {
        return (C6714k0) zzd.m12010j();
    }

    /* renamed from: m */
    public static /* synthetic */ void m12014m(C6718l0 c6718l0, C6734p0 c6734p0) {
        c6718l0.zzf = c6734p0;
        c6718l0.zze |= 1;
    }

    /* renamed from: n */
    public static void m12015n(C6718l0 c6718l0, ArrayList arrayList) {
        List list = c6718l0.zzi;
        if (!((AbstractC6666Y1) list).f26930m) {
            int size = list.size();
            int i8 = size == 0 ? 10 : size + size;
            C6712j2 c6712j2 = (C6712j2) list;
            if (i8 < c6712j2.f27116o) {
                throw new IllegalArgumentException();
            }
            c6718l0.zzi = new C6712j2(Arrays.copyOf(c6712j2.f27115n, i8), c6712j2.f27116o, true);
        }
        int size2 = arrayList.size();
        int i9 = 0;
        while (i9 < size2) {
            Object obj = arrayList.get(i9);
            i9++;
            ((C6712j2) c6718l0.zzi).m12011b(((EnumC6706i0) obj).f27111m);
        }
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6708i2
    /* renamed from: h */
    public final Object mo11682h(int i8, AbstractC6708i2 abstractC6708i2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new C6608J2(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", C6669Z0.class, "zzi", C6690e0.f26980B});
        }
        if (i9 == 3) {
            return new C6718l0();
        }
        if (i9 == 4) {
            return new C6714k0(zzd);
        }
        if (i9 != 5) {
            return null;
        }
        return zzd;
    }
}
