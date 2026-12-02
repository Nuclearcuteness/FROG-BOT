package p391s6;

import java.util.concurrent.atomic.AtomicReference;
import p112N.C3139m;

/* renamed from: s6.h */
/* loaded from: classes3.dex */
public final class C10897h {

    /* renamed from: a */
    public final String f46327a;

    /* renamed from: b */
    public final C3139m f46328b;

    /* renamed from: c */
    public final int f46329c;

    /* renamed from: d */
    public final int f46330d;

    /* renamed from: e */
    public final boolean f46331e;

    /* renamed from: f */
    public String f46332f;

    /* renamed from: g */
    public int f46333g;

    /* renamed from: h */
    public final AtomicReference f46334h = new AtomicReference();

    public C10897h(String str, C3139m c3139m, int i8, boolean z8) {
        this.f46327a = str;
        this.f46328b = c3139m;
        this.f46330d = i8;
        int i9 = c3139m.f11242c;
        int i10 = 0;
        while (true) {
            C10892c c10892c = ((C10892c[]) c3139m.f11244e)[i9];
            int i11 = c10892c.f46302a;
            if (i11 != 3) {
                if (i11 == 4) {
                    i10 |= c10892c.f46304c;
                } else if (i11 == 5) {
                    i10 = -1;
                    break;
                } else if (i11 != 7) {
                    break;
                }
            }
            i9 = c10892c.f46303b;
        }
        this.f46329c = i10;
        this.f46331e = z8;
    }

    public final String toString() {
        return this.f46327a;
    }
}
