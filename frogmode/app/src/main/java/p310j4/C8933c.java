package p310j4;

import java.io.Closeable;
import p266e7.C7047n;

/* renamed from: j4.c */
/* loaded from: classes.dex */
public final class C8933c implements Closeable, AutoCloseable {

    /* renamed from: m */
    public final C8932b f37439m;

    /* renamed from: n */
    public boolean f37440n;

    /* renamed from: o */
    public final /* synthetic */ C8936f f37441o;

    public C8933c(C8936f c8936f, C8932b c8932b) {
        this.f37441o = c8936f;
        this.f37439m = c8932b;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f37440n) {
            return;
        }
        this.f37440n = true;
        C8936f c8936f = this.f37441o;
        synchronized (c8936f) {
            C8932b c8932b = this.f37439m;
            int i8 = c8932b.f37437h - 1;
            c8932b.f37437h = i8;
            if (i8 == 0 && c8932b.f37435f) {
                C7047n c7047n = C8936f.f37444C;
                c8936f.m14905z(c8932b);
            }
        }
    }
}
