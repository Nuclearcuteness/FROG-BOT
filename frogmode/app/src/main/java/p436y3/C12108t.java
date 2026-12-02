package p436y3;

import java.util.ArrayList;

/* renamed from: y3.t */
/* loaded from: classes3.dex */
public final class C12108t {

    /* renamed from: a */
    public final /* synthetic */ C12112x f51067a;

    public /* synthetic */ C12108t(C12112x c12112x) {
        this.f51067a = c12112x;
    }

    /* renamed from: a */
    public void m19333a(AbstractC12101m abstractC12101m, C12097i c12097i, ArrayList arrayList) {
        C12112x c12112x = this.f51067a;
        if (abstractC12101m != c12112x.f51102w || c12097i == null) {
            if (abstractC12101m == c12112x.f51100u) {
                if (c12097i != null) {
                    c12112x.m19350o(c12112x.f51099t, c12097i);
                }
                c12112x.f51099t.m19237n(arrayList);
                return;
            }
            return;
        }
        C12114z c12114z = c12112x.f51101v.f50907a;
        String m19322d = c12097i.m19322d();
        C12066A c12066a = new C12066A(c12114z, m19322d, c12112x.m19337b(c12114z, m19322d));
        c12066a.m19232i(c12097i);
        if (c12112x.f51099t == c12066a) {
            return;
        }
        c12112x.m19343h(c12112x, c12066a, c12112x.f51102w, 3, c12112x.f51101v, arrayList);
        c12112x.f51101v = null;
        c12112x.f51102w = null;
    }
}
