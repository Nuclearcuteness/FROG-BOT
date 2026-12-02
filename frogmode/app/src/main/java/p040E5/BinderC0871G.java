package p040E5;

import com.google.android.gms.common.api.Status;
import p083J5.AbstractBinderC1935g;
import p083J5.C1931c;
import p083J5.C1932d;
import p083J5.C1947s;
import p283g6.C7516d;
import p339m6.RunnableC10201z;

/* renamed from: E5.G */
/* loaded from: classes3.dex */
public final class BinderC0871G extends AbstractBinderC1935g {

    /* renamed from: f */
    public final /* synthetic */ C0872H f3076f;

    public BinderC0871G(C0872H c0872h) {
        this.f3076f = c0872h;
    }

    @Override // p083J5.InterfaceC1936h
    /* renamed from: A1 */
    public final void mo1938A1(String str, byte[] bArr) {
        C0872H.f3077F.m3977b("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    @Override // p083J5.InterfaceC1936h
    /* renamed from: E1 */
    public final void mo1939E1(long j8) {
        C0872H.m1953d(this.f3076f, j8, 0);
    }

    @Override // p083J5.InterfaceC1936h
    /* renamed from: F0 */
    public final void mo1940F0(C1932d c1932d) {
        C0872H.m1955l(this.f3076f).post(new RunnableC10201z(this, 1, c1932d));
    }

    @Override // p083J5.InterfaceC1936h
    /* renamed from: N */
    public final void mo1941N(int i8) {
        C0872H.m1955l(this.f3076f).post(new RunnableC0869E(this, i8, 1));
    }

    @Override // p083J5.InterfaceC1936h
    /* renamed from: V0 */
    public final void mo1942V0(int i8) {
        C0872H.m1955l(this.f3076f).post(new RunnableC0869E(this, i8, 3));
    }

    @Override // p083J5.InterfaceC1936h
    /* renamed from: d1 */
    public final void mo1943d1(int i8) {
        C0872H.m1955l(this.f3076f).post(new RunnableC0869E(this, i8, 0));
    }

    @Override // p083J5.InterfaceC1936h
    /* renamed from: g */
    public final void mo1944g(int i8) {
        C0872H.m1954e(this.f3076f, i8);
    }

    @Override // p083J5.InterfaceC1936h
    /* renamed from: j1 */
    public final void mo1945j1(String str, String str2) {
        C0872H.f3077F.m3977b("Receive (type=text, ns=%s) %s", str, str2);
        C0872H.m1955l(this.f3076f).post(new RunnableC0870F(this, str, str2, 0));
    }

    @Override // p083J5.InterfaceC1936h
    /* renamed from: k1 */
    public final void mo1946k1() {
        C0872H.f3077F.m3977b("Deprecated callback: \"onStatusReceived\"", new Object[0]);
    }

    @Override // p083J5.InterfaceC1936h
    /* renamed from: m0 */
    public final void mo1947m0(C1931c c1931c) {
        C0872H.m1955l(this.f3076f).post(new RunnableC10201z(this, 2, c1931c));
    }

    @Override // p083J5.InterfaceC1936h
    /* renamed from: r */
    public final void mo1948r(int i8) {
        C0872H.m1954e(this.f3076f, i8);
    }

    @Override // p083J5.InterfaceC1936h
    /* renamed from: t */
    public final void mo1949t(C0876d c0876d, String str, String str2, boolean z8) {
        C0872H c0872h = this.f3076f;
        c0872h.f3093s = c0876d;
        c0872h.f3094t = str;
        C1947s c1947s = new C1947s(new Status(0, null, null, null), c0876d, str, str2, z8);
        synchronized (c0872h.f3091q) {
            try {
                C7516d c7516d = c0872h.f3088n;
                if (c7516d != null) {
                    c7516d.m13036b(c1947s);
                }
                c0872h.f3088n = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p083J5.InterfaceC1936h
    /* renamed from: u1 */
    public final void mo1950u1(int i8, long j8) {
        C0872H.m1953d(this.f3076f, j8, i8);
    }

    @Override // p083J5.InterfaceC1936h
    /* renamed from: v1 */
    public final void mo1951v1(int i8) {
        this.f3076f.m1959i(i8);
    }

    @Override // p083J5.InterfaceC1936h
    /* renamed from: y */
    public final void mo1952y(int i8) {
        C0872H c0872h = this.f3076f;
        C0872H.m1954e(c0872h, i8);
        if (c0872h.f3081C != null) {
            C0872H.m1955l(c0872h).post(new RunnableC0869E(this, i8, 2));
        }
    }
}
