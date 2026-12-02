package p193W4;

import p008B.AbstractC0203L;
import p041E6.C0900B;
import p062H0.C1353I;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5113U0;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7056w;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p350o0.C10336f;
import p359p0.C10548x;
import p377r0.C10740b;
import p437y4.C12252w;

/* renamed from: W4.c */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5332c implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f21593m = 0;

    /* renamed from: n */
    public final /* synthetic */ long f21594n;

    /* renamed from: o */
    public final /* synthetic */ Object f21595o;

    /* renamed from: p */
    public final /* synthetic */ Object f21596p;

    public /* synthetic */ C5332c(long j8, String str, String str2) {
        this.f21595o = str;
        this.f21596p = str2;
        this.f21594n = j8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        Object obj2 = this.f21596p;
        long j8 = this.f21594n;
        Object obj3 = this.f21595o;
        switch (this.f21593m) {
            case 0:
                String str = (String) obj;
                AbstractC5444k.m9028h(str, "name");
                C5364k c5364k = C5364k.f21771a;
                String m12388F0 = AbstractC7056w.m12388F0(C5364k.m8847f(str), "+", "%20", false);
                StringBuilder sb = new StringBuilder("https://cdn.flamecomics.xyz/uploads/images/series/");
                sb.append((String) obj3);
                sb.append("/");
                AbstractC0203L.m525z(sb, (String) obj2, "/", m12388F0, "?");
                sb.append(j8);
                return sb.toString();
            default:
                C1353I c1353i = (C1353I) obj;
                AbstractC5444k.m9028h(c1353i, "$this$drawWithContent");
                c1353i.m2900a();
                if (((C12252w) obj3) != null) {
                    long m17061c = C10548x.m17061c(0.16f, j8);
                    C10740b c10740b = c1353i.f4678m;
                    AbstractC10303E.m16458l(c1353i, m17061c, 0L, AbstractC10102f.m16043J(((Number) ((InterfaceC5113U0) obj2).getValue()).floatValue() * C10336f.m16555e(c10740b.f45701n.m11270B()), C10336f.m16552b(c10740b.f45701n.m11270B())), 0.0f, null, 0, 122);
                }
                return C0900B.f3255a;
        }
    }

    public /* synthetic */ C5332c(C12252w c12252w, long j8, InterfaceC5113U0 interfaceC5113U0) {
        this.f21595o = c12252w;
        this.f21594n = j8;
        this.f21596p = interfaceC5113U0;
    }
}
