package androidx.lifecycle;

import p020C2.C0445e;

/* renamed from: androidx.lifecycle.B */
/* loaded from: classes3.dex */
public final class C6179B {

    /* renamed from: a */
    public final C0445e f24770a;

    /* renamed from: b */
    public boolean f24771b;

    /* renamed from: c */
    public int f24772c = -1;

    /* renamed from: d */
    public final /* synthetic */ C6180C f24773d;

    public C6179B(C6180C c6180c, C0445e c0445e) {
        this.f24773d = c6180c;
        this.f24770a = c0445e;
    }

    /* renamed from: a */
    public final void m10559a(boolean z8) {
        if (z8 == this.f24771b) {
            return;
        }
        this.f24771b = z8;
        int i8 = z8 ? 1 : -1;
        C6180C c6180c = this.f24773d;
        int i9 = c6180c.f24777c;
        c6180c.f24777c = i8 + i9;
        if (!c6180c.f24778d) {
            c6180c.f24778d = true;
            while (true) {
                try {
                    int i10 = c6180c.f24777c;
                    if (i9 == i10) {
                        break;
                    } else {
                        i9 = i10;
                    }
                } finally {
                    c6180c.f24778d = false;
                }
            }
        }
        if (this.f24771b) {
            c6180c.m10561b(this);
        }
    }
}
