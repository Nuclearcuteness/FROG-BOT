package p300i5;

import java.util.List;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p050F6.C1157z;
import p239b5.C6365P;
import p442z0.AbstractC12295c;

/* renamed from: i5.c0 */
/* loaded from: classes3.dex */
public final class C8061c0 {
    public static final C8051b0 Companion = new C8051b0();

    /* renamed from: e */
    public static final InterfaceC0908g[] f33962e = {null, null, null, AbstractC12295c.m19506A(EnumC0909h.f3265n, new C6365P(10))};

    /* renamed from: a */
    public final String f33963a;

    /* renamed from: b */
    public final boolean f33964b;

    /* renamed from: c */
    public final int f33965c;

    /* renamed from: d */
    public final List f33966d;

    public /* synthetic */ C8061c0(int i8, String str, boolean z8, int i9, List list) {
        this.f33963a = (i8 & 1) == 0 ? "" : str;
        if ((i8 & 2) == 0) {
            this.f33964b = false;
        } else {
            this.f33964b = z8;
        }
        if ((i8 & 4) == 0) {
            this.f33965c = -1;
        } else {
            this.f33965c = i9;
        }
        if ((i8 & 8) == 0) {
            this.f33966d = C1157z.f3959m;
        } else {
            this.f33966d = list;
        }
    }
}
