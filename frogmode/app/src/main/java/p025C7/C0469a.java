package p025C7;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import p009B0.C0309z;
import p016B7.AbstractC0387c;
import p136P7.C3567C;
import p136P7.C3577M;
import p136P7.C3588j;
import p136P7.InterfaceC3575K;
import p136P7.InterfaceC3590l;
import p195W6.AbstractC5444k;

/* renamed from: C7.a */
/* loaded from: classes.dex */
public final class C0469a implements InterfaceC3575K, AutoCloseable {

    /* renamed from: m */
    public boolean f1644m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC3590l f1645n;

    /* renamed from: o */
    public final /* synthetic */ C0309z f1646o;

    /* renamed from: p */
    public final /* synthetic */ C3567C f1647p;

    public C0469a(InterfaceC3590l interfaceC3590l, C0309z c0309z, C3567C c3567c) {
        this.f1645n = interfaceC3590l;
        this.f1646o = c0309z;
        this.f1647p = c3567c;
    }

    @Override // p136P7.InterfaceC3575K
    /* renamed from: a */
    public final C3577M mo1176a() {
        return this.f1645n.mo1176a();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (!this.f1644m) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            if (!AbstractC0387c.m939i(this)) {
                this.f1644m = true;
                this.f1646o.m769i();
            }
        }
        this.f1645n.close();
    }

    @Override // p136P7.InterfaceC3575K
    /* renamed from: d */
    public final long mo1177d(C3588j c3588j, long j8) {
        AbstractC5444k.m9028h(c3588j, "sink");
        try {
            long mo1177d = this.f1645n.mo1177d(c3588j, j8);
            C3567C c3567c = this.f1647p;
            if (mo1177d != -1) {
                c3588j.m6664e(c3567c.f12938n, c3588j.f12991n - mo1177d, mo1177d);
                c3567c.m6558b();
                return mo1177d;
            }
            if (!this.f1644m) {
                this.f1644m = true;
                c3567c.close();
            }
            return -1L;
        } catch (IOException e3) {
            if (this.f1644m) {
                throw e3;
            }
            this.f1644m = true;
            this.f1646o.m769i();
            throw e3;
        }
    }
}
