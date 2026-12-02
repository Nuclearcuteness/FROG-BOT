package com.google.android.gms.internal.cast;

import p049F5.C1094b;
import p083J5.C1930b;
import p134P5.AbstractC3556s;

/* renamed from: com.google.android.gms.internal.cast.M2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C6620M2 implements InterfaceC6585E, InterfaceC6757v, InterfaceC6720l2 {

    /* renamed from: a */
    public static final /* synthetic */ C6620M2 f26858a = new C6620M2();

    /* renamed from: b */
    public static boolean m11866b(int i8, byte[] bArr) {
        int i9;
        int i10 = 0;
        while (i10 < i8 && bArr[i10] >= 0) {
            i10++;
        }
        if (i10 < i8) {
            while (i10 < i8) {
                int i11 = i10 + 1;
                i9 = bArr[i10];
                if (i9 < 0) {
                    if (i9 >= -32) {
                        if (i9 >= -16) {
                            if (i11 < i8 - 2) {
                                int i12 = i10 + 2;
                                int i13 = bArr[i11];
                                if (i13 <= -65) {
                                    if ((((i13 + 112) + (i9 << 28)) >> 30) == 0) {
                                        int i14 = i10 + 3;
                                        if (bArr[i12] <= 65471) {
                                            i10 += 4;
                                            if (bArr[i14] > 65471) {
                                            }
                                        }
                                    }
                                }
                                i9 = -1;
                                break;
                            }
                            i9 = AbstractC6667Y2.m11904a(bArr, i11, i8);
                            break;
                        }
                        if (i11 < i8 - 1) {
                            int i15 = i10 + 2;
                            char c6 = bArr[i11];
                            if (c6 <= 65471 && ((i9 != -32 || c6 >= 65440) && (i9 != -19 || c6 < 65440))) {
                                i10 += 3;
                                if (bArr[i15] > 65471) {
                                }
                            }
                            i9 = -1;
                            break;
                        }
                        i9 = AbstractC6667Y2.m11904a(bArr, i11, i8);
                        break;
                    }
                    if (i11 < i8) {
                        if (i9 >= -62) {
                            i10 += 2;
                            if (bArr[i11] > 65471) {
                            }
                        }
                        i9 = -1;
                        break;
                    }
                    break;
                }
                i10 = i11;
            }
        }
        i9 = 0;
        return i9 == 0;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC6757v
    /* renamed from: a */
    public void mo11867a() {
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC6585E
    /* renamed from: a */
    public Object mo11802a() {
        C1930b c1930b = C6671Z2.f26933n;
        C1930b c1930b2 = C1094b.f3856k;
        AbstractC3556s.m6541b();
        C1094b c1094b = C1094b.f3858m;
        AbstractC3556s.m6544e(c1094b);
        AbstractC3556s.m6541b();
        return c1094b.f3863e.f3874m;
    }
}
