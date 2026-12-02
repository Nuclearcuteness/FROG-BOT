package p089K2;

import p199X1.AbstractC5622e;

/* renamed from: K2.d */
/* loaded from: classes3.dex */
public final class C1979d implements InterfaceC1976a {

    /* renamed from: a */
    public final int f7146a;

    /* renamed from: b */
    public final int f7147b;

    /* renamed from: c */
    public final int f7148c;

    /* renamed from: d */
    public final int f7149d;

    /* renamed from: e */
    public final int f7150e;

    /* renamed from: f */
    public final int f7151f;

    public C1979d(int i8, int i9, int i10, int i11, int i12, int i13) {
        this.f7146a = i8;
        this.f7147b = i9;
        this.f7148c = i10;
        this.f7149d = i11;
        this.f7150e = i12;
        this.f7151f = i13;
    }

    /* renamed from: a */
    public final int m4133a() {
        int i8 = this.f7146a;
        if (i8 == 1935960438) {
            return 2;
        }
        if (i8 == 1935963489) {
            return 1;
        }
        if (i8 == 1937012852) {
            return 3;
        }
        AbstractC5622e.m9364k("AviStreamHeaderChunk", "Found unsupported streamType fourCC: " + Integer.toHexString(i8));
        return -1;
    }

    @Override // p089K2.InterfaceC1976a
    public final int getType() {
        return 1752331379;
    }
}
