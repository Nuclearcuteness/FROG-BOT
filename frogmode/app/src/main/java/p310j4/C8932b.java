package p310j4;

import java.io.IOException;
import java.util.ArrayList;
import p025C7.C0471c;
import p136P7.C3565A;

/* renamed from: j4.b */
/* loaded from: classes.dex */
public final class C8932b {

    /* renamed from: a */
    public final String f37430a;

    /* renamed from: b */
    public final long[] f37431b;

    /* renamed from: c */
    public final ArrayList f37432c;

    /* renamed from: d */
    public final ArrayList f37433d;

    /* renamed from: e */
    public boolean f37434e;

    /* renamed from: f */
    public boolean f37435f;

    /* renamed from: g */
    public C0471c f37436g;

    /* renamed from: h */
    public int f37437h;

    /* renamed from: i */
    public final /* synthetic */ C8936f f37438i;

    public C8932b(C8936f c8936f, String str) {
        this.f37438i = c8936f;
        this.f37430a = str;
        c8936f.getClass();
        this.f37431b = new long[2];
        c8936f.getClass();
        this.f37432c = new ArrayList(2);
        c8936f.getClass();
        this.f37433d = new ArrayList(2);
        StringBuilder sb = new StringBuilder(str);
        sb.append('.');
        int length = sb.length();
        c8936f.getClass();
        for (int i8 = 0; i8 < 2; i8++) {
            sb.append(i8);
            this.f37432c.add(this.f37438i.f37447m.m6552d(sb.toString()));
            sb.append(".tmp");
            this.f37433d.add(this.f37438i.f37447m.m6552d(sb.toString()));
            sb.setLength(length);
        }
    }

    /* renamed from: a */
    public final C8933c m14891a() {
        if (this.f37434e && this.f37436g == null && !this.f37435f) {
            ArrayList arrayList = this.f37432c;
            int size = arrayList.size();
            int i8 = 0;
            while (true) {
                C8936f c8936f = this.f37438i;
                if (i8 >= size) {
                    this.f37437h++;
                    return new C8933c(c8936f, this);
                }
                if (c8936f.f37446B.m6681c((C3565A) arrayList.get(i8))) {
                    i8++;
                } else {
                    try {
                        c8936f.m14905z(this);
                        return null;
                    } catch (IOException unused) {
                    }
                }
            }
        }
        return null;
    }
}
