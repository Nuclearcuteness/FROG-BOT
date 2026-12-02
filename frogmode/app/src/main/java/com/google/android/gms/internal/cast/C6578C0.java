package com.google.android.gms.internal.cast;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import p008B.AbstractC0203L;

/* renamed from: com.google.android.gms.internal.cast.C0 */
/* loaded from: classes3.dex */
public final class C6578C0 extends AbstractC6708i2 {
    private static final C6578C0 zzb;
    private int zzd;
    private C6626O0 zze;
    private long zzf;
    private int zzg;
    private InterfaceC6728n2 zzh;
    private InterfaceC6728n2 zzi;
    private InterfaceC6728n2 zzj;
    private InterfaceC6728n2 zzk;

    static {
        C6578C0 c6578c0 = new C6578C0();
        zzb = c6578c0;
        AbstractC6708i2.m12004e(C6578C0.class, c6578c0);
    }

    public C6578C0() {
        C6604I2 c6604i2 = C6604I2.f26828p;
        this.zzh = c6604i2;
        this.zzi = c6604i2;
        this.zzj = c6604i2;
        this.zzk = c6604i2;
    }

    /* renamed from: l */
    public static C6574B0 m11739l() {
        return (C6574B0) zzb.m12010j();
    }

    /* renamed from: m */
    public static /* synthetic */ void m11740m(C6578C0 c6578c0, C6626O0 c6626o0) {
        c6578c0.zze = c6626o0;
        c6578c0.zzd |= 1;
    }

    /* renamed from: n */
    public static /* synthetic */ void m11741n(C6578C0 c6578c0, long j8) {
        c6578c0.zzd |= 2;
        c6578c0.zzf = j8;
    }

    /* renamed from: o */
    public static void m11742o(C6578C0 c6578c0, ArrayList arrayList) {
        InterfaceC6728n2 interfaceC6728n2 = c6578c0.zzh;
        if (!((AbstractC6666Y1) interfaceC6728n2).f26930m) {
            c6578c0.zzh = AbstractC6708i2.m12002b(interfaceC6728n2);
        }
        List list = c6578c0.zzh;
        Charset charset = AbstractC6732o2.f27140a;
        if (list instanceof ArrayList) {
            ((ArrayList) list).ensureCapacity(arrayList.size() + list.size());
        }
        int size = list.size();
        int size2 = arrayList.size();
        int i8 = 0;
        while (i8 < size2) {
            Object obj = arrayList.get(i8);
            i8++;
            if (obj == null) {
                String m513n = AbstractC0203L.m513n("Element at index ", list.size() - size, " is null.");
                int size3 = list.size();
                while (true) {
                    size3--;
                    if (size3 < size) {
                        throw new NullPointerException(m513n);
                    }
                    list.remove(size3);
                }
            } else {
                list.add(obj);
            }
        }
    }

    /* renamed from: p */
    public static void m11743p(C6578C0 c6578c0, ArrayList arrayList) {
        InterfaceC6728n2 interfaceC6728n2 = c6578c0.zzi;
        if (!((AbstractC6666Y1) interfaceC6728n2).f26930m) {
            c6578c0.zzi = AbstractC6708i2.m12002b(interfaceC6728n2);
        }
        List list = c6578c0.zzi;
        Charset charset = AbstractC6732o2.f27140a;
        if (list instanceof ArrayList) {
            ((ArrayList) list).ensureCapacity(arrayList.size() + list.size());
        }
        int size = list.size();
        int size2 = arrayList.size();
        int i8 = 0;
        while (i8 < size2) {
            Object obj = arrayList.get(i8);
            i8++;
            if (obj == null) {
                String m513n = AbstractC0203L.m513n("Element at index ", list.size() - size, " is null.");
                int size3 = list.size();
                while (true) {
                    size3--;
                    if (size3 < size) {
                        throw new NullPointerException(m513n);
                    }
                    list.remove(size3);
                }
            } else {
                list.add(obj);
            }
        }
    }

    /* renamed from: q */
    public static void m11744q(C6578C0 c6578c0, ArrayList arrayList) {
        InterfaceC6728n2 interfaceC6728n2 = c6578c0.zzj;
        if (!((AbstractC6666Y1) interfaceC6728n2).f26930m) {
            c6578c0.zzj = AbstractC6708i2.m12002b(interfaceC6728n2);
        }
        List list = c6578c0.zzj;
        Charset charset = AbstractC6732o2.f27140a;
        if (list instanceof ArrayList) {
            ((ArrayList) list).ensureCapacity(arrayList.size() + list.size());
        }
        int size = list.size();
        int size2 = arrayList.size();
        int i8 = 0;
        while (i8 < size2) {
            Object obj = arrayList.get(i8);
            i8++;
            if (obj == null) {
                String m513n = AbstractC0203L.m513n("Element at index ", list.size() - size, " is null.");
                int size3 = list.size();
                while (true) {
                    size3--;
                    if (size3 < size) {
                        throw new NullPointerException(m513n);
                    }
                    list.remove(size3);
                }
            } else {
                list.add(obj);
            }
        }
    }

    /* renamed from: r */
    public static void m11745r(C6578C0 c6578c0, ArrayList arrayList) {
        InterfaceC6728n2 interfaceC6728n2 = c6578c0.zzk;
        if (!((AbstractC6666Y1) interfaceC6728n2).f26930m) {
            c6578c0.zzk = AbstractC6708i2.m12002b(interfaceC6728n2);
        }
        List list = c6578c0.zzk;
        Charset charset = AbstractC6732o2.f27140a;
        if (list instanceof ArrayList) {
            ((ArrayList) list).ensureCapacity(arrayList.size() + list.size());
        }
        int size = list.size();
        int size2 = arrayList.size();
        int i8 = 0;
        while (i8 < size2) {
            Object obj = arrayList.get(i8);
            i8++;
            if (obj == null) {
                String m513n = AbstractC0203L.m513n("Element at index ", list.size() - size, " is null.");
                int size3 = list.size();
                while (true) {
                    size3--;
                    if (size3 < size) {
                        throw new NullPointerException(m513n);
                    }
                    list.remove(size3);
                }
            } else {
                list.add(obj);
            }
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
            return new C6608J2(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001ဉ\u0000\u0002စ\u0001\u0003᠌\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", C6690e0.f27003u, "zzh", C6570A0.class, "zzi", C6770y0.class, "zzj", C6594G0.class, "zzk", C6586E0.class});
        }
        if (i9 == 3) {
            return new C6578C0();
        }
        if (i9 == 4) {
            return new C6574B0(zzb);
        }
        if (i9 != 5) {
            return null;
        }
        return zzb;
    }
}
